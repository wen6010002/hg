package cn.szhg.api.oa.response.data;

import lombok.Data;

import java.io.Serializable;

/**
 * 信访问题信息响应对象
 * @author system
 * @since 2025-08-20
 */
@Data
public class XfProblemInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 类型（信访、线索、初核、立案）等
     */
    private String problemType;

    /**
     * 办理时间
     */
    private String handTime;

    /**
     * 问题描述
     */
    private String problemDesc;

    /**
     * 处置方式
     */
    private String handType;

    /**
     * 组织处理
     */
    private String handDetail;

    /**
     * 结论
     */
    private String result;

    /**
     * 被反映人姓名
     */
    private String personName;

    /**
     * 被反映人关号
     */
    private String customsCode;

    /**
     * 违纪行为
     */
    private String disciplinaryViolation;

    /**
     * 违法行为
     */
    private String illegalBehavior;

    /**
     * 备用字段5
     */
    private String attribute05;

    /**
     * 备用字段6
     */
    private String attribute06;

    /**
     * 备用字段7
     */
    private String attribute07;

    /**
     * 备用字段8
     */
    private String attribute08;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建人所在部门
     */
    private String createDept;

    /**
     * 创建时间
     */
    private String createDate;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    private String updateDate;

    /**
     * 备注
     */
    private String remarks;
}