package cn.szhg.admin.facade;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.service.SysRoleFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.List;

/**
 * 角色服务实现类
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
@Slf4j
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class SysRoleFacadeServiceImpl implements SysRoleFacadeService {

    private final SysRoleService sysRoleService;

    private final SysMenuService sysMenuService;


    @Override
    public SingleResponse<RoleInfo> getRoleInfoById(String roleId) {
        log.info("查询角色ID为{}的角色信息", roleId);
        // 查询角色信息
        RoleInfo roleInfo = sysRoleService.findById(roleId);
        if (roleInfo == null) {
            log.warn("未找到ID为{}的角色信息", roleId);
            return SingleResponse.fail(AdminErrorCode.ROLE_NOT_FOUND);
        }
        // 转换为VO对象
        return SingleResponse.of(roleInfo);
    }

    @Override
    public PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request) {
        return sysRoleService.pageQuery(request);
    }

    @Override
    public MultiResponse<String> getRoleListByType(String type) {
        List<String> ids = sysMenuService.getPermissionsIdByType(type);
        if(CollUtil.isEmpty(ids))return MultiResponse.of(CollUtil.newArrayList());
        return MultiResponse.of(sysRoleService.getRoleListByType(ids));
    }


}
