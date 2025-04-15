package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 用户-部门表
 * @TableName sys_user_dept
 */
@TableName(value ="sys_user_dept")
@Data
public class SysUserDept extends BaseEntity implements Serializable {
    /**
     * 用户主键
     */
    @TableField(value = "user_id")
    private String userId;

    /**
     * 部门主键
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 用户在三统一的id
     */
    @TableField(value = "user_santongyi_id")
    private String userSantongyiId;

    /**
     * 部门在三统一的id
     */
    @TableField(value = "dept_santongyi_id")
    private String deptSantongyiId;

    /**
     * 用户在部门对应的排序值
     */
    @TableField(value = "user_sort")
    private Integer userSort;

    /**
     * 0: 该用户属于隶属关   1： 该用户属于职能单位
     */
    @TableField(value = "user_flag")
    private String userFlag;

    /**
     * 用户的职级
     */
    @TableField(value = "user_rank_name")
    private String userRankName;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}