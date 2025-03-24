package cn.szhg.schedule.grantrole.domain.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("zhjj_analysis.sys_user_role")
public class SysAnalysisUserRole {

    private String id;

    private String userId;

    private String roleId;






}
