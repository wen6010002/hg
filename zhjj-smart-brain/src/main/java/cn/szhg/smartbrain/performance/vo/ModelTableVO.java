package cn.szhg.smartbrain.performance.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 模型代码对应表名称
 */
@Data
public class ModelTableVO implements Serializable {

    /**
     * 模型名称
     */
    private String modelCode;

    /**
     * 模型表
     */
    private String modelTableName;


}
