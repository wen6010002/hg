package cn.szhg.smartbrain.modeling.entity.inspect;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("disclosure_work_clue")
public class DisclosureWorkEntity extends BaseEntity {

    /** 企业名称*/
    @TableField(value = "etps_nm")
    private String etpsNm;


    /** 企业编码 */
    @TableField(value = "etps_no")
    private String etpsNo;

    /** 企业信用代码 */
    @TableField(value = "etps_sccd")
    private String etpsSccd;

    /** 处理意见*/
    @TableField(value = "dsps_opin")
    private String dspsOpin;

    /** 主动披露记录创建时间 */
    @TableField(value = "dis_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String disTime;

    /** 结束作业时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;
    /** 关区代码 */
    @TableField(value = "cust_cd")
    private String custCd;

    /** 关区名称 */
    @TableField(value = "cust_nm")
    private String custNm;

    /** 经办人关号 */
    @TableField(value = "oper_no")
    private String operNo;

    /** 经办人姓名 */
    @TableField(value = "oper_nm")
    private String operNm;

    /** 经办人科室 */
    @TableField(value = "oper_role_nm")
    private String operRoleNm;


    /** 核实情况*/
    @TableField(value = "vrfchk_situ")
    private String vrfchkSitu;


    /** 涉及问题类型 */
    @TableField(value = "cncr_prob_type")
    private String cncrProbType;

    /** 稽查作业单号  */
    @TableField(value = "jc_job_no")
    private String jcJobNo;

    /** 稽查作业创建时间*/
    @TableField(value = "job_create_time")
    private String jobCreateTime;


    /** 稽查企业 */
    @TableField(value = "enterprise_name")
    private String enterprise_Nme;

    /** 稽查开始时间 */
    @TableField(value = "begin_job_time")
    private String beginJobTime;

    /** 稽查结束时间 */
    @TableField(value = "finish_job_time")
    private String finishJobTime;

    /** 处理结果 */
    @TableField(value = "handle_result")
    private String handleResult;

    /** 稽查人路径 */
    @TableField(value = "handle_path")
    private String handlePath;

    /** 稽查科室 */
    @TableField(value = "handle_dept")
    private String handleDept;


    /** 稽查经办人关号*/
    @TableField(value = "handle_person_no")
    private String handlePersonNo;


    /** 稽查经办人 */
    @TableField(value = "handle_name")
    private String handleName;

    /** 稽查缘由  */
    @TableField(value = "inspect_reason")
    private String inspectReason;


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

