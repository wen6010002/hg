package cn.szhg.tduck.system.entity;

import cn.szhg.tduck.common.entity.SysRelationBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户和角色关联 sys_user_role
 *
 * @author smalljop
 */
@Schema(description = "用户和角色关联对象类")
@Data
@TableName("sys_user_role")
@EqualsAndHashCode(callSuper = false)
public class SysUserRoleEntity extends SysRelationBaseEntity<SysUserRoleEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    private String userId;

    /**
     * 角色ID
     */
    @Schema(description = "角色ID")
    private String roleId;

}
