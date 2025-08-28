package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 角色权限关联表
 * @TableName sys_role_permission
 */
@TableName(value ="sys_role_permission")
@Data
public class SysRolePermission extends BaseEntity implements Serializable {
    /**
     * 角色ID
     */
    @TableField(value = "role_id")
    private String roleId;

    /**
     * 权限ID
     */
    @TableField(value = "permission_id")
    private String permissionId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
