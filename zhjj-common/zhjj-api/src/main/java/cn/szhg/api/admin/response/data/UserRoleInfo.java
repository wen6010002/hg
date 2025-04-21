package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户角色关联信息
 *
 * @author 30597
 * @since 2025-04-18 11:43
 */
@Data
public class UserRoleInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    
    /**
     * 关联ID
     */
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
} 