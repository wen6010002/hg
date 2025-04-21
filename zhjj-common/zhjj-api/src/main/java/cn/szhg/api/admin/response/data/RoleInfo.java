package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 角色信息
 *
 * @author 30597
 * @since 2025-04-17 11:43
 */
@Data
public class RoleInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 角色ID
     */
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

    /**
     * 角色的创建时间
     */
    private LocalDateTime createTime;
} 