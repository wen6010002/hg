package cn.szhg.smartbrain.largeScreen.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 大屏线索基础数据
 */
@Data
public class CluesDataVO implements Serializable {

    /**
     * 模型总数
     */
    private Integer modelNumber;

    /**
     * 线索总数
     */
    private Integer allCluesNumber;

    /**
     * 关区线索数据
     */
    private List<CustomsCluesVO> details;

}
