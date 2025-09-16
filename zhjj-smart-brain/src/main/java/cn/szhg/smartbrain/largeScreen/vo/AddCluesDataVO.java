package cn.szhg.smartbrain.largeScreen.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 新增线索曲线图数据
 */
@Data
public class AddCluesDataVO implements Serializable {

    /**
     * 线索总数量
     */
    private Integer cluesNumber;

    /**
     * 未处理线索数量
     */
    private Integer unprocessedNumber;

    /**
     * 所属月份
     */
    private String months;

}
