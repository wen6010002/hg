package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 权限信息
 *
 * @author 30597
 * @since 2025-04-18 11:43
 */
@Data
public class PermissionInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    
    /**
     * 权限ID
     */
    private String permissionId;

    /**
     * 权限名称
     */
    private String name;

    /**
     * 权限标识
     */
    private String permit;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
} 