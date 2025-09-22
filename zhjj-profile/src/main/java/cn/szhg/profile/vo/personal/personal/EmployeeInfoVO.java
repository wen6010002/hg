package cn.szhg.profile.vo.personal.personal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 员工信息视图对象
 * 用于封装员工的详细个人信息和教育背景
 *
 * @author jinwuang
 */
@Data
@TableName("employee_info")
public class EmployeeInfoVO implements Serializable {

    @Serial
    private final static long serialVersionUID = 1L;

    /**
     * 身份证号码
     */
    @TableField("id_card_no")
    private String idCardNo;

    /**
     * 出生年月
     */
    @TableField("birth")
    private String birth;

    /**
     * 行政职务
     */
    @TableField("post")
    private String post;

    /**
     * 职级起算日期
     */
    @TableField("server_date")
    private String serverDate;

    /**
     * 全日制教育学历
     */
    @TableField("full_education")
    private String fullEducation;

    /**
     * 全日制教育毕业院校
     */
    @TableField("full_graduation")
    private String fullGraduation;

    /**
     * 全日制教育所学专业
     */
    @TableField("full_profession")
    private String fullProfession;

    /**
     * 全日制教育学位
     */
    @TableField("full_degree")
    private String fullDegree;

    /**
     * 在职教育学历
     */
    @TableField("work_education")
    private String workEducation;

    /**
     * 在职教育学位
     */
    @TableField("work_degree")
    private String workDegree;

    /**
     * 在职教育所学专业
     */
    @TableField("work_profession")
    private String workProfession;

    /**
     * 在职教育毕业院校
     */
    @TableField("work_graduation")
    private String workGraduation;

    /**
     * 籍贯
     */
    @TableField("hometown")
    private String hometown;

    /**
     * 出生地
     */
    @TableField("birthplace")
    private String birthplace;

    /**
     * 政治面貌
     */
    @TableField("political")
    private String political;


    /**
     * 婚姻状况
     */
    @TableField("marriage")
    private String marriage;

    /**
     * 家庭住址
     */
    private String homeAddress;

    /**
     * 移动电话
     */
    private String mobilePhone;
}