package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 
 * @TableName sys_user
 */
@TableName(value ="sys_user")
@Data
public class SysUser extends BaseEntity implements Serializable {
    /**
     * 真实名称
     */
    @TableField(value = "realname")
    private String realname;

    /**
     * 用户名I(关号)
     */
    @TableField(value = "username")
    private String username;

    /**
     * 密码
     */
    @TableField(value = "password")
    private String password;

    /**
     * 邮件
     */
    @TableField(value = "email")
    private String email;

    /**
     * 联系电话
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 用户的顺序值
     */
    @TableField(value = "sort")
    private Integer sort;

    /**
     * 用户的行政级别
     */
    @TableField(value = "rank_name")
    private String rankName;

    /**
     * 职务（领导）
     */
    @TableField(value = "position_name")
    private String positionName;

    /**
     * 用户的全路径
     */
    @TableField(value = "user_all_path")
    private String userAllPath;

    /**
     * 用户在三统一的id
     */
    @TableField(value = "user_santongyi_id")
    private String userSantongyiId;

    /**
     * 用户姓名的拼音
     */
    @TableField(value = "pingyin_name")
    private String pingyinName;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 单位
     */
    @TableField(exist = false)
    private String unit;

    /**
     * 科室
     */
    @TableField(exist = false)
    private String dept;
}