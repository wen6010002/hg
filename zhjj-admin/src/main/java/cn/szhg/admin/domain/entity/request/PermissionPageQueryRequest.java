package cn.szhg.admin.domain.entity.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 权限分页查询请求对象
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PermissionPageQueryRequest extends PageRequest {

    /**
     * 权限名称（模糊查询）
     */
    private String name;

    /**
     * 权限标识（模糊查询）
     */
    private String permit;

    /**
     * 权限类型（精确查询）
     */
    private String type;
}
