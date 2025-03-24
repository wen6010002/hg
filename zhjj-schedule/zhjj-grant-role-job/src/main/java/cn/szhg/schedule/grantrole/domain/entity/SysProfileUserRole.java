package cn.szhg.schedule.grantrole.domain.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("zhjj_profile.sys_user_role")
public class SysProfileUserRole {

    private String id;

    private String userId;

    private String roleId;






}
