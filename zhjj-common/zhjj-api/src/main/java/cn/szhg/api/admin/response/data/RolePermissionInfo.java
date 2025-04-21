package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 角色权限关联信息
 *
 * @author 30597
 * @since 2025-04-18 11:43
 */
@Data
public class RolePermissionInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    
    /**
     * 关联ID
     */
    private String id;

    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 权限ID
     */
    private String permissionId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
} 