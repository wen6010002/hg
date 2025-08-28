package cn.szhg.sync.domain.service.impl;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.api.sync.request.UsersInfoGroupsRequestParam;
import cn.szhg.api.sync.service.DataFromService;
import cn.szhg.sync.domain.constant.ApprovalDeptType;
import cn.szhg.sync.domain.constant.BaseConstants;
import cn.szhg.sync.domain.constant.OrganizationChildrenType;
import cn.szhg.sync.domain.entity.old.SysUserDept;
import cn.szhg.sync.domain.entity.sync.*;
import cn.szhg.sync.domain.service.DataConvertService;
import cn.szhg.sync.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.sync.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.sync.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.sync.properties.ZkbhProperties;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.map.CaseInsensitiveMap;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@Slf4j
public class DataConvertServiceImpl implements DataConvertService {

    @Autowired
    private ZkbhProperties zkbhProperties;


    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;


    @Autowired
    private DataFromService dataFromInterface;

    private final ExecutorService executorService = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors() * 2,
            60L, TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(), new ThreadPoolExecutor.CallerRunsPolicy());


    @Override
    public Map<String, List<OrganizationChildren>> getAllOrganizationChildren() {

        try {
            // 获取组织机构信息
            OrganizationChildren[] returnObjects = dataFromInterface.getBeanOrganizationChildren();

            if (Objects.isNull(returnObjects)) {
                return Map.of();
            }

            return Arrays.stream(returnObjects)
                    .filter(Objects::nonNull)
                    //根据类型key,不区分大小写分组
                    .collect(Collectors.groupingBy(OrganizationChildren::getObjectclass, CaseInsensitiveMap::new, Collectors.toList()));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("获取组织机构信息失败：error:{}", e.getMessage());
            return Map.of();
        }
    }


    @Override
    public Map<String, List<UsersInGroups>> getAllUserInfoGroups(Map<String, List<OrganizationChildren>> groupInfos, ApprovalDeptType type) {

        List<String> allPathNames = groupInfos.get(OrganizationChildrenType.GROUPS.getValue()).stream()
                .filter(Objects::nonNull)
                // 过滤出符合条件的组派驻信息
                .filter(o -> StringUtils.isNotBlank(o.getDisplay_name()))
                .filter(o -> type.getDeptList().stream().anyMatch(o.getDisplay_name()::contains))
                .map(OrganizationChildren::getAll_path_name)
                .map(StringUtils::trim)
                .filter(StringUtils::isNotBlank).distinct().toList();

        //分批次获取信息
//        List<CompletableFuture<Map.Entry<String, List<UsersInGroups>>>> futures = new ArrayList<>();
//        int batchSize = allPathNames.size() / 2 == 0 ? allPathNames.size() / 2 : 1;
//        for (int i = 0; i < allPathNames.size(); i += batchSize) {
//            List<String> batch = allPathNames.subList(i, Math.min(i + batchSize, allPathNames.size()));
//            CompletableFuture<Map<String, List<UsersInGroups>>> task = CompletableFuture.supplyAsync(() -> {
//                Map<String, List<UsersInGroups>> map = new HashMap<>();
//                batch.forEach(pathName -> {
//                    UsersInfoGroupsRequestParam requestParam = new UsersInfoGroupsRequestParam();
//                    requestParam.setGroupValues(pathName);
//                    try {
//                        UsersInGroups[] groupUsers = dataFromInterface.getBeanUsersInfoGroups(requestParam);
//                        if (Objects.nonNull(groupUsers)) {
//                            map.put(pathName, Arrays.asList(groupUsers));
//                        }
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        log.error("获取用户信息失败：pathName:{},error:{}", pathName, e.getMessage());
//                    }
//                });
//                return map;
//            }, executorService);
//            futures.add(task);
//        }
        List<CompletableFuture<Map.Entry<String, List<UsersInGroups>>>> futures = allPathNames.stream()
                .map(pathName -> CompletableFuture.supplyAsync(() -> {
                    UsersInfoGroupsRequestParam requestParam = new UsersInfoGroupsRequestParam();
                    requestParam.setGroupValues(pathName);
                    Map.Entry<String, List<UsersInGroups>> entry = null;
                    try {
                        UsersInGroups[] groupUsers = dataFromInterface.getBeanUsersInfoGroups(requestParam);
                        if (Objects.nonNull(groupUsers)) {
                            entry = new AbstractMap.SimpleEntry<>(pathName, Arrays.asList(groupUsers));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        log.error("获取用户信息失败：pathName:{},error:{}", pathName, e.getMessage());
                    }
                    return entry;
                }, executorService)).collect(Collectors.toCollection(ArrayList::new));

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        return futures.stream().map(CompletableFuture::join)
                .flatMap(Stream::ofNullable)
                .filter(entry -> entry != null && CollectionUtils.isNotEmpty(entry.getValue()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public List<SyncUserAndUserDept> convertToUserAndUserDept(Map<String, List<OrganizationChildren>> groupInfos) {
        //1. 获取用户信息
        List<OrganizationChildren> value = groupInfos.get(OrganizationChildrenType.USERS.getValue());
        // 2. 根据部门Id进行分组
        Map<String, List<OrganizationChildren>> collect = value.stream().collect(Collectors.groupingBy(OrganizationChildren::getParent_guid));

        // 3. 查询所有的用户和部门的中间表
        LambdaQueryWrapper<SysUserDept> userDeptEntityWrapper = new LambdaQueryWrapper<>();
        List<SysUserDept> allUserDeptList = sysUserDeptMapper.selectList(userDeptEntityWrapper);

        return collect.values().stream().map(valueTemp -> valueTemp.stream().map(org -> {

            SyncUserAndUserDept userAndUserDept = new SyncUserAndUserDept();

            SyncUserInfo user = new SyncUserInfo();
            // 设置id
            user.setId(org.getUser_guid().replaceAll("-", ""));
            // 设置姓名
            user.setRealname(org.getDisplay_name());
            // 设置关号
            user.setUsername(org.getPerson_id());
            if (StringUtils.equals(org.getPerson_id(), "5317901")) {
                user.setRealname("深大测试");
            }
            // 设置邮箱
            user.setEmail(org.getE_mail());
            // 设置手机号码
            user.setPhone(org.getSyscontent1());
            // 设置关号
            user.setCustomsNumber(org.getPerson_id());
            // 设置所在部门的排序值
            // 设置职级
            user.setRankName(org.getRank_name());
            // 设置用户所在的部门全路径
            user.setUserAllPath(StringUtils.replace(org.getAll_path_name(), "\\\\", "\\"));
            // 设置三统一的id
            user.setUserSantongyiId(org.getUser_guid());
            // 设置拼音名字
            user.setPingyinName(getPinYin(org.getLast_name()) + "_" + getPinYin(org.getFirst_name()));
            // 设置部门id
            user.setDeptId(org.getParent_guid().replaceAll("-", ""));
            user.setCreateBy("admin");

            user.setCreateTime(LocalDateTime.now());
            user.setUpdateBy("admin");

            user.setUpdateTime(LocalDateTime.now());
            // 设置用户状态
            user.setDelFlag("0");

            // 插入用户和部门的中间表中
            SyncUserDeptInfo userDept = new SyncUserDeptInfo();
            userDept.setId(user.getId() + org.getParent_guid().replaceAll("-", ""));
            userDept.setDeptId(org.getParent_guid().replaceAll("-", ""));
            userDept.setUserId(user.getId());
            userDept.setUserSort(org.getInner_sort());
            userDept.setCreateBy("admin");

            userDept.setCreateTime(LocalDateTime.now());
            userDept.setUpdateBy("admin");
            userDept.setUpdateTime(LocalDateTime.now());
            userDept.setDelFlag("0");
            userDept.setUserRankName(org.getRank_name());

            allUserDeptList.stream().anyMatch(ud -> {
                if (ud.getId().equals(userDept.getId())) {
                    userDept.setCreateTime(ud.getCreateDate());
                    return true;
                } else {
                    return false;
                }
            });

            userAndUserDept.setUser(user);
            userAndUserDept.setUserDept(userDept);
            return userAndUserDept;
        }).collect(Collectors.toList())).flatMap(List::stream).collect(Collectors.toList());

    }

    @Override
    public List<SyncDeptInfo> convertToDeptInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        //1. 获取部门信息
        List<OrganizationChildren> value = groupInfos.get(OrganizationChildrenType.ORGANIZATIONS.getValue());

        //2. 处理部门信息
        return value.stream().map(organizationChildren -> {
            // 带有创建时间和更新时间
            SyncDeptInfo dept = new SyncDeptInfo();
            // 设置id
            dept.setId(organizationChildren.getOrg_guid().replaceAll("-", ""));
            // 设置部门名称
            dept.setName(organizationChildren.getDisplay_name());
            // 设置父部门id
            dept.setParentId(organizationChildren.getParent_guid().replaceAll("-", ""));
            dept.setSort(organizationChildren.getInner_sort());

            // 设置排序值
            if (dept.getName().contains("领导") && !"海关史研究工作领导小组办公室".equals(dept.getName()) && !"关领导阅文".equals(dept.getName()) && !dept.getName().contains("各")) {
                dept.setSort("000001");
            } else if (!dept.getName().contains("领导") && StringUtils.isNotBlank(dept.getSort()) && Integer.valueOf(dept.getSort()) == 1 && !"海关史研究工作领导小组办公室".equals(dept.getName()) && !"关领导阅文".equals(dept.getName())) {
                dept.setSort("000002");
            } else {
                dept.setSort(organizationChildren.getInner_sort());
            }
            // 设置部门类别,是职能部门还是隶属关  0 隶属关   1职能部门
            String deptFlag = "0";
            String allPathName = organizationChildren.getAll_path_name();
            String[] str = allPathName.split("\\\\");
            String path;
            if (str.length >= 3) {
                path = str[0] + "\\" + str[1] + "\\" + str[2];
            } else if (str.length >= 2) {
                path = str[0] + "\\" + str[1];
            } else if (str.length >= 1) {
                path = str[0];
            } else {
                path = allPathName;
            }
            if (BaseConstants.LISHUGAUN_LIST.contains(path)) {
                deptFlag = "0";
            }
            // 特殊情况，深圳海关风险防控分局也算是隶属关的范畴
            /*if(!path.endsWith("海关") && !path.endsWith("深圳海关风险防控分局")) {
                deptFlag = "1" ;
            }*/
            dept.setDeptType(deptFlag);
            dept.setUpdateTime(LocalDateTime.now());
            dept.setCreateTime(LocalDateTime.now());
            dept.setUpdateBy("admin");
            dept.setCreateBy("admin");
            // 设置部门状态 是否删除
            dept.setDelFlag("0");
            // 设置部门全路径
            dept.setDeptAllPath(StringUtils.replace(allPathName, "\\\\", "\\"));
            return dept;
        }).collect(Collectors.toList());

    }

    @Override
    public List<SyncApprovalInfo> convertToPaizhuApprovalInfo(Map<String, List<OrganizationChildren>> groupInfos, Map<String, List<UsersInGroups>> userInfoMap) {
        // 1. 获取所有的部门信息
        Map<String, Set<OrganizationChildren>> deptInfosMap = groupInfos.get(OrganizationChildrenType.ORGANIZATIONS.getValue()).stream()
                //根据Org_guid分组，key不区分大小写
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(OrganizationChildren::getOrg_guid, CaseInsensitiveMap::new, Collectors.toSet())); // 获取所有的部门信息

        //2. 获取用户组信息，部门id-> 派驻纪检组信息
        Map<String, List<OrganizationChildren>> collect = groupInfos.get(OrganizationChildrenType.GROUPS.getValue()).stream()
                // 过滤出符合条件的组派驻信息
                .filter(organizationChildren ->
                        StringUtils.isNotBlank(organizationChildren.getDisplay_name()) &&
                                ApprovalDeptType.PAIZHU.getDeptList().stream().anyMatch(organizationChildren.getDisplay_name()::contains))
                // 按部门id进行分组
                .collect(Collectors.groupingBy(OrganizationChildren::getParent_guid))
                //对每个key中的value进行排序
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().sorted((org1, org2) -> {
                    int org1Value = changeStrToInt(org1.getDisplay_name());
                    int org2Value = changeStrToInt(org2.getDisplay_name());
                    return org2Value - org1Value;
                }).collect(Collectors.toList())));

        // 处理所有的组下的人员信息
        return collect.values().stream().map(groups -> {
            // 过滤出已经分配过的派驻领导信息
            Map<String, UsersInGroups> fliltMap = new HashMap<>();
            //先过滤调不符合条件的组
            return groups.stream().filter(o -> StringUtils.isNotBlank(o.getAll_path_name())).map(organization -> {
                // 获取每一组的部门名称
                String displayName = organization.getDisplay_name().trim();
                // 获取每一组的部门id
                String parent_guid = organization.getParent_guid().replaceAll("-", "");
                // 组路径
                String deptAllPath = organization.getAll_path_name().substring(0, organization.getAll_path_name().lastIndexOf("\\"));

                List<UsersInGroups> groupUsers = userInfoMap.get(organization.getAll_path_name());
                if (Objects.isNull(groupUsers)) {
                    log.error("组下没有用户信息：{}", displayName);
                    return Collections.<SyncApprovalInfo>emptyList();
                }

                return groupUsers.stream().map(user -> {

                    OrganizationChildren parentOrgIdObj = null;
                    String sort = "";
                    String deptPath = "";
                    Set<OrganizationChildren> deptInfo = deptInfosMap.get(user.getParent_guid());
                    parentOrgIdObj = !deptInfo.isEmpty() ? deptInfo.iterator().next() : null;
                    deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                    if (displayName.indexOf("派驻纪检组部门负责人") != -1) {  // 各个科室的一把手
                        sort = "1";
                    } else if (displayName.indexOf("派驻纪检组单位领导组") != -1) {  // 当前职能部门或者隶属关的一把手
                        sort = "2";
                    } else if (displayName.indexOf("派驻纪检组部门管理员") != -1) {  // 各个科室的领导干部（科长，副科长...）
                        sort = "3";
                    } else if (displayName.indexOf(" 派驻纪检组部门收发") != -1) { // 当前职能部门或者隶属关的高级领导班子
                        sort = "4";
                    }
                    // 特殊情况，第九派驻组的负责人不在深圳海关的部门中
                    if (StringUtils.contains(user.getRank_name(), "主持工作")) {
                        sort = "1";
                    }
                    //
                    if (fliltMap.containsKey(user.getPerson_id()) || parentOrgIdObj == null) {
                        return null;
                    } else {
                        SyncApprovalInfo approval = new SyncApprovalInfo();
                        fliltMap.put(user.getPerson_id(), user);
                        approval.setId(user.getUser_guid().replaceAll("-", "") + parent_guid);  // 设置id是用户id+部门id
                        approval.setDeptId(parent_guid);  // 设置部门id
                        approval.setSort(sort);  // 设置排序值
                        approval.setCustomNumber(user.getPerson_id()); // 设置用户的关号
                        approval.setRankCode(user.getRank_code());  // 设置用户的职级编码
                        approval.setRankName(user.getRank_name());  // 设置用户的职级名称
                        approval.setApprovalName(user.getDisplay_name()); // 设置用户的姓名
                        approval.setUserId(user.getUser_guid().replaceAll("-", ""));
                        approval.setDeptAllPath(StringUtils.replace(deptPath, "\\\\", "\\"));  // 设置用户的路径
                        approval.setUpdateBy("admin");
                        approval.setUpdateTime(LocalDateTime.now());
                        approval.setCreateBy("admin");
                        approval.setCreateTime(LocalDateTime.now());
                        approval.setDelFlag("0");
                        return approval;
                    }
                }).filter(Objects::nonNull).toList();
            }).filter(CollectionUtils::isNotEmpty).flatMap(List::stream).toList();
        }).flatMap(List::stream).toList();
    }

    @Override
    public List<SyncApprovalInfo> converToDataApprovalInfo(Map<String, List<OrganizationChildren>> groupInfos, Map<String, List<UsersInGroups>> userInfoMap) {
        // 1. 获取所有的部门信息
        Map<String, Set<OrganizationChildren>> deptInfosMap = groupInfos.get(OrganizationChildrenType.ORGANIZATIONS.getValue()).stream()
                .filter(Objects::nonNull)
                //根据Org_guid分组，key不区分大小写
                .collect(Collectors.groupingBy(OrganizationChildren::getOrg_guid, CaseInsensitiveMap::new, Collectors.toSet())); // 获取所有的部门信息
        //2. 获取用户组信息，部门id-> 派驻纪检组信息
        Map<String, List<OrganizationChildren>> collect = groupInfos.get(OrganizationChildrenType.GROUPS.getValue()).stream()
                // 过滤出符合条件的组派驻信息
                .filter(Objects::nonNull)
                .filter(organizationChildren ->
                        StringUtils.isNotBlank(organizationChildren.getDisplay_name()) &&
                                ApprovalDeptType.LEADER.getDeptList().stream().anyMatch(organizationChildren.getDisplay_name()::contains))
                // 按部门id进行分组
                .collect(Collectors.groupingBy(OrganizationChildren::getParent_guid))
                //对每个key中的value进行排序
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().sorted((org1, org2) -> {
                    int org1Value = changeStrToInt(org1.getDisplay_name());
                    int org2Value = changeStrToInt(org2.getDisplay_name());
                    return org2Value - org1Value;
                }).collect(Collectors.toList())));


        return collect.values().stream().map(groups -> {

            Map<String, UsersInGroups> filterMap = new HashMap<>(); // 过滤出已经匹配过的领导
            //该组中含有部门为单位副局长的用户
            if (groups.stream().anyMatch(org -> org.getDisplay_name().trim().equalsIgnoreCase("单位副局长组"))) {

                return groups.stream().map(organizationChildren1 -> {
                    //一定为单位副局长组
                    String displayName = organizationChildren1.getDisplay_name().trim();
                    //查询当前用户的部门下的所有用户 （同部门同事）
                    List<UsersInGroups> groupUsers = userInfoMap.get(organizationChildren1.getAll_path_name());

                    if (CollectionUtils.isEmpty(groupUsers)) {
                        return Collections.<SyncApprovalInfo>emptyList();
                    }

                    return groupUsers.stream().map(user -> {
                        OrganizationChildren parentOrgIdObj = null;
                        String parentOrgId = "";
                        String sort = "";
                        String deptPath = "";

                        if (displayName.equalsIgnoreCase("单位领导组")) {  // 当前职能部门或者隶属关所在的一级领导  主任或者副主任   关长或者副关长
                            //遍历所有的组织部门信息,找到 当前用户所属的部门（去重 可能多个）取第一个 为parentOrgIdObj， deptInfos为所有的部门的集合，user是上一步查找的筛选后的部门剩下的部门下的所有用户
                            //从parentOrgIdObj中获取部门id和部门的全路径名称
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "1";
                        } else if (displayName.equalsIgnoreCase("单位副局长组")) { // 当前职能部门或者隶属关下的各个科室的负责人
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "2";
                        }
                        String str = user.getPerson_id() + parentOrgId;
                        if (filterMap.containsKey(user.getPerson_id()) || parentOrgIdObj == null) {
                            return null;
                        } else {
                            filterMap.put(user.getPerson_id(), user);
                            // 创建对象
                            SyncApprovalInfo approval = new SyncApprovalInfo();
                            approval.setId(user.getUser_guid().replaceAll("-", "") + parentOrgId);  // 设置id是用户id+部门id
                            approval.setDeptId(parentOrgId);  // 设置部门id
                            approval.setSort(sort);  // 设置排序值
                            approval.setCustomNumber(user.getPerson_id()); // 设置用户的关号
                            approval.setRankCode(user.getRank_code());  // 设置用户的职级编码
                            approval.setRankName(user.getRank_name());  // 设置用户的职级名称
                            approval.setApprovalName(user.getDisplay_name()); // 设置用户的姓名
                            approval.setUserId(user.getUser_guid().replaceAll("-", ""));
                            approval.setDeptAllPath(StringUtils.replace(deptPath, "\\\\", "\\"));  // 设置用户的路径

                            approval.setUpdateBy("admin");

                            approval.setUpdateTime(LocalDateTime.now());
                            approval.setCreateBy("admin");
                            approval.setCreateTime(LocalDateTime.now());
                            approval.setDelFlag("0");
                            approval.setRankFlag("1");  // 是处级以上
                            return approval;
                        }
                    }).filter(Objects::nonNull).toList();
                }).filter(CollectionUtils::isNotEmpty).flatMap(List::stream).toList();
            }
            // 否则
            else {
                return groups.stream().map(organizationChildren1 -> {
                    String displayName = organizationChildren1.getDisplay_name().trim();
                    List<UsersInGroups> groupUsers = userInfoMap.get(organizationChildren1.getAll_path_name());
                    if (CollectionUtils.isEmpty(groupUsers)) {
                        return Collections.<SyncApprovalInfo>emptyList();
                    }
                    return groupUsers.stream().map(user -> {
                        OrganizationChildren parentOrgIdObj = null;
                        String parentOrgId = "";
                        String sort = "";
                        String deptPath = "";
                        String rankFlag = "0";
                        // 如果是总关关领导
                        if (displayName.equalsIgnoreCase("总关关领导")) {  // 深圳海关关领导
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "1";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("总关部门负责人")) {  // 当前职能部门或者隶属关的一把手
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "1";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("单位领导组")) {  // 当前职能部门或者隶属关所在的一级领导  主任或者副主任   关长或者副关长
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "2";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("总关部门科室负责人")) { // 当前职能部门或者隶属关下的各个科室的负责人
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "1";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("总关部门中层领导")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "2";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("三级机构负责人")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "1";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("三级机构单位领导组")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "2";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("三级机构科室负责人")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "1";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("三级机构中层领导")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "2";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("隶属关负责人")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "1";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("隶属关科室负责人")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "1";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("隶属关中层领导")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "2";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("事业单位负责人")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "1";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("事业单位领导组")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = parentOrgIdObj == null ? "" : parentOrgIdObj.getParent_guid().replaceAll("-", ""); //设置部门id为当前用户所在的部门的父部门，人员需要挂在部门下
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name().substring(0, parentOrgIdObj.getAll_path_name().lastIndexOf("\\"));
                            sort = "2";
                            rankFlag = "1";
                        } else if (displayName.equalsIgnoreCase("事业单位科室负责人")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "1";
                            rankFlag = "0";
                        } else if (displayName.equalsIgnoreCase("事业单位中层领导")) {
                            Set<OrganizationChildren> collect1 = deptInfosMap.get(user.getParent_guid());
                            parentOrgIdObj = collect1 != null && !collect1.isEmpty() ? collect1.iterator().next() : null;
                            parentOrgId = user.getParent_guid() != null ? user.getParent_guid().replaceAll("-", "") : "";  // 设置部门id为当前用户所在的部门
                            deptPath = parentOrgIdObj == null ? "" : parentOrgIdObj.getAll_path_name();
                            sort = "2";
                            rankFlag = "0";
                        }
                        if (filterMap.containsKey(user.getPerson_id()) || parentOrgIdObj == null) {
                            return null;
                        } else {
                            filterMap.put(user.getPerson_id(), user);

                            SyncApprovalInfo approval = new SyncApprovalInfo();
                            approval.setId(user.getUser_guid().replaceAll("-", "") + parentOrgId);  // 设置id是用户id+部门id
                            approval.setDeptId(parentOrgId);  // 设置部门id
                            approval.setSort(sort);  // 设置排序值
                            approval.setCustomNumber(user.getPerson_id()); // 设置用户的关号
                            approval.setRankCode(user.getRank_code());  // 设置用户的职级编码
                            approval.setRankName(user.getRank_name());  // 设置用户的职级名称
                            approval.setApprovalName(user.getDisplay_name()); // 设置用户的姓名
                            approval.setUserId(user.getUser_guid().replaceAll("-", ""));
                            approval.setDeptAllPath(StringUtils.replace(deptPath, "\\\\", "\\"));  // 设置用户的路径

                            approval.setUpdateBy("admin");
                            approval.setUpdateTime(LocalDateTime.now());
                            approval.setCreateBy("admin");
                            approval.setCreateTime(LocalDateTime.now());
                            approval.setDelFlag("0");
                            approval.setRankFlag(rankFlag);
                            return approval;
                        }
                    }).filter(Objects::nonNull).toList();
                }).filter(CollectionUtils::isNotEmpty).flatMap(List::stream).toList();
            }
        }).flatMap(List::stream).toList();
    }

    private int changeStrToInt(String displayName) {
        /**
         *  return organizationChildren.getDisplay_name().indexOf("派驻纪检组单位领导组") != -1
         *                                 || organizationChildren.getDisplay_name().indexOf("派驻纪检组部门收发") != -1
         *                                 || organizationChildren.getDisplay_name().indexOf("派驻纪检组部门管理员") != -1
         *                                 || organizationChildren.getDisplay_name().indexOf("派驻纪检组部门负责人") != -1 ;
         */
        displayName = displayName.trim(); // 去除空格
        if (displayName.equalsIgnoreCase("总关关领导")) {
            return 5;
        } else if (displayName.equalsIgnoreCase("总关部门负责人")) {
            return 5;
        } else if (displayName.equalsIgnoreCase("单位领导组")) {
            return 4;
        } else if (displayName.equalsIgnoreCase("总关部门科室负责人")) {
            return 3;
        } else if (displayName.equalsIgnoreCase("总关部门中层领导")) {
            return 2;
        } else if (displayName.equalsIgnoreCase("三级机构负责人")) {
            return 5;
        } else if (displayName.equalsIgnoreCase("三级机构单位领导组")) {
            return 4;
        } else if (displayName.equalsIgnoreCase("三级机构科室负责人")) {
            return 3;
        } else if (displayName.equalsIgnoreCase("三级机构中层领导")) {
            return 2;
        } else if (displayName.equalsIgnoreCase("隶属关负责人")) {
            return 5;
        } else if (displayName.equalsIgnoreCase("隶属关科室负责人")) {
            return 3;
        } else if (displayName.equalsIgnoreCase("隶属关中层领导")) {
            return 2;
        } else if (displayName.equalsIgnoreCase("事业单位负责人")) {
            return 5;
        } else if (displayName.equalsIgnoreCase("事业单位领导组")) {
            return 4;
        } else if (displayName.equalsIgnoreCase("事业单位科室负责人")) {
            return 3;
        } else if (displayName.equalsIgnoreCase("事业单位中层领导")) {
            return 2;
        } else if (displayName.equalsIgnoreCase("派驻纪检组部门负责人")) {
            return 5;
        } else if (displayName.equalsIgnoreCase("派驻纪检组单位领导组")) {
            return 4;
        } else if (displayName.equalsIgnoreCase("派驻纪检组部门管理员")) {
            return 3;
        } else if (displayName.equalsIgnoreCase("派驻纪检组部门收发")) {
            return 2;
        } else if (displayName.equalsIgnoreCase("单位副局长组")) {
            return 5; // 单位副局长组是缉私局特有，对应的单位领导组信息sort值要为1
        } else {
            return 1;
        }
    }

    /**
     * 获取拼音
     *
     * @param input
     * @return
     */
    private String getPinYin(String input) {
        StringBuilder pinyin = new StringBuilder();
        HanyuPinyinOutputFormat defaultDateFormat = new HanyuPinyinOutputFormat();
        defaultDateFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        defaultDateFormat.setVCharType(HanyuPinyinVCharType.WITH_V);
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            String[] pinyinArray = null;
            try {
                pinyinArray = PinyinHelper.toHanyuPinyinStringArray(c, defaultDateFormat);
            } catch (BadHanyuPinyinOutputFormatCombination badHanyuPinyinOutputFormatCombination) {
                badHanyuPinyinOutputFormatCombination.printStackTrace();
            }
            if (pinyinArray != null) {
                pinyin.append(pinyinArray[0]);
            } else if (c != ' ') {
                pinyin.append(input.charAt(i));
            }
        }
        return pinyin.toString().toLowerCase();
    }


}
