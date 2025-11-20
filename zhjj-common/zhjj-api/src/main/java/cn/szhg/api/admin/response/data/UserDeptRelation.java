package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户部门关系
 *
 * @author jin
 */
@Data
public class UserDeptRelation implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 用户id
     */
    private String userId;

    /**
     * 部门id
     */
    private String deptId;
}