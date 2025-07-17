package cn.szhg.smartbrain.modeling.entity.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 报告未出结关放行模型实体
 */
@Data
@TableName("laboratory_report_advance_release_clue")
public class FinalClearanceEntity extends BaseEntity {

    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;


    /** 查验任务单号 */
    @TableField(value = "record_no")
    private String record_no;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 流程状态*/
    @TableField(value = "step_name")
    private String stepName;


    /** 派单科室*/
    @TableField(value = "assign_dept_name")
    private String assignDeptName;



    /** 派单人 */
    @TableField(value = "assign_person")
    private String assignPerson;

    /** 送检样品 */
    @TableField(value = "genral_name")
    private String genralName;

    /** 取样送检时间*/
    @TableField(value = "create_on")
    private LocalDateTime createOn;


    /** 结关放行时间*/
    @TableField(value = "release_time")
    private LocalDateTime releaseTime;


    /** 最后出具报告时间*/
    @TableField(value = "complete_on")
    private LocalDateTime completeOn;


    /** 时间差*/
    @TableField(value = "time_diff")
    private Integer time_diff;

    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 所属关区中文 */
    @TableField(value = "customs_name")
    private String customsName;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

