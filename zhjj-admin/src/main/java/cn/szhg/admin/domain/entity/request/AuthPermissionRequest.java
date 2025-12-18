package cn.szhg.admin.domain.entity.request;

import lombok.Data;

import java.util.List;

/**
 * 角色授权权限请求
 */
@Data
public class AuthPermissionRequest {

    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 权限ID列表
     */
    private List<String> permissionIds;
}
