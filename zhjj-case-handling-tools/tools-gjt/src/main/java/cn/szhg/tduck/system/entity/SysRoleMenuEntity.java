package cn.szhg.tduck.system.entity;

import cn.szhg.tduck.common.entity.SysRelationBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 角色和菜单关联 sys_role_menu
 *
 * @author smalljop
 */
@Schema(description = "角色和菜单关联对象类")
@Data
@TableName("sys_role_menu")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SysRoleMenuEntity extends SysRelationBaseEntity<SysRoleMenuEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    @Schema(description = "角色ID")
    private String roleId;

    /**
     * 菜单ID
     */
    @Schema(description = "菜单ID")
    private String menuId;


}
