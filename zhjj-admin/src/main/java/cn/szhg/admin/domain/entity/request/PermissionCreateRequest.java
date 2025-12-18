package cn.szhg.admin.domain.entity.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 权限创建请求对象
 */
@Data
public class PermissionCreateRequest implements Serializable {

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
