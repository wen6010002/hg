package cn.szhg.smartbrain.home.entity;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;



@Data
@TableName("sys_user")
public class UserEntity extends BaseEntity {


    /** 关员姓名*/
    @TableField(value = "real_name")
    private String realName;

    /** 关员关号 */
    @TableField(value = "user_name")
    private String userName;

    /** 部门id */
    @TableField(value = "dept_id")
    private String deptId;


}