package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 权限菜单关联表
 * @TableName sys_permission_menu
 */
@TableName(value = "sys_permission_menu")
@Data
public class SysPermissionMenu extends BaseEntity implements Serializable {

    /**
     * 权限ID
     */
    @TableField(value = "permission_id")
    private String permissionId;

    /**
     * 菜单ID
     */
    @TableField(value = "menu_id")
    private String menuId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
