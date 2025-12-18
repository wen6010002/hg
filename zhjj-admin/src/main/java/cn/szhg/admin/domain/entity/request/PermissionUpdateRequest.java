package cn.szhg.admin.domain.entity.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 权限更新请求对象
 */
@Data
public class PermissionUpdateRequest implements Serializable {

    /**
     * 权限ID（必填）
     */
    private String id;

    /**
     * 权限名称
     */
    private String name;

    /**
     * 权限标识
     */
    private String permit;

    /**
     * 权限类型
     */
    private String type;

    /**
     * 备注
     */
    private String remark;
}
