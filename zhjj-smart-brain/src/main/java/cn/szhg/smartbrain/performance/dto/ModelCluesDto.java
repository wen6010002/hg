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


}
