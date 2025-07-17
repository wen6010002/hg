package cn.szhg.smartbrain.modeling.vo.check.overview;


import cn.szhg.smartbrain.modeling.entity.constants.FieldConstants;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * 货运查验基础信息统计
 * */
@Data
public class CheckCustomInformationVo implements Serializable {

    /** 报关单数量 */
    private Integer entryCount;

    /** 经营企业 */
    private String strTradeNames;

    /** 申报企业 */
    private String strAgentNames;

    /** 货主企业 */
    private String strOwnerNames;

    /** 商品详情 */
    private String strGoodsNames;

    /** 车牌 */
    private String strLicenseNos;

    /** 司机 */
    private String strDriverNames;

    /** 查验人 */
    private String strCheckPersons;

    /** 查验审批科长 */
    private String strChiefs;


    public CheckCustomInformationVo(Map<String, String> statisticsResult, int entryCount) {
        this.entryCount = entryCount;
        this.strDriverNames = statisticsResult.get(FieldConstants.DRIVER_NAME);
        this.strLicenseNos = statisticsResult.get(FieldConstants.VE_LICENSE);
        this.strTradeNames = statisticsResult.get(FieldConstants.TRADE_NAME);
        this.strAgentNames = statisticsResult.get(FieldConstants.AGENT_NAME);
        this.strOwnerNames = statisticsResult.get(FieldConstants.OWNER_NAME);
        this.strGoodsNames = statisticsResult.get(FieldConstants.GOODS_NAMES);
    }
    public CheckCustomInformationVo() {}

}

