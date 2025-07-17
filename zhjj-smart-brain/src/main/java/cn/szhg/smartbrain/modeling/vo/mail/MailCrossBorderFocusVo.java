package cn.szhg.smartbrain.modeling.vo.mail;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 邮件查验集中度模型出参
 */
@Data
public class MailCrossBorderFocusVo extends ModelHomeVo {

    /** 邮件主体*/
    @TableField(value = "mail_object")
    private String mailObject;


    /** 查验科室 */
    @TableField(value = "check_dept")
    private String checkDept;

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

    /** 集中度 */
    @TableField(value = "concentration")
    private Float concentration;


    /** 查验能力值*/
    @TableField(value = "check_score")
    private Float checkScore;


    /** 问题时间 */
    @TableField(value = "problem_time")
    private String problemTime;


    /** 风险类型*/
    @TableField(value = "risk_type")
    private String riskType;

}

