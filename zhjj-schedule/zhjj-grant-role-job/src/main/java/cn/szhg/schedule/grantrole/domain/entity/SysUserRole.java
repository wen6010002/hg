package cn.szhg.schedule.grantrole.domain.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_user_role")
public class SysUserRole {

    private String id;

    private String userId;

    private String roleId;






}
