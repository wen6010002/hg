package cn.szhg.smartbrain.largeScreen.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 大屏通关基础数据
 */
@Data
public class ClearCustomsDataVO implements Serializable {

    /** 报关单数 */
    private String entryNumber;

    /** 舱单数 */
    private String manifestNumber;

    /** 查验任务单数 */
    private String recordNumber;

    /** 物品种类 */
    private String goodsNumber;

    /** 进关车次 */
    private String entryTrainNumber;

    /** 出关车次 */
    private String exitTrainNumber;

    /** 车辆数 */
    private String carNumber;

    /** 水客数 */
    private String smugglerNumber;

    /** 通关人次 */
    private String personNumber;

    /** 官员数 */
    private String officialNumber;

    /** 团伙数 */
    private String gangNumber;

    /** 团伙数 */
    private String allDataNumber;

    /** 系统数 */
    private String systemNumber;

    /** 主题数 */
    private String themeNumber;


    /** 国家数 */
    private String countryNumber;

    /** 公司数 */
    private String enterpriseNumber;

    /** 科室数 */
    private String deptNumber;

    /** 查验人员数 */
    private String checkPersonNumber;

}
