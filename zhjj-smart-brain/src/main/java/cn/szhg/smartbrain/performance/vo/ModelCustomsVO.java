package cn.szhg.smartbrain.performance.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 模型线索涉及关区情况
 */
@Data
public class ModelCustomsVO implements Serializable {

    /**
     * 关区名称
     */
    private String customsCode;

    /**
     * 关区线索数量
     */
    private Integer cluesNumber;

    /**
     * 完全未处理数
     */
    private Integer unprocessedCount;


}
