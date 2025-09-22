package cn.szhg.profile.vo.personal.personal;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 教育经历记录视图对象
 * 用于封装个人教育背景和学历相关信息
 *
 * @author jinwuang
 */
@Data
public class EducationRecordVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 入学日期
     */
    private String inDate;

    /**
     * 毕业日期
     */
    private String outDate;

    /**
     * 学历
     */
    private String education;

    /**
     * 毕业院校名称
     */
    private String schoolName;

    /**
     * 所属系统（如：教育部直属等）
     */
    private String system;

    /**
     * 所学专业
     */
    private String profession;

    /**
     * 学制（如：4年）
     */
    private String eduTime;

    /**
     * 毕业状态（如：毕业、结业、肄业）
     */
    private String finishState;

    /**
     * 学位
     */
    private String degree;

    /**
     * 是否全日制（是， 否）
     */
    private String fullTime;

}