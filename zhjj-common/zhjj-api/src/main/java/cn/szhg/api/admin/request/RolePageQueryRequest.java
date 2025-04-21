package cn.szhg.api.admin.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色分页查询请求
 *
 * @author 30597
 * @since 2025-04-17 14:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RolePageQueryRequest extends PageRequest {
    private String roleId;
    
    /**
     * 角色名称
     */
    private String name;

    /**
     * 角色编码
     */
    private String code;

    /**
     * 是否系统角色
     */
    private Integer isSys;

    /**
     * 是否可用
     */
    private Integer usable;

    /**
     * 备注
     */
    private String remarks;
} 