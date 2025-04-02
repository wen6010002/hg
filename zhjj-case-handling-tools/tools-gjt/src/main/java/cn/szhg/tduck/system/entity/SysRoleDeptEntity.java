package cn.szhg.tduck.system.entity;

import cn.szhg.tduck.common.entity.SysRelationBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色和部门关联 sys_role_dept
 *
 * @author smalljop
 */
@Schema(description = "角色和部门关联对象类")
@Data
@TableName("sys_role_dept")
@EqualsAndHashCode(callSuper = false)
public class SysRoleDeptEntity extends SysRelationBaseEntity<SysRoleDeptEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    @Schema(description = "角色ID")
    private String roleId;

    /**
     * 部门ID
     */
    @Schema(description = "部门ID")
    private String deptId;

}
