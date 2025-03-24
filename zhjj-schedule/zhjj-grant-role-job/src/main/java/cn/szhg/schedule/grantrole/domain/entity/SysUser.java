package cn.szhg.schedule.grantrole.domain.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_user")
public class SysUser {
    private String id;
    private String userName;
    private String realName;
}
