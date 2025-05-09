package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 权限表 服务接口
 */
public interface SysPermissionService extends IService<SysPermission> {


    /**
     * 分页查询权限信息
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request);

}