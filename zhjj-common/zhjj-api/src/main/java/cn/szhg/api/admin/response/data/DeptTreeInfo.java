package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 构建部门树基础数据
 *
 * @author jinwuang
 */
@Data
public class DeptTreeInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 部门ID
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 父级部门ID
     */
    private String parentId;

    /**
     * 部门人数
     */
    private String deptCnt;
}
