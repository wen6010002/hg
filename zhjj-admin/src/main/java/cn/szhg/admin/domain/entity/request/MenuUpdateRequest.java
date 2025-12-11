package cn.szhg.admin.domain.entity.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 菜单更新请求对象
 */
@Data
public class MenuUpdateRequest implements Serializable {

    /**
     * 菜单ID（必填）
     */
    private String id;

    /**
     * 菜单类型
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
     * 父级菜单ID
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
