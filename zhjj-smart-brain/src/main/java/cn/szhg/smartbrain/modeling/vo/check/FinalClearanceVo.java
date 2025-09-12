package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 报告未出结关放行模型出参
 */
@Data
public class FinalClearanceVo extends ModelHomeVo {
    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;

    /** 查验任务单号*/
    @TableField(value = "record_no")
    private String inspectionRecordNo;


    /** 派单科室*/
    @TableField(value = "assign_dept_name")
    private String assignDeptName;


    /** 派单人 */
    @TableField(value = "assign_person")
    private String assignPerson;

    /** 送检样品 */
    @TableField(value = "genral_name")
    private String genralName;


    /** 结关放行时间*/
    @TableField(value = "release_time")
    private String releaseTime;


    /** 最后出具报告时间*/
    @TableField(value = "complete_on")
    private String completeOn;


    /** 时间差*/
    @TableField(value = "time_diff")
    private Integer timeDiff;

}

