package cn.szhg.smartbrain.modeling.entity.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 属地查检处置时效分析模型实体
 */
@Data
@TableName("territorial_work_clue")
public class TerritorialTimeEntity extends BaseEntity {


    /** 查验任务单号 */
    @TableField(value = "record_no")
    private String recordNo;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 派单人关号*/
    @TableField(value = "assign_person_code")
    private String assignPersonCode;


    /** 派单科室*/
    @TableField(value = "assign_dept_name")
    private String assignDeptName;



    /** 派单人 */
    @TableField(value = "assign_person_name")
    private String assignPersonName;

    /** 申报单位 */
    @TableField(value = "agent_name")
    private String agentName;

    /** 经营单位*/
    @TableField(value = "trade_name")
    private String tradeName;


    /** 派单时间*/
    @TableField(value = "assign_time")
    private LocalDateTime assignTime;


    /** 人工查验结束时间*/
    @TableField(value = "man_chk_time_end")
    private LocalDateTime manChkTimeEnd;


    /** 查验放行时间*/
    @TableField(value = "check_release_time")
    private LocalDateTime checkReleaseTime;


    /** 查验科室 */
    @TableField(value = "check_dept_name")
    private String checkDeptName;

    /** 最后检测完成时间 */
    @TableField(value = "max_complete_on")
    private LocalDateTime maxCompleteOn;

    /** 查验关区*/
    @TableField(value = "cm_check_customs")
    private String cmCheckCustoms;

    /** 查验处理时长 */
    @TableField(value = "check_process_time")
    private Integer checkProcessTime;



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


