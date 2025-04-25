package cn.szhg.api.admin.request;

import cn.szhg.base.request.PageRequest;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:25
 */
public class DeptPageQueryRequest extends PageRequest {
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
