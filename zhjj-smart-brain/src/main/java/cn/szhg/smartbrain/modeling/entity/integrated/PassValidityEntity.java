package cn.szhg.smartbrain.modeling.entity.integrated;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 通关时效模型实体
 */
@Data
@TableName("time_efficiency_clue")
public class PassValidityEntity extends BaseEntity {

    /** 口岸类型 */
    @TableField(value = "customs_type")
    private String customsType;

    /** 时效描述 */
    @TableField(value = "efficiency_type")
    private String efficiencyType;

    /** 问题时间段 */
    @TableField(value = "period")
    private String period;


    /** 开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 结束时间 */
    @TableField(value = "end_time")
    private String endTime;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

