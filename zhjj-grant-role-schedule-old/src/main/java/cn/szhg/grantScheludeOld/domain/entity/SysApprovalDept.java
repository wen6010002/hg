package cn.szhg.grantScheludeOld.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 
 * @TableName sys_approval_dept
 */
@TableName(value ="sys_approval_dept")
@Data
public class SysApprovalDept implements Serializable {
    /**
     * 
     */
    @TableField(value = "id")
    private String id;

    /**
     * 
     */
    @TableField(value = "type_id")
    private String typeId;

    /**
     * 
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 
     */
    @TableField(value = "type_all_path")
    private String typeAllPath;

    /**
     * 
     */
    @TableField(value = "type_name")
    private String typeName;

    /**
     * 
     */
    @TableField(value = "user_customs_number")
    private String userCustomsNumber;

    /**
     * 
     */
    @TableField(value = "user_id")
    private String userId;

    /**
     * 
     */
    @TableField(value = "user_all_path")
    private String userAllPath;

    /**
     * 
     */
    @TableField(value = "user_rank_name")
    private String userRankName;

    /**
     * 
     */
    @TableField(value = "user_inner_sort")
    private String userInnerSort;

    /**
     * 
     */
    @TableField(value = "group_name")
    private String groupName;

    /**
     * 
     */
    @TableField(value = "approval_name")
    private String approvalName;

    /**
     * 
     */
    @TableField(value = "group_id")
    private String groupId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}