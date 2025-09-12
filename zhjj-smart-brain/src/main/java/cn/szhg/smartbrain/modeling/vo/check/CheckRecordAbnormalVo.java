package cn.szhg.smartbrain.modeling.vo.check;

import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 查验记录异常模型回参
 */
@Data
public class CheckRecordAbnormalVo extends ModelHomeVo {

    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;

    /** 查验任务单号*/
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;

    /** 查验科室*/
    @TableField(value = "man_chk_dept_name")
    private String manChkDeptName;


    /** 查验人员1 */
    @TableField(value = "man_chk_person1")
    private String manChkPerson1;

    /** 查验人员2 */
    @TableField(value = "man_chk_person2")
    private String manChkPerson2;

    /** 审批科长*/
    @TableField(value = "chief")
    private String chief;


    /** 查验开始时间 */
    @TableField(value = "man_chk_time_start")
    private String manChkTimeStart;

}
