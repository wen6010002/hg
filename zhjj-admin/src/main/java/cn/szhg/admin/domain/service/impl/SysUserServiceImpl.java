package cn.szhg.admin.domain.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.convertor.SysUserConvertor;
import cn.szhg.admin.domain.entity.convertor.SysUserDeptConvertor;
import cn.szhg.admin.domain.service.*;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.*;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author 30597
 * @description 针对表【sys_user】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:29
 */
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    private final SysDeptService sysDeptService;
    private final SysUserDeptService sysUserDeptService;

    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request, String deptId) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        // 查部门用户
        List<String> userIds = null;
        if (StringUtils.isNotBlank(deptId)) {
            userIds = sysUserDeptService.getUserIdsByDeptId(deptId);
            if (userIds.isEmpty()) {
                return PageResponse.empty();
            }
        }

        // 构造查询条件
        LambdaQueryWrapper<SysUser> wrapper = buildWrapper(request);
        if (userIds != null) {
            wrapper.in(SysUser::getId, userIds);
        }

        Page<SysUser> page = this.page(buildPage(request), wrapper);
        return PageResponse.of(page.getRecords(), (int) page.getTotal(),
                request.getPageSize(), request.getCurrentPage());
    }


    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysUser> page = this.page(buildPage(request), buildWrapper(request));
        return PageResponse.of(page.getRecords(), (int) page.getTotal(),
                request.getPageSize(), request.getCurrentPage());
    }
    private LambdaQueryWrapper<SysUser> buildWrapper(UserPageQueryRequest request) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(StringUtils.isNotBlank(request.getUserId()), SysUser::getId, request.getUserId());
        wrapper.eq(StringUtils.isNotBlank(request.getUsername()), SysUser::getUsername, request.getUsername());
        wrapper.like(StringUtils.isNotBlank(request.getRealname()), SysUser::getRealname, request.getRealname());
        wrapper.like(StringUtils.isNotBlank(request.getPhone()), SysUser::getPhone, request.getPhone());
        wrapper.like(StringUtils.isNotBlank(request.getRankName()), SysUser::getRankName, request.getRankName());
        wrapper.like(StringUtils.isNotBlank(request.getPositionName()), SysUser::getPositionName, request.getPositionName());

        return wrapper;
    }
    private Page<SysUser> buildPage(UserPageQueryRequest request) {
        return new Page<>(request.getCurrentPage(), request.getPageSize());
    }



    @Override
    public SysUser findByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }

    @Override
    public List<SysUser> getUsersByUserSantongyiId(List<String> userSantongyiIds) {
        if (userSantongyiIds.isEmpty()) {
            return new ArrayList<>();
        }

        return this.lambdaQuery().in(SysUser::getUserSantongyiId, userSantongyiIds).list();
    }

    @Override
    public List<Map<String, String>> getUserInfo(String customCode, String modelCode) {
        return baseMapper.getUserInfo(customCode, modelCode);
    }

    @Override
    public SysUser getUserInfoByUsernameOrRealName(String keyWord) {
        // 使用 MyBatis-Plus 查询
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(SysUser::getUsername, keyWord)
                .or()
                .like(SysUser::getRealname, keyWord);
        SysUser one = this.getOne(wrapper);
        if(StrUtil.isNotBlank(one.getUserAllPath())){
            String[] split = one.getUserAllPath().split("\\\\");
            one.setDept(split.length > 3 ? split[3] : "");
            one.setUnit(split.length > 2 ? split[3] : "");
        }
        return one;
    }

    @Override
    public Long getCoveredPeopleNumber() {
        return baseMapper.getCoveredPeopleNumber();
    }

    @Override
    public PageResponse<SysUserSynVO> selectMyPage(LianzhengRequest request) {
        if (request.getCurrent() <= 0 || request.getSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysUserSynVO> page = new Page<>(request.getCurrent(), request.getSize());

        // 获取所有部门列表
        List<SysDept> allDeptList = sysDeptService.getDeptList();

        // 处理 deptId：获取该部门及其所有子部门的 ID 集合
        Collection<String> targetDeptIds = null;
        if (request.getDeptId() != null && !request.getDeptId().isEmpty()) {
            targetDeptIds = getAllSubDeptIds(request.getDeptId(), allDeptList);
            if (targetDeptIds.isEmpty()) {
                return PageResponse.of(Collections.emptyList(), 0, request.getSize(), request.getCurrent());
            }
        }

        // 执行查询
        Page<SysUserSynVO> ans = baseMapper.selectMyPage(page, request.getCode(), request.getName(), targetDeptIds);
        List<SysUserSynVO> records = ans.getRecords();

        // 解析 area 字段（建议后续优化为独立字段）
        records.forEach(sysUserSynVO -> {
            String[] parts = sysUserSynVO.getArea().split("\\\\");
            String area = parts.length >= 3 ? parts[2].trim() : null;
            String dept = parts.length > 4 ? parts[3].trim() : null;
            sysUserSynVO.setArea(area);
            sysUserSynVO.setDept(dept);
        });

        return PageResponse.of(records, (int) ans.getTotal(), request.getSize(), request.getCurrent());
    }

    public Set<String> getAllSubDeptIds(String rootDeptId, List<SysDept> allDepts) {
        Set<String> result = new HashSet<>();
        collectSubDeptIds(rootDeptId, allDepts, result);
        return result;
    }

    private void collectSubDeptIds(String parentId, List<SysDept> allDepts, Set<String> result) {
        result.add(parentId);
        for (SysDept dept : allDepts) {
            if (Objects.equals(dept.getParentId(), parentId)) {
                collectSubDeptIds(dept.getId(), allDepts, result);
            }
        }
    }

    @Override
    public UserNumInDeptVO getCountByDept(String deptId) {
        if (deptId == null || deptId.isEmpty()) {
            return new UserNumInDeptVO(0, 0, 0);
        }

        // 获取所有部门列表（建议缓存）
        List<SysDept> allDeptList = sysDeptService.getDeptList();

        // 获取该部门及其所有子部门的 ID 集合
        Set<String> deptIds = getAllSubDeptIds(deptId, allDeptList);

        if (deptIds.isEmpty()) {
            return new UserNumInDeptVO(0, 0, 0);
        }

        // 查询统计
        return baseMapper.getCountByDept(deptIds);
    }

//    @Override
//    public List<TreeNode> getAllUserTreeList() {
//
//        // 1. 获取部门树
//        List<TreeNode> deptTree = sysDeptService.getAllDeptTreeList();
////
////        // 2. 查询所有用户
////        List<SysUser> users = this.list();
////        if (users == null || users.isEmpty()) {
////            return null; // 没人就返回空结构
////        }
////
////        // 3. 将部门ID -> 用户列表映射
////        Map<String, List<SysUser>> deptUserMap = new HashMap<>();
////        for (SysUser user : users) {
////
////            String deptId = user.getDept();
////
////            // 跳过没有部门的用户（null key 不允许）
////            if (StringUtils.isBlank(deptId)) {
////                continue;
////            }
////
////            deptUserMap.computeIfAbsent(deptId, k -> new ArrayList<>()).add(user);
////        }
//
//        // 4. 把用户挂到部门树
//        attachUsers(deptTree);
//
//        // 过滤掉没有用户的部门
//        return removeEmptyDept(deptTree);
//    }

    @Override
    public List<TreeNode> getAllUserTreeList() {
        // 1. 获取部门树（树结构已成型）
        List<TreeNode> deptTree = sysDeptService.getAllDeptTreeList();

        // 2. 一次查出所有用户-部门关系
        List<UserDeptRelation> relations = sysUserDeptService.getAllUsersWithDept();
        if (relations == null || relations.isEmpty()) {
            return new ArrayList<>(); // 无关系直接返回空树或部门树视情况
        }

        relations = relations.stream()
                .filter(Objects::nonNull)                  // 过滤掉空对象
                .filter(r -> r.getUserId() != null)        // 过滤掉 userId 空
                .filter(r -> r.getDeptId() != null)        // 过滤掉 deptId 空
                .toList();

        // 3. 收集所有 userId（去重），一次批量查询用户信息
        List<String> userIds = relations.stream()
                .map(UserDeptRelation::getUserId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        if (userIds.isEmpty()) {
            return new ArrayList<>();
        }

        List<SysUser> users = this.listByIds(userIds); // 批量拉取
        if (users == null || users.isEmpty()) {
            return new ArrayList<>();
        }

        // 4. 构建 userId -> SysUser 映射（方便内存查找）
        Map<String, SysUser> userMap = users.stream()
                .collect(Collectors.toMap(SysUser::getId, Function.identity(), (a, b) -> a, LinkedHashMap::new));

        // 5. 在内存中按 deptId 分组并去重（按 userId 保证唯一）
//        Map<String, List<SysUser>> deptUserMap = new HashMap<>();
//        for (UserDeptRelation rel : relations) {
//            String deptId = rel.getDeptId();
//            String uid = rel.getUserId();
//            if (deptId == null || uid == null) continue;
//
//            SysUser sysUser = userMap.get(uid);
//            if (sysUser == null) continue; // 可能用户已被删除，忽略
//
//            // 使用LinkedHashMap临时去重并保持顺序
//            List<SysUser> list = deptUserMap.computeIfAbsent(deptId, k -> new ArrayList<>());
//            boolean exists = list.stream().anyMatch(u -> u.getId().equals(uid));
//            if (!exists) list.add(sysUser);
//        }
        Map<String, List<SysUser>> deptUserMap = new HashMap<>();
        for (UserDeptRelation rel : relations) {
            String deptId = rel.getDeptId();
            String uid = rel.getUserId();
            if (deptId == null || uid == null) continue;

            SysUser sysUser = userMap.get(uid);
            if (sysUser == null) continue;

            //得到deptId作为key，SysUser产生列表作为value
            //computeIfAbsent方法是一个类似getValue的方法，用来返回dept对应value，但返回的是引用，意味着对返回值进行修改，原本map中的value也会变
            //这方法用来建立一个map，遍历应该称为map的key的数组，如果key不存在，就插入，如果key对应的value不存在，就计算一个后插入，返回这个value，用来后续修改
            List<SysUser> list = deptUserMap.computeIfAbsent(deptId, k -> new ArrayList<>());
            boolean exists = list.stream().anyMatch(u -> u.getId().equals(uid));
            if (!exists) list.add(sysUser);
        }

        // 6. 给部门树挂用户
        attachUsers(deptTree, deptUserMap);

        // 7. 移除没有用户的部门
        return removeEmptyDept(deptTree);
    }

    /**
     * 把用户挂到部门节点（使用缓存的 deptUserMap）
     */
    private void attachUsers(List<TreeNode> nodes, Map<String, List<SysUser>> deptUserMap) {

        for (TreeNode node : nodes) {

            // 1. 递归挂子部门
            if (node.getChildren() != null && !node.getChildren().isEmpty()) {
                attachUsers(node.getChildren(), deptUserMap);
            }

            // 2. 当前部门的用户列表
            List<SysUser> userList = deptUserMap.get(node.getId());
            if (userList == null || userList.isEmpty()) {
                continue; // 没有用户，跳过
            }

            // 3. 创建用户节点并挂到 children 下
            for (SysUser user : userList) {
                node.getChildren().add(
                        new TreeNode(
                                user.getId(),
                                user.getRealname() + "【" + user.getUsername() + "】",
                                "user",
                                new ArrayList<>()
                        )
                );
            }
        }
    }

    /**
     * 移除没有用户的部门
     * - 用户节点永远保留
     * - 部门节点如果过滤后没有任何 children（即无用户、无子部门）则移除
     */
    private List<TreeNode> removeEmptyDept(List<TreeNode> nodes) {
        List<TreeNode> result = new ArrayList<>();

        for (TreeNode node : nodes) {

            // 用户节点直接保留
            if ("user".equals(node.getType())) {
                result.add(node);
                continue;
            }

            // 处理子节点（部门）
            if (node.getChildren() != null && !node.getChildren().isEmpty()) {
                node.setChildren(removeEmptyDept(node.getChildren()));
            }

            // 部门节点：如果处理完后还有 children（说明有用户或子部门）
            if (node.getChildren() != null && !node.getChildren().isEmpty()) {
                result.add(node);
            }
        }

        return result;
    }

    @Override
    public Long getTotalUserCount() {
        return baseMapper.getTotalUserCount();
    }

}




