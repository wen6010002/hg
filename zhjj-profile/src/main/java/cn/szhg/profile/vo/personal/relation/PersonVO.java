package cn.szhg.profile.vo.personal.relation;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 人员信息视图对象
 * 用于封装人员的基本信息和关系数据
 *
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
public class PersonVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 姓名
     */
    private String name;

    /**
     * 关号
     */
    private String code;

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
    private String avatar;

    /**
     * 学历
     */
    private String profession;

    /**
     * 科室
     */
    private String dept;

    /**
     * 职务
     */
    private String post;

    /**
     * 关系名称
     */
    private String relationName;

    /**
     * 单位id
     */
    private String unitId;
}
