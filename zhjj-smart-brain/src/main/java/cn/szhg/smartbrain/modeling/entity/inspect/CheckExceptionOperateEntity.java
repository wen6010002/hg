package cn.szhg.smartbrain.modeling.entity.inspect;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 稽查异常操作模型实体
 */
@Data
@TableName("jc_job_clue")
public class CheckExceptionOperateEntity extends BaseEntity {

    /** 稽查作业创建时间*/
    @TableField(value = "job_create_time")
    private String jobCreateTime;


    /** 稽查企业名称 */
    @TableField(value = "enterprise_name")
    private String enterpriseName;

    /** 稽查企业编号 */
    @TableField(value = "etps_no")
    private String etpsNo;

    /** 稽查企业信用代码*/
    @TableField(value = "etps_sccd")
    private String etpsSccd;


    /** 稽查开始日期 */
    @TableField(value = "begin_job_time")
    private LocalDateTime beginJobTime;

    /** 稽查作业完成时间 */
    @TableField(value = "finish_job_time")
    private LocalDateTime finishJobTime;

    /** 稽查结果 */
    @TableField(value = "handle_result")
    private String handleResult;

    /** 稽查人员完整路径 */
    @TableField(value = "handle_path")
    private String handlePath;

    /** 稽查科室 */
    @TableField(value = "handle_dept")
    private String handleDept;

    /** 稽查人员关号 */
    @TableField(value = "handle_person_no")
    private String handlePersonNo;

    /** 稽查人员 */
    @TableField(value = "handle_name")
    private String handleName;


    /** 风险类型*/
    @TableField(value = "risk_type")
    private String riskType;


    /** 风险描述 */
    @TableField(value = "risk_detail")
    private String riskDetail;

    /** 间隔天数  */
    @TableField(value = "interval_days")
    private String intervalDays;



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

