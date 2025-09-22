package cn.szhg.profile.domain.dto.executiveTrace;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 行权痕迹职业生涯DTO
 * 用于封装个人在不同时期的职业发展情况
 *
 * @author jinwuang
 */
@Data
public class CareerDTO {

    @TableField(value = "MONTH")
    private String month;

    @TableField(value = "ROLE")
    private String role;


    @TableField(value = "RESULT")
    private String result;

    @TableField(value = "CAREER_NUM", exist = false)
    private Integer careerNum;
}
