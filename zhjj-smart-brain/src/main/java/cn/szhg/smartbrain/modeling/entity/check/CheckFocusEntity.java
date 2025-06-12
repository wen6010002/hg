package cn.szhg.smartbrain.modeling.entity.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("check_focus_clue")
public class CheckFocusEntity extends BaseEntity {

    /** 查验关区*/
    @TableField(value = "cm_check_customs_code")
    private String cmCheckCustomsCode;


    /** 派单科室 */
    @TableField(value = "assign_dept_name")
    private String assignDeptName;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 运输方式*/
    @TableField(value = "traf_mode_cn")
    private String trafModeCn;


    /** 科室查验次数 */
    @TableField(value = "rcount_check")
    private Integer rcountCheck;

    /** 科室查验次数(查验任务单去重后的车次数) */
    @TableField(value = "rcount_check_d")
    private Integer rcountCheckD;

    /** 科室查获次数 */
    @TableField(value = "rcount_catch")
    private Integer rcountCatch;

    /** 科室查获次数(查验任务单去重后的车次数) */
    @TableField(value = "rcount_catch_d")
    private Integer rcountCatchD;

    /** 个人查验次数 */
    @TableField(value = "rscount_check")
    private Integer rscountCheck;

    /** 个人查验次数(查验任务单去重后的车次数) */
    @TableField(value = "rscount_check_d")
    private Integer rscountCheckD;
    /** 个人查获次数 */

    @TableField(value = "rscount_catch")
    private Integer rscountCatch;

    /** 个人查获次数(查验任务单去重后的车次数) */
    @TableField(value = "rscount_catch_d")
    private Integer rscountCatchD;

    /** 问题主体 */
    @TableField(value = "regulatory_object")
    private String regulatoryObject;

    /** 问题主体类型 */
    @TableField(value = "regulatory_object_type")
    private String regulatoryObjectType;


    /** 监管主体*/
    @TableField(value = "supervisory_object")
    private String supervisoryObject;


    /** 监管对象主体类型 */
    @TableField(value = "supervisory_object_type")
    private String supervisoryObjectType;

    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;

    /** 问题主体中文 */
    @TableField(value = "regulatory_object_name")
    private String regulatoryObjectName;

    /** 监管主体中文 */
    @TableField(value = "supervisory_object_name")
    private String supervisoryObjectName;


    /** 集中度 */
    @TableField(value = "concentration")
    private Float concentration;

    /** 能力偏差值 */
    @TableField(value = "deviation")
    private String deviation;

    /** 风险类型*/
    @TableField(value = "risk_type")
    private String riskType;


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

