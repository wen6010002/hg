package cn.szhg.tduck.system.entity;

import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户对象 sys_user
 *
 * @author smalljop
 */
@Schema(description = "系统用户对象实体类")
@Data
@TableName("sys_user")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SysUserEntity extends SysBaseEntity<SysUserEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 用户账号
     */
    @Schema(description = "用户账号,为关员的关号")
    @ExcelProperty(value = "登录名称")
    @NotBlank(message = "用户账号不能为空")
    @Size(max = 100, message = "用户账号长度不能超过100个字符")
    private String username;

    /**
     * 用户姓名
     */
    @Schema(description = "用户姓名,为关员的姓名")
    @ExcelProperty(value = "用户名称")
    @Size(max = 100, message = "用户姓名长度不能超过100个字符")
    private String realname;

    /**
     * 用户头像
     */
    @Schema(description = "用户头像")
    private String portrait;

    /**
     * 密码
     */
    @Schema(description = "密码")
    private String password;

    /**
     * 盐加密
     */
    @Schema(description = "盐加密")
    private String salt;

    /**
     * 用户邮箱
     */
    @Schema(description = "用户邮箱")
    @ExcelProperty(value = "用户邮箱")
    @Email(message = "邮箱格式不正确")
    @Size(max = 50, message = "邮箱长度不能超过50个字符")
    private String email;

    /**
     * 手机号码
     */
    @Schema(description = "手机号码")
    @ExcelProperty(value = "手机号码")
    @Size(max = 11, message = "手机号码长度不能超过11个字符")
    private String phone;

    /**
     * 部门编号
     */
    @Schema(description = "部门编号")
    @ExcelProperty(value = "部门编号")
//    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.IMPORT)
    private String deptId;

    /**
     * 组织机构编号
     */
    @Schema(description = "组织机构编号")
    private String orgId;

    /**
     * 备注
     */
    @Schema(description = "备注")
    @Size(max = 200, message = "备注长度不能超过200个字符")
    private String remarks;

    /**
     * 分管领导电话,默认为null,不用管
     */
    @Schema(description = "分管领导电话,默认为null,不用管")
    private String leadPhone;

    /**
     * 法人电话,默认为null,不用管
     */
    @Schema(description = "法人电话,默认为null,不用管")
    private String legalPhone;

    /**
     * 用户权限（'0':所有权限,'1':机构权限,'2':部门权限。默认为'1'),不用管
     */
    @Schema(description = "用户权限（'0':所有权限,'1':机构权限,'2':部门权限)。默认为'1',不用管")
    private String permissions;

    /**
     * 未知,默认为'0',不用管
     */
    @Schema(description = "未知,默认为'0',不用管")
    @TableField(value = "isbig")
    private String isbig;

    /**
     * 首页风格,默认为'0',不用管
     */
    @Schema(description = "首页风格,默认为'0',不用管")
    @TableField(value = "indextype")
    private String indextype;

    /**
     * 职务,默认为null,不用管
     */
    @Schema(description = "职务,默认为null,不用管")
    private String duty;

    /**
     * 身份证,默认为null,不用管
     */
    @Schema(description = "身份证,默认为null,不用管")
    @TableField(value = "idcard")
    private String idcard;

    /**
     * 关员关号,一般与username一样
     */
    @Schema(description = "关员关号,一般与username一样")
    private String customsNumber;

    /**
     * 用户的所属类型('0':隶属关;'1':职能部门)
     */
    @Schema(description = "用户的所属类型('0':隶属关;'1':职能部门)")
    private String userFlag;

    /**
     * 用户在所在的部门的排序值,一般用 ORDER BY sort ASC
     */
    @Schema(description = "用户在所在的部门的排序值,一般用 ORDER BY sort ASC ")
    private Integer sort;

    /**
     * 用户的行政级别(处级、科级、关长、处长、科长、组长等等)
     */
    @Schema(description = "用户的行政级别(处级、科级、关长、处长、科长、组长等等)")
    private String rankName;

    /**
     * 用户的全路径
     */
    @Schema(description = "用户的全路径")
    private String userAllPath;

    /**
     * 用户在三统一的id
     */
    @Schema(description = "用户在三统一的id")
    @TableField(value = "user_santongyi_id")
    private String userSantongyiId;

    /**
     * 用户姓名的拼音
     */
    @Schema(description = "用户姓名的拼音")
    @TableField(value = "pingyin_name")
    private String pingyinName;

    /**
     * 账号状态（'0':正常;'1':停用;'-1':删除）
     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}
     */
    @Schema(description = "账号状态（'0':正常;'1':停用;'-1':删除）")
//    @ExcelProperty(value = "账号状态", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(readConverterExp = "0=正常,1=停用,-1=删除")
    private String status;

    /**
     * 部门名称
     */
    @Schema(description = "部门名称")
    @TableField(exist = false)
    private String deptName;

    /**
     * 用户的职级(处级、科级、关长、处长、科长、组长等等),就是 rankName
     */
    @Schema(description = "用户的职级")
    @TableField(exist = false)
    private String userRankName;

    /**
     * 最后登录IP,新字段,如果有影响可以考虑删除
     */
    @Schema(description = "最后登录IP")
    @ExcelProperty(value = "最后登录IP")
    private String loginIp;

    /**
     * 最后登录时间,新字段,如果有影响可以考虑删除
     */
    @Schema(description = "最后登录时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private LocalDateTime loginDate;

    /**
     * 用户性别,新字段,如果有影响可以考虑删除
     */
    @Schema(description = "用户性别(0=男,1=女,2=未知)")
//    @ExcelProperty(value = "用户性别", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(readConverterExp = "0=男,1=女,2=未知")
    private String sex;

    /**
     * 部门对象,后续删除换成deptList
     */
    @Schema(description = "部门对象", implementation = SysDeptEntity.class)
    @TableField(exist = false)
    private SysDeptEntity dept;

    /**
     * 标准用户姓名格式：【用户名】真名（推荐使用）,如 【53123456】张三
     */
    @Schema(description = "标准用户姓名格式：【用户名】真名（推荐使用）,如 【53123456】张三")
    @TableField(exist = false)
    private String standardName;

    /**
     * 部门对象列表
     */
    @Schema(description = "部门对象列表")
    @TableField(exist = false)
    private List<SysDeptEntity> deptList;

    /**
     * 角色对象列表
     */
    @Schema(description = "角色对象列表")
    @TableField(exist = false)
    private List<SysRoleEntity> roles;

    /**
     * 角色组
     */
    @Schema(description = "角色组")
    @TableField(exist = false)
//    @ExcelProperty(value = "角色Id", converter = ExcelLongListConvert.class)
//    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.IMPORT)
    private List<String> roleIds;

    /**
     * 岗位组
     */
    @Schema(description = "岗位组")
    @TableField(exist = false)
//    @ExcelProperty(value = "部门岗位Id", converter = ExcelLongListConvert.class)
//    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.IMPORT)
    private List<String> postIds;

    /**
     * 根据用户id判断是否为管理员
     *
     * @param userId 用户id
     * @return 是否为管理员用户
     */
    public static boolean isAdmin(String userId) {
        return userId != null && StrUtil.equals(userId, CommonConstants.USER_SUPER_ADMIN_ID);
    }

    /**
     * 是否为管理员用户
     *
     * @return 是否为管理员用户
     */
    @JsonIgnore
    public boolean isAdmin() {
        return isAdmin(this.getId());
    }

    /**
     * 获取密码
     *
     * @return 密码
     */
    @JsonIgnore
    @JsonProperty
    public String getPassword() {
        return password;
    }

    /**
     * 获取标准格式：【用户名】真名（推荐使用）,如 【53123456】张三
     **/
    public String getStandardName() {
        return "【" + username + "】 " + realname;
    }
}
