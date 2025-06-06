package cn.szhg.smartbrain.modeling.entity.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("control_delete_orders_clue")
public class ControlDeleteOrderEntity extends BaseEntity {

    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;


    /** 查验任务单号 */
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 申报企业代码*/
    @TableField(value = "agent_code")
    private String agentCode;


    /** 申报企业*/
    @TableField(value = "agent_name")
    private String agentName;



    /** 经营企业代码 */
    @TableField(value = "trade_co")
    private String tradeCo;

    /** 经营企业 */
    @TableField(value = "trade_name")
    private String tradeName;

    /** 解控时间*/
    @TableField(value = "release_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String releaseTime;


    /** 操作时间*/
    @TableField(value = "op_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String opTime;


    /** 操作人代码*/
    @TableField(value = "user_code")
    private String userCode;


    /** 操作人*/
    @TableField(value = "user_name")
    private String userName;

    /** 任务单创建时间*/
    @TableField(value = "cf_create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String cfCreateTime;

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

