package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.service.SysAuthRoleService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.response.data.RoleVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class SysAuthRoleServiceImpl implements SysAuthRoleService {

    private final SysRoleService sysRoleService;
    private final SysUserRoleService sysUserRoleService;
    @Override
    public List<RoleVO> authRole(String userId) {
        // 1. 用户已拥有的角色ID
        List<String> userRoleIds = sysUserRoleService.getRolesIdsByUserId(userId);

        // 2. 查询所有角色，并按类型排序
        QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
        wrapper.lambda().orderByAsc(SysRole::getType);
        List<SysRole> roles = sysRoleService.list(wrapper);

        // 3. 按 type 分组
        Map<String, List<SysRole>> grouped = roles.stream()
                .collect(Collectors.groupingBy(r -> {
                    String t = r.getType();
                    return t == null ? "默认" : t;
                }));

        // 4. 转成前端要的结构
        return grouped.entrySet().stream()
                .map(entry -> {
                    String type = entry.getKey();
                    List<SysRole> roleList = entry.getValue();

                    // 转换为 RoleInfo 列表
                    List<RoleInfo> infos = roleList.stream()
                            .map(role -> {
                                RoleInfo info = new RoleInfo();
                                info.setId(role.getId());
                                info.setName(role.getName());
                                return info;
                            })
                            .collect(Collectors.toList());

                    // 过滤：用户拥有哪些属于当前类型的角色
                    List<String> selectedIds = roleList.stream()
                            .map(SysRole::getId)
                            .filter(userRoleIds::contains)
                            .collect(Collectors.toList());

                    // 封装 RoleVO
                    RoleVO vo = new RoleVO();
                    vo.setName(type);
                    vo.setList(infos);
                    vo.setSelectedIds(selectedIds);
                    return vo;
                })
                .collect(Collectors.toList());
    }
}
