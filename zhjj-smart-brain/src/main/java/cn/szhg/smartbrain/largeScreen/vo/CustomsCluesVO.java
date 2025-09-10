package cn.szhg.smartbrain.largeScreen.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 大屏线索基础数据
 */
@Data
public class CustomsCluesVO implements Serializable {

    /**
     * 关区代码
     */
    private String customsCode;

    /**
     * 关区线索总数
     */
    private Integer cluesNumber;



}
