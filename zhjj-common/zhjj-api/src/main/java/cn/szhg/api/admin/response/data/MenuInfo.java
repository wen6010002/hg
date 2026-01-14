package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 菜单信息
 *
 * @author 30597
 * @since 2025-04-18 11:43
 */
@Data
public class MenuInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单id
     */
    private String id;

    /**
     * 菜单类型
     * @see cn.szhg.api.admin.constant.MenuTypeEnum
     */
    private String type;

  /**
   * 菜单图标
   */
  private String menuIcon;

  /**
     * 菜单名称
     */
    private String name;

    /**
     * 请求地址
     */
    private String url;

    /**
     * 父id
     */
    private String parentId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否显示
     */
    private Integer isShow;

    /**
     * 路由
     */
    private String component;

    private String infoId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    private Meta meta;


    /**
     * 子菜单
     */
    private List<MenuInfo> childMenu;
}
