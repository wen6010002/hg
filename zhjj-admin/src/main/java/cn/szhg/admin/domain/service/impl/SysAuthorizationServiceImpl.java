package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysUserModelCustoms;
import cn.szhg.admin.domain.entity.SysUserRole;
import cn.szhg.admin.domain.entity.convertor.SysUserModelCustomConvertor;
import cn.szhg.admin.domain.service.SysAuthorizationService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserModelCustomsService;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.domain.entity.request.AuthRoleRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.admin.domain.entity.vo.RoleVO;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.admin.domain.entity.vo.UserModelCustomVO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class SysAuthorizationServiceImpl implements SysAuthorizationService {

    private final SysRoleService sysRoleService;
    private final SysUserRoleService sysUserRoleService;
    private final SysUserModelCustomsService sysUserModelCustomsService;

    private List<RoleVO> buildRoleVOs(List<String> userRoleIds) {
        // 查询所有角色，并按 type 排序
        QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
        wrapper.lambda().orderByAsc(SysRole::getType);
        List<SysRole> roles = sysRoleService.list(wrapper);

        // 分组
        Map<String, List<SysRole>> grouped = roles.stream()
                .collect(Collectors.groupingBy(r -> {
                    String t = r.getType();
                    return t == null ? "默认" : t;
                }));

        // 转成 RoleVO 列表
        return grouped.entrySet().stream()
                .map(entry -> {
                    String type = entry.getKey();
                    List<SysRole> roleList = entry.getValue();

                    // 转换 RoleInfo 列表
                    List<RoleInfo> infos = roleList.stream()
                            .map(role -> {
                                RoleInfo info = new RoleInfo();
                                info.setId(role.getId());
                                info.setName(role.getName());
                                return info;
                            })
                            .collect(Collectors.toList());

                    // 若 userRoleIds 为空表示不需要筛选
                    List<String> selectedIds = (userRoleIds == null)
                            ? Collections.emptyList()
                            : roleList.stream()
                            .map(SysRole::getId)
                            .filter(userRoleIds::contains)
                            .collect(Collectors.toList());

                    RoleVO vo = new RoleVO();
                    vo.setName(type);
                    vo.setList(infos);
                    vo.setSelectedIds(selectedIds);
                    return vo;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<UserModelCustomVO> authData(String userId) {
        List<String> userModelCustomsIds = sysUserModelCustomsService.getUserModelCustomsIdsByUserId(userId);
        return buildUserModelCustomsVOs(userModelCustomsIds);
    }

    private boolean applyDataForSingleUser(String userId, List<String> newModelCustomsIds){
        // 删除旧的数据权限
        sysUserModelCustomsService.remove(
                new LambdaQueryWrapper<SysUserModelCustoms>()
                        .eq(SysUserModelCustoms::getUserId, userId)
        );

        // 添加新数据权限
        if (newModelCustomsIds != null && !newModelCustomsIds.isEmpty()) {
            List<SysUserModelCustoms> userModelCustomsList = newModelCustomsIds.stream()
                    .map(id -> {
                        SysUserModelCustoms userModelCustoms = new SysUserModelCustoms();
                        userModelCustoms.setUserId(userId);
                        userModelCustoms.setModelId(id);
                        return userModelCustoms;
                    })
                    .toList();
            return sysUserModelCustomsService.saveBatch(userModelCustomsList);
        }
        return true;
    }

    @Override
    @Transactional
    public boolean authData(AuthRoleRequest request) {
        String userId = request.getUserId();

        try {
            // 扁平化数据权限id
            List<String> modelCustomsIds = request.getSelectedIds().stream()
                    .flatMap(info -> info.getSelectedIds().stream())
                    .distinct()
                    .toList();

            return applyDataForSingleUser(userId, modelCustomsIds);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private List<UserModelCustomVO> buildUserModelCustomsVOs(List<String> userModelCustomsIds) {
        QueryWrapper<SysUserModelCustoms> wrapper = new QueryWrapper<>();
        wrapper.lambda().orderByAsc(SysUserModelCustoms::getModelId);
        List<SysUserModelCustoms> roles = sysUserModelCustomsService.list(wrapper);

        // 分组
        Map<String, List<SysUserModelCustoms>> grouped = roles.stream()
                .collect(Collectors.groupingBy(r -> {
                    String t = r.getModelId();
                    return t == null ? "默认" : t;
                }));

        // 转成 UserModelCustomVO 列表
        return grouped.entrySet().stream()
                .map(entry -> {
                    String modelId = entry.getKey();
                    List<SysUserModelCustoms> userModelCustomsList = entry.getValue();

                    List<UserModelCustomInfo> infos = SysUserModelCustomConvertor.INSTANCE.mapToVo(userModelCustomsList);

                    List<String> selectedIds = (userModelCustomsIds == null)
                            ? Collections.emptyList()
                            : userModelCustomsList.stream()
                            .map(SysUserModelCustoms::getId)
                            .filter(userModelCustomsIds::contains)
                            .toList();
                    UserModelCustomVO vo = new UserModelCustomVO();
                    vo.setModelId(modelId);
                    vo.setList(infos);
                    vo.setSelectedIds(selectedIds);
                    return vo;
                })
                .collect(Collectors.toList());
    }
    /**
     * 旧方法：需要查用户已拥有角色
     */
    @Override
    public List<RoleVO> authRole(String userId) {
        List<String> userRoleIds = sysUserRoleService.getRolesIdsByUserId(userId);
        return buildRoleVOs(userRoleIds);
    }


    /**
     * 新方法：不需要过滤用户角色
     */
    @Override
    public List<RoleVO> multChar() {
        return buildRoleVOs(null); // 或 Collections.emptyList()
    }

    /**
     * 给单个用户授权（删除旧角色 + 插入新角色）
     */
    private boolean applyRoleForSingleUser(String userId, List<String> newRoleIds) {

        // 删除用户所有角色
        sysUserRoleService.remove(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getUserId, userId)
        );


        // 插入新角色
        if (!newRoleIds.isEmpty()) {
            List<SysUserRole> inserts = newRoleIds.stream().map(roleId -> {
                SysUserRole item = new SysUserRole();
                item.setUserId(userId);
                item.setRoleId(roleId);
                return item;
            }).toList();

            sysUserRoleService.saveBatch(inserts);

        }
        return true;
    }
    @Transactional
    public boolean authRole(AuthRoleRequest request) {
        String userId = request.getUserId();

        try {
            // 扁平化角色ID
            List<String> newRoleIds = request.getSelectedIds().stream()
                    .flatMap(info -> info.getSelectedIds().stream())
                    .distinct()
                    .toList();

            return applyRoleForSingleUser(userId, newRoleIds);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    @Transactional
    public boolean multAuthRole(AuthRoleRequest request) {

        List<String> userIds = request.getMultUserCheckID();

        System.out.println("进入 multAuthRole");
        System.out.println("userIds = " + userIds);

        if (userIds == null) {
            System.out.println("userIds 是 null");
        }
        if (userIds != null && userIds.isEmpty()) {
            System.out.println("userIds 是空数组");
        }

        if (userIds == null || userIds.isEmpty()) {
            return false;
        }

        try {
            List<String> newRoleIds = request.getSelectedIds().stream()
                    .flatMap(info -> info.getSelectedIds().stream())
                    .distinct()
                    .toList();

            for (String userId : userIds) {
                System.out.println("真正循环授权 userId = " + userId);
                boolean ok = applyRoleForSingleUser(userId, newRoleIds);
                if (!ok) return false;
            }
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }




}
