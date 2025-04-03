package cn.szhg.tduck.system.entity;

import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

/**
 * 部门表 sys_dept
 *
 * @author smalljop
 */
@Schema(description = "系统部门对象实体类")
@Data
@TableName("sys_dept")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SysDeptEntity extends SysBaseEntity<SysDeptEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 部门名称
     */
    @Schema(description = "部门名称")
    @Size(max = 200, message = "部门名称长度不能超过100个字符")
    private String name;

    /**
     * 部门父节点Id
     */
    @Schema(description = "部门父节点Id")
    private String parentId;

    /**
     * 部门父节点路径列表
     */
    @Schema(description = "部门父节点路径列表")
    private String parentIds;

    /**
     * 部门图片
     */
    @Schema(description = "部门图片")
    private String picFile;

    /**
     * 部门简称
     */
    @Schema(description = "部门简称")
    private String alias;

    /**
     * 显示顺序
     */
    @OrderBy(asc = true)
    @Schema(description = "显示顺序")
    private Integer sort;

    /**
     * 部门编码
     */
    @Schema(description = "部门编码")
    private String deptCode;

    /**
     * 部门类型('0':隶属关;'1':职能部门)
     */
    @Schema(description = "部门类型('0':隶属关;'1':职能部门)")
    private String deptType;

    /**
     * 备注
     */
    @Schema(description = "备注")
    @Size(max = 200, message = "备注长度不能超过200个字符")
    private String remarks;

    /**
     * 主体权限id
     */
    @Schema(description = "主体权限id")
    private String mainId;

    /**
     * 主体权限名称
     */
    @Schema(description = "主体权限名称")
    private String mainName;

    /**
     * 机构ID
     */
    @Schema(description = "机构ID")
    private String orgId;

    /**
     * 机构名称
     */
    @Schema(description = "机构名称")
    private String orgName;

    /**
     * 部门的全路径
     */
    @Schema(description = "部门的全路径")
    private String deptAllPath;

    /**
     * 部门的状态:('0':正常,'1':停用)
     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}*
     */
    @Schema(description = "部门的状态:('0':正常,'1':停用)")
    private String status;

    /**
     * 负责人,新字段,如果有影响可以考虑删除
     */
    @Schema(description = "负责人")
    private String leader;

    /**
     * 联系电话,新字段,如果有影响可以考虑删除
     */
    @Schema(description = "联系电话")
    private String phone;

    /**
     * 邮箱,新字段,如果有影响可以考虑删除
     */
    @Schema(description = "邮箱")
    private String email;

    /**
     * 部门名称
     */
    @Schema(description = "部门名称")
    @TableField(exist = false)
    private String deptName;

    /**
     * 部门父节点名称
     */
    @Schema(description = "部门父节点名称")
    @TableField(exist = false)
    private String parentName;

    /**
     * 子部门列表
     */
    @Schema(description = "子部门列表")
    @TableField(exist = false)
    private List<SysDeptEntity> children = new ArrayList<>();

    public String getDeptName() {
        if (StrUtil.isBlank(deptName)) {
            return name;
        }
        return deptName;
    }
}
