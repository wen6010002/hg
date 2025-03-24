package cn.szhg.schedule.grantrole.domain.entity;


import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_user_dept")
public class SysUserDept {
    private String id;
    private String userId;
    private String deptId;
    private String userSort;
    private String userFlag;
    private String createBy;
    private String updateBy;
    private char delFlag;
    private String userRankName;
    private int version;

}
