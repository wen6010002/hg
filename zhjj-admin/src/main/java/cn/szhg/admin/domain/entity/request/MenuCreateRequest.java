package cn.szhg.admin.domain.entity.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 菜单创建请求对象
 */
@Data
public class MenuCreateRequest implements Serializable {

    /**
     * 菜单类型
     * @see cn.szhg.api.admin.constant.MenuTypeEnum
     */
    private String type;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 请求地址
     */
    private String url;

    /**
     * 父级菜单ID（新增子菜单时必填，新增顶级菜单时为空）
     */
    private String parentId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否显示（0-否，1-是）
     */
    private Integer isShow;

    /**
     * 信息ID
     */
    private String infoId;

    /**
     * 路由组件
     */
    private String component;
}
