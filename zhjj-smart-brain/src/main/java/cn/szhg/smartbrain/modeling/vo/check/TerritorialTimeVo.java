package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 属地查检处置时效分析模型出参
 */
@Data
public class TerritorialTimeVo extends ModelHomeVo {

    /** 查验任务单号*/
    @TableField(value = "record_no")
    private String inspectionRecordNo;

    /** 人工查验结束时间*/
    @TableField(value = "man_chk_time_end")
    private String manChkTimeEnd;


    /** 查验科室 */
    @TableField(value = "check_dept_name")
    private String checkDeptName;

    /** 最后检测完成时间 */
    @TableField(value = "max_complete_on")
    private String maxCompleteOn;


    /** 查验处理时长 */
    @TableField(value = "check_process_time")
    private Integer checkProcessTime;



}


