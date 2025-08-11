package cn.szhg.api.customsbusiness.vo.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 人工查验回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchManDetailVo implements Serializable {

    /** 报关单号 */
    private String entryId;

    /** 舱单号 */
    private String manifestId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /** 商品编码 */
    private String codeTs;

    /** 商品名称 */
    private String goodsName;

    /** 进出境标志 */
    private String flag;

    /** 进出境关区 */
    private String iEPort;

    /** 进出境日期 */
    private String iEDate;

    /** 申报口岸 */
    private String declPortCn;

    /** 申报时间 */
    private String declDate;

    /** 申报单位 */
    private String agentName;

    /** 经营单位 */
    private String tradeName;

    /** 货主单位 */
    private String ownerName;

    /** 司机 */
    private String driverName;

    /** 车牌 */
    private String veLicense;

    /**派单时间*/
    private String assignTime;

    /** 当班科室 */
    private String dutyDept;

    /** 查验关区 */
    private String customsCode;

    /** 人工查验人员1 */
    private String manChkPersonFirst;

    /** 人工查验人员2 */
    private String manChkPersonSecond;

    /** 人工审批科长 */
    private String chief;

    /** 查验开始时间 */
    private String manChkStartTime;

    /** 查验结束时间 */
    private String manChkEndTime;

    /** 查验结果 */
    private String checkResult;

    /** 查验描述 */
    private String checkNotes;

}
