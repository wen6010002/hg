package cn.szhg.api.admin.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色分页查询请求
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RolePageQueryRequest extends PageRequest {
    /**
     * 角色ID
     */
    private String id;
    /**
     * 角色名称
     */
    private String name;
    /**
     * 是否可用
     */
    private Integer usable;

    /**
     * 是否系统角色
     */
    private Integer isSys;
    /**
     * 角色编码
     */
    private String code;

} 