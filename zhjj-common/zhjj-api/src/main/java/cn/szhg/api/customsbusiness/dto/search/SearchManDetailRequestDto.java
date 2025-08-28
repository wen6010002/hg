package cn.szhg.api.customsbusiness.dto.search;


import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 人工查验入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchManDetailRequestDto extends PageRequest implements Serializable {

    /**商品编码*/
    private String codeTs;

    /**商品名称*/
    private String goodsName;

    /**查验开始时间*/
    private String startTime;

    /**查验结束时间*/
    private String endTime;

    /**申报口岸*/
    private String port;

    /**进出境关区*/
    private String iEport;

    /**进出境标志*/
    private String flag;

    /**司机姓名*/
    private String driverName;

    /**报关单号*/
    private String entryId;

    /** 舱单号 */
    private String manifestId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /** 车牌 */
    private String veLicense;

    /** 经营单位 */
    private String tradeName;
}
