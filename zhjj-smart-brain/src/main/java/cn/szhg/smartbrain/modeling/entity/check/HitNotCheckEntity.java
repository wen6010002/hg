package cn.szhg.smartbrain.modeling.entity.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("hit_not_check_clue")
public class HitNotCheckEntity extends BaseEntity {

    /** 查验关区*/
    @TableField(value = "cf_check_customs_code")
    private String cfCheckCustomsCode;


    /** 查验任务单号 */
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 查验任务单创建时间*/
    @TableField(value = "cf_create_time")
    private String cfCreateTime;


    /** 派单时间*/
    @TableField(value = "assign_time")
    private String assignTime;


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

