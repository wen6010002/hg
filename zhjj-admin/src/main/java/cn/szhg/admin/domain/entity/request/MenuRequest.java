package cn.szhg.admin.domain.entity.request;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 菜单创建/更新请求对象
 */
@Data
public class MenuRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID（更新时必填，创建时为空）
     */
    private String id;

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

    /**
     * 菜单对应的权限标识列表
     * 例如: ["system:user:da", "system:user:oa"]
     */
    private List<String> auths;
}
