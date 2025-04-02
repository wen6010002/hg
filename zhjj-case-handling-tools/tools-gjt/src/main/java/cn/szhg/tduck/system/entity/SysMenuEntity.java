package cn.szhg.tduck.system.entity;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.util.ArrayList;
import java.util.List;


/**
 * 菜单权限表 sys_menu
 *
 * @author smalljop
 */
@Schema(description = "系统菜单对象实体类")
@Data
@TableName("sys_menu")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SysMenuEntity extends SysBaseEntity<SysMenuEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 菜单名称
     */
    @Schema(description = "菜单名称")
    @Size(max = 100, message = "菜单名称长度不能超过100个字符")
    private String menuName;

    /**
     * 菜单父节点ID
     */
    @Schema(description = "菜单父节点ID")
    @OrderBy(asc = true)
    private String parentId;

    /**
     * 显示顺序
     */
    @Schema(description = "显示顺序")
    @OrderBy(asc = true)
    private Integer sort;

    /**
     * 路由地址
     */
    @Schema(description = "路由地址")
    private String path;

    /**
     * 组件路径
     */
    @Schema(description = "组件路径")
    private String component;

    /**
     * 是否为外链（0是;1否）,默认为'1'
     */
    @Schema(description = "是否为外链（0是;1否）,默认为'1'")
    private String isFrame;

    /**
     * 是否缓存（0:缓存 ;1:不缓存）,默认为'0'
     */
    @Schema(description = "是否缓存（0:缓存 ;1:不缓存）,默认为'0'")
    private String isCache;

    /**
     * 菜单类型（M目录 C菜单 F按钮）
     */
    @Schema(description = "菜单类型（M目录 C菜单 F按钮）")
    private String menuType;

    /**
     * 显示状态（0显示 1隐藏）,默认为'0'
     */
    @Schema(description = "显示状态（0显示 1隐藏）,默认为'0'")
    private String visible;

    /**
     * 菜单状态('0':正常,'1':停用),默认为'0'
     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}
     */
    @Schema(description = "菜单状态('0':正常,'1':停用),默认为'0'")
    private String status;

    /**
     * 权限字符串
     */
    @Schema(description = "权限字符串")
    private String perms;

    /**
     * 菜单图标
     */
    @Schema(description = "菜单图标")
    private String icon;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

    /**
     * 菜单所属模块类型
     * {@link com.tduck.cloud.system.constant.enums.ModuleTypeEnum}
     */
    @Schema(description = "菜单所属模块类型")
    private Integer moduleType;

    /**
     * 是否首页菜单显示标记（0：不显示；1：显示 ）,默认为'1'
     */
    @Schema(description = "是否首页菜单显示标记（0：不显示；1：显示 ）,默认为'1'")
    private String isHome;

    /**
     * 系统菜单归属系统（0：执纪问责；1：智慧管理；2：通用菜单；3：不被子管理员管理的菜单）,默认为'0'
     */
    @Schema(description = "系统菜单归属系统（0：执纪问责；1：智慧管理；2：通用菜单；3：不被子管理员管理的菜单）,默认为'0'")
    private Integer systemPermission;

    /**
     * 菜单父节点名称
     */
    @Schema(description = "菜单父节点名称")
    @TableField(exist = false)
    private String parentName;

    /**
     * 子菜单列表
     */
    @Schema(description = "子菜单列表")
    @TableField(exist = false)
    private List<SysMenuEntity> children = new ArrayList<>();

    /**
     * 获取权限标识符
     *
     * @return 权限标识符
     */
    public String getPerms() {
        return ObjectUtil.isNotNull(this.perms) ? perms : StrUtil.EMPTY;
    }

}
