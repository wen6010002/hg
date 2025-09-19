package cn.szhg.smartbrain.performance.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 模型线索情况
 */
@Data
public class ModelCluesVO implements Serializable {

    /**
     * 模型名称
     */
    private String modelCode;

    /**
     * 模型线索总数
     */
    private Long cluesCount;

    /**
     * 模型未处理数
     */
    private Long unprocessedCount;


    /**
     * 模型暂存数
     */
    private Long temporaryCount;

    /**
     * 模型重点关注数
     */
    private Long focusCount;

    /**
     * 模型转核实数
     */
    private Long transferCount;


    /**
     * 模型已处理数
     */
    private Long processedCount;



}
