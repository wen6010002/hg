package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 部门信息
 *
 * @author 30597
 * @since 2025-04-14 14:39
 */
@Data
public class DeptInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 部门id
     */
    private String id;

    /**
     * 部门三统一id
     */
    private String deptSantongyiId;

    /**
     *
     */
    private String name;

    /**
     *
     */
    private String parentSantongyiId;

    /**
     *
     */
    private String parentId;

    /**
     *
     */
    private Integer sort;

    /**
     * 部门类别, 0 隶属关   1职能部门
     */
    private String deptType;

    /**
     *
     */
    private String deptAllPath;
}
