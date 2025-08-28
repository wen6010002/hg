package cn.szhg.smartbrain.modeling.vo.travel;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 旅检大厅模型出参
 */
@Data
public class TravelHallVo extends ModelHomeVo {

    /** 问题时间 */
    @TableField(value = "problem_time")
    private String problemTime;


    /** 团伙规模 */
    @TableField(value = "team_size")
    private Integer teamSize;


    /** 科室 */
    @TableField(value = "duty_dept")
    private String dutyDept;

    /** 团伙通关次数 */
    @TableField(value = "total_count")
    private Integer totalCount;

    /** 科室当班次数 */
    @TableField(value = "count")
    private Integer count;

    /** 集中度 */
    @TableField(value = "concentration")
    private String concentration;

    /** 团伙 */
    @TableField(value = "members")
    private String members;

}

