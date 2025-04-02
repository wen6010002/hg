package cn.szhg.tduck.system.entity;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 角色表 sys_role
 *
 * @author smalljop
 */
@Schema(description = "系统角色对象实体类")
@Data
@TableName("sys_role")
@ExcelIgnoreUnannotated
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SysRoleEntity extends SysBaseEntity<SysRoleEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 角色名称
     */
    @Schema(description = "角色名称")
    @ExcelProperty(value = "角色名称")
    @NotBlank(message = "角色名称不能为空")
    @Size(max = 30, message = "角色名称长度不能超过30个字符")
    private String roleName;

    /**
     * 角色权限
     */
    @Schema(description = "角色权限")
    @ExcelProperty(value = "角色权限")
    @NotBlank(message = "权限字符不能为空")
    @Size(max = 100, message = "权限字符长度不能超过100个字符")
    private String roleKey;

    /**
     * 角色排序
     */
    @Schema(description = "角色排序")
    @OrderBy(asc = true)
    private Integer sort;

    /**
     * 数据范围（1：所有数据权限；2：自定义数据权限；3：本部门数据权限；4：本部门及以下数据权限；5：仅本人数据权限）
     */
    @Schema(description = "数据范围（1：所有数据权限；2：自定义数据权限；3：本部门数据权限；4：本部门及以下数据权限；5：仅本人数据权限）")
//    @ExcelProperty(value = "数据范围", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(readConverterExp = "1=所有数据权限,2=自定义数据权限,3=本部门数据权限,4=本部门及以下数据权限,5=仅本人数据权限")
    private String dataScope;

    /**
     * 菜单树选择项是否关联显示（ 0：父子不互相关联显示 1：父子互相关联显示）,默认为1
     */
    @Schema(description = "菜单树选择项是否关联显示（ 0：父子不互相关联显示 1：父子互相关联显示）,默认为1")
    private Boolean menuCheckStrictly;

    /**
     * 部门树选择项是否关联显示（0：父子不互相关联显示 1：父子互相关联显示 ）,默认为1
     */
    @Schema(description = "部门树选择项是否关联显示（0：父子不互相关联显示 1：父子互相关联显示 ）,默认为1")
    private Boolean deptCheckStrictly;

    /**
     * 角色状态（0正常 1停用）
     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}*
     */
    @Schema(description = "角色状态（0正常 1停用）")
//    @ExcelProperty(value = "角色状态", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;

    /**
     * 角色所属模块类型
     * {@link com.tduck.cloud.system.constant.enums.ModuleTypeEnum}
     */
    @Schema(description = "角色所属模块类型")
    private Integer moduleType;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

    /**
     * 用户是否存在此角色标识 默认不存在
     */
    @Schema(description = "用户是否存在此角色标识 默认不存在")
    @TableField(exist = false)
    private Boolean flag;

    /**
     * 菜单组id列表
     */
    @Schema(description = "菜单组id列表")
    @TableField(exist = false)
    private List<String> menuIds;

    /**
     * 部门组（数据权限）
     */
    @Schema(description = "部门组（数据权限）")
    @TableField(exist = false)
    private List<String> deptIds;

    public SysRoleEntity(String id) {
        this.setId(id);
    }

    /**
     * 通过roleId判断是否为【管理员】角色id*
     *
     * @param roleId 角色id
     * @return 是否为【管理员】
     */
    public static boolean isAdmin(String roleId) {
        return ObjectUtil.isNotNull(roleId) && StrUtil.equals(roleId, CommonConstants.ROLE_SUPER_ADMIN_ID);
    }

    /**
     * 判断是否为【管理员】*
     *
     * @return 是否为【管理员】
     */
    @JsonIgnore
    public boolean isAdmin() {
        return isAdmin(this.getId());
    }

}
