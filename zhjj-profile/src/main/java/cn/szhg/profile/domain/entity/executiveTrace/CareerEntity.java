package cn.szhg.profile.domain.entity.executiveTrace;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 行权痕迹职业生涯DTO
 * 用于封装个人在不同时期的职业发展情况
 *
 * @author jinwuang
 */
@Data
public class CareerEntity {

    /**
     * 月份信息
     * 记录职业经历发生的月份
     */
    @TableField(value = "MONTH")
    private String month;

    /**
     * 角色信息
     * 记录在该时期担任的角色或职务
     */
    @TableField(value = "ROLE")
    private String role;

    /**
     * 结果信息
     * 记录该职业经历的结果或评价
     */
    @TableField(value = "RESULT")
    private String result;

    /**
     * 职业生涯数量
     * 非数据库字段，用于统计职业经历数量
     */
    @TableField(value = "CAREER_NUM", exist = false)
    private Integer careerNum;

}
