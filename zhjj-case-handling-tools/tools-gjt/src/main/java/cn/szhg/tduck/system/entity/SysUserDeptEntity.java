package cn.szhg.tduck.system.entity;

import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户和用户组关联 sys_user_dept,一定要有SysBaseEntity,保证有逻辑删除
 *
 * @author wcr
 */
@Schema(description = "系统用户与部门关系对象实体类")
@Data
@TableName("sys_user_dept")
@EqualsAndHashCode(callSuper = false)
public class SysUserDeptEntity extends SysBaseEntity<SysUserDeptEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @Schema(description = "用户主键")
    private String userId;

    /**
     * 部门主键
     */
    @Schema(description = "部门主键")
    private String deptId;

    /**
     * 用户在该部门对应的排序值
     */
    @Schema(description = "用户在该部门对应的排序值")
    private Integer userSort;

    /**
     * 用户的所属类型('0':隶属关;'1':职能部门)
     */
    @Schema(description = "用户的所属类型('0':隶属关;'1':职能部门)")
    private String userFlag;

    /**
     * 用户的职级(处级、科级、关长、处长、科长、组长等等)
     */
    @Schema(description = "用户的职级(处级、科级、关长、处长、科长、组长等等)")
    private String userRankName;

    /**
     * 用户账号
     */
    @Schema(description = "用户账号,即关号")
    @TableField(exist = false)
    private String username;

    /**
     * 用户姓名
     */
    @Schema(description = "用户姓名")
    @TableField(exist = false)
    private String realname;

}
