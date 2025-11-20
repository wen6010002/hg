package cn.szhg.oa.domain.vo.jdgz;

import lombok.Data;

import java.io.Serializable;

/**
 *  监督工作查询结果
 */
@Data
public class JdgzydVO implements Serializable {

    /**
     * 主表id
     */
    private String id;

    /**
     * 一级标签名称
     */
    private String firstName;

    /**
     * 一级标签描述
     */
    private String firstDescription;

    /**
     *  二级标签名称
     */
    private String secondNames;

    /**
     * 二级标签描述
     */
    private String secondDescriptions;

    /**
     * 主表状态
     */
    private String status;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 创建人id
     */
    private String createBy;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 模型类型 0为年度计划 1为监督要点 2为工作提示
     */
    private String modelType;

}
