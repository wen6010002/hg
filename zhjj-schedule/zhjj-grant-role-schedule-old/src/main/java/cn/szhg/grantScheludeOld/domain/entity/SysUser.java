package cn.szhg.grantScheludeOld.domain.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sys_user
 */
@TableName(value ="sys_user")
@Data
public class SysUser implements Serializable {
    /**
     * 
     */
    @TableField(value = "id")
    private String id;

    /**
     * 
     */
    @TableField(value = "realname")
    private String realname;

    /**
     * 
     */
    @TableField(value = "username")
    private String username;

    /**
     * 
     */
    @TableField(value = "portrait")
    private String portrait;

    /**
     * 
     */
    @TableField(value = "password")
    private String password;

    /**
     * 
     */
    @TableField(value = "salt")
    private String salt;

    /**
     * 
     */
    @TableField(value = "email")
    private String email;

    /**
     * 
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 
     */
    @TableField(value = "status")
    private String status;

    /**
     * 
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 
     */
    @TableField(value = "org_id")
    private String orgId;

    /**
     * 
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /**
     * 
     */
    @TableLogic(value = "0", delval = "1")
    @TableField(value = "del_flag")
    private String delFlag;

    /**
     * 
     */
    @TableField(value = "remarks")
    private String remarks;

    /**
     * 
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 
     */
    @TableField(value = "lead_phone")
    private String leadPhone;

    /**
     * 
     */
    @TableField(value = "legal_phone")
    private String legalPhone;

    /**
     * 
     */
    @TableField(value = "permissions")
    private String permissions;

    /**
     * 
     */
    @TableField(value = "isbig")
    private String isbig;

    /**
     * 
     */
    @TableField(value = "indextype")
    private String indextype;

    /**
     * 
     */
    @TableField(value = "duty")
    private String duty;

    /**
     * 
     */
    @TableField(value = "idcard")
    private String idcard;

    /**
     * 
     */
    @TableField(value = "customs_number")
    private String customsNumber;

    /**
     * 
     */
    @TableField(value = "user_flag")
    private String userFlag;

    /**
     * 
     */
    @TableField(value = "sort")
    private String sort;

    /**
     * 
     */
    @TableField(value = "rank_name")
    private String rankName;

    /**
     * 
     */
    @TableField(value = "user_all_path")
    private String userAllPath;

    /**
     * 
     */
    @TableField(value = "user_santongyi_id")
    private String userSantongyiId;

    /**
     * 
     */
    @TableField(value = "pingyin_name")
    private String pingyinName;

    /**
     * 版本号
     */
    @TableField(value = "version")
    private Integer version;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}