package cn.szhg.profile.executiveAnalysis.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class Career {

    @TableField(value = "MONTH")
    private String month;

    @TableField(value = "ROLE")
    private String role;


    @TableField(value = "RESULT")
    private String result;

    @TableField(value = "CAREER_NUM", exist = false)
    private Integer careerNum;
}
