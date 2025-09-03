package cn.szhg.profile.personal.vo.personal;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 官员基本信息VO
 * 行政画像 + 入关时间
 *
 * @author jinwuang
 */
@Data
public class PersonBasicInfoVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 年龄
     */
    private String age;

    /**
     * 头像
     */
    private String avater;

    /**
     * 学历
     */
    private String fullAcademic;

    /**
     * 科室
     */
    private String dept;

    /**
     * 职务
     */
    private String post;

    /**
     * 职级
     */
    private String level;

    /**
     * 入关时间
     */
    private String joinWorkTime;

}
