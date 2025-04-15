package cn.szhg.api.admin.response.data;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户-部门信息
 */
@Data
public class UserDeptInfo implements Serializable{
    @Serial
    private static final long serialVersionUID = 1L;

    private String id;

    private String userId;

    private String deptId;

    private String userSantongyiId;

    private String deptSantongyiId;

    private Integer userSort;

    private String userFlag;

    private String userRankName;

}