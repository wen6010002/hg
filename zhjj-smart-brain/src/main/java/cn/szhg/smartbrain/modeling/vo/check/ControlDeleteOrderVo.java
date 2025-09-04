package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;


/**
 * 解控前删单模型回参
 */
@Data
public class ControlDeleteOrderVo extends ModelHomeVo {
    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;

    /** 查验任务单号*/
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;


    /** 申报企业*/
    @TableField(value = "agent_name")
    private String agentName;

    /** 经营企业 */
    @TableField(value = "trade_name")
    private String tradeName;

    /** 解控时间*/
    @TableField(value = "release_time")
    private String releaseTime;

    /** 操作时间*/
    @TableField(value = "op_time")
    private String opTime;

    /** 操作人*/
    private String handelUserName;

    /** 任务单创建时间*/
    @TableField(value = "cf_create_time")
    private String cfCreateTime;

}

