package cn.szhg.admin.facade;


import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.api.admin.service.SysPermissionFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


/**
 * 权限服务实现类
 *
 * @author 30597
 * @since 2025-04-18 14:25
 */
@Slf4j
@Service
@DubboService(version = "1.0.0")
public class SysPermissionFacadeServiceImpl implements SysPermissionFacadeService {

    @Autowired
    private SysPermissionService sysPermissionService;

    @Override
    public PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request) {
        return sysPermissionService.pageQuery(request);
    }


    @Override
    public SingleResponse<PermissionInfo> getPermissionInfoById(String permissionId) {
        // 1.根据权限ID查询权限信息
        SysPermission permission = sysPermissionService.getById(permissionId);
        // 2.判断权限是否存在
        if (permission == null) {
            return SingleResponse.fail(AdminErrorCode.PERMISSION_NOT_FOUND);
        }
        return SingleResponse.of(SysPermissionConvertor.INSTANCE.mapToVo(permission));
    }
}
