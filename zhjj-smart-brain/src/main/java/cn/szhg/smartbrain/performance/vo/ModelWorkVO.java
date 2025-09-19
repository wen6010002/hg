package cn.szhg.smartbrain.performance.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 模型运行情况
 */
@Data
public class ModelWorkVO implements Serializable {

    /**
     * 模型名称
     */
    private String modelCode;

    /**
     * 模型运行开始时间
     */
    private String runStartTime;

    /**
     * 模型运行结束时间
     */
    private String runEndTime;


    /**
     * 模型运行时长
     */
    private String runDuration;

    /**
     * 模型新增线索条数
     */
    private Integer addCount;

    /**
     * 模型撤回线索条数
     */
    private Integer revokeCount;



}
