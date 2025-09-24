package cn.szhg.smartbrain.performance.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 模型线索请求参数
 */
@Data
public class ModelCluesDto implements Serializable {

    /**
     * 模型名称
     */
    private String modelCode;

    /** 开始时间 */
    private String startTime;

    /** 结束时间  */
    private String endTime;


    /**
     * 异常数据标识
     */
    private Integer mask;


}
