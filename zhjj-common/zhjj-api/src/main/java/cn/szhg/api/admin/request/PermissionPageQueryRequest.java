package cn.szhg.api.admin.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 权限分页查询请求
 *
 * @author 30597
 * @since 2025-04-18 14:25
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PermissionPageQueryRequest extends PageRequest {
    private String id;
    /**
     * 权限名称
     */
    private String name;

    /**
     * 权限编码
     */
    private String permit;

    /**
     * 权限类型
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
