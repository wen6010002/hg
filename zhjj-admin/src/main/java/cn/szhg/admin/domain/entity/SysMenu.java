package cn.szhg.admin.domain.entity;

import cn.szhg.api.admin.response.data.Meta;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @TableName sys_menu
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value ="sys_menu")
public class SysMenu extends BaseEntity implements Serializable {
    /**
     * 菜单类型
     * @see cn.szhg.api.admin.constant.MenuTypeEnum
     */
    @TableField(value = "type")
    private String type;

    /**
     * 菜单名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 请求地址
     */
    @TableField(value = "url")
    private String url;


    /**
     * 父id
     */
    @TableField(value = "parent_id")
    private String parentId;

  /**
   * 菜单图标
   */
    @TableField(value = "menu_icon")
    private String menuIcon;

  /**
     * 排序
     */
    @TableField(value = "sort")
    private Integer sort;

    /**
     * 是否显示
     */
    @TableField(value = "is_show")
    private Integer isShow;


    @TableField(value = "info_id")
    private String infoId;

    /**
     * 路由
     */
    @TableField(value = "component")
    private String component;


    @TableField(exist = false)
    private List<SysMenu> children;

    @TableField(exist = false)
    private Meta meta;

}
