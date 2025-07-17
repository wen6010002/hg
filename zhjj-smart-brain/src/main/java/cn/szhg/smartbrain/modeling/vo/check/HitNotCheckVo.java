package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;

import lombok.Data;

/**
 * 中控未查验模型出参
 */
@Data
public class HitNotCheckVo extends ModelHomeVo {


    /** 查验任务单号 */
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;


    /** 派单时间*/
    @TableField(value = "assign_time")
    private String assignTime;

    /** 查验任务单创建时间*/
    @TableField(value = "cf_create_time")
    private String cfCreateTime;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

}

