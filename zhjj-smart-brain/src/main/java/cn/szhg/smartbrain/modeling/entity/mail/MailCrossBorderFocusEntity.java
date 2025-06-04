package cn.szhg.smartbrain.modeling.entity.mail;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("mail_chk_focus_clue")
public class MailCrossBorderFocusEntity extends BaseEntity {

    /** 邮件主体*/
    @TableField(value = "mail_object")
    private String mailObject;


    /** 查验科室 */
    @TableField(value = "check_dept")
    private String checkDept;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 查验人*/
    @TableField(value = "check_man")
    private String checkMan;


    /** 总查验次数 */
    @TableField(value = "total_mail_count")
    private Integer totalMailCount;

    /** 总查获次数 */
    @TableField(value = "total_catch_count")
    private Integer totalCatchCount;

    /** 查验人员查验次数 */
    @TableField(value = "mail_count")
    private Integer mailCount;

    /** 查验人员查获次数 */
    @TableField(value = "catch_count")
    private Integer catchCount;

    /** 整体查获率 */
    @TableField(value = "whole_rate")
    private Float wholeRate;

    /** 查验人员查获率 */
    @TableField(value = "person_rate")
    private Float personRate;

    /** 集中度 */
    @TableField(value = "concentration")
    private Float concentration;


    /** 查验能力值*/
    @TableField(value = "check_score")
    private Float checkScore;


    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;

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

