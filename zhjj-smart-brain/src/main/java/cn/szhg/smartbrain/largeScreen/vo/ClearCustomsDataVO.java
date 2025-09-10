package cn.szhg.smartbrain.largeScreen.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 大屏通关基础数据
 */
@Data
public class ClearCustomsDataVO implements Serializable {

    /** 报关单数 */
    private Integer entryNumber;

    /** 舱单数 */
    private Integer manifestNumber;

    /** 查验任务单数 */
    private Integer recordNumber;

    /** 物品种类 */
    private Integer goodsNumber;

    /** 进关车次 */
    private Integer entryTrainNumber;

    /** 出关车次 */
    private Integer exitTrainNumber;

    /** 车辆数 */
    private Integer carNumber;

    /** 水客数 */
    private Integer smugglerNumber;

    /** 通关人次 */
    private Integer personNumber;

    /** 官员数 */
    private Integer officialNumber;

    /** 团伙数 */
    private Integer gangNumber;

    /** 团伙数 */
    private Integer allDataNumber;

    /** 系统数 */
    private Integer systemNumber;

    /** 主题数 */
    private Integer themeNumber;

}
