package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 查验统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailResponseVo implements Serializable {


    /** 报关单号 */
    private String entryId;

    /** 舱单号 */
    private String manifestId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /** 提运单号 */
    private String billNo;

    /** 运输方式 */
    private String trafModeCn;

    /** 贸易方式 */
    private String tradeModeCn;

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

    /** 集装箱号 */
    private String contaId;

    /** 申报时间 */
    private String declDate;

    /** 进出境日期 */
    private String iEDate;

    /** 当班科室 */
    private String dutyDept;

    /** 车辆进场时间 */
    private String approachDate;

    /** 查验关区 */
    private String customsCode;

    /** 派单科室 */
    private String assignDeptName;

    /** 查验人员1 */
    private String manChkPersonFirst;

    /** 查验人员2 */
    private String manChkPersonSecond;

    /** 审批科长 */
    private String chief;

    /** 查验开始时间 */
    private String manChkStartTime;

    /** 查验结束时间 */
    private String manChkEndTime;

    /** 查验描述 */
    private String checkNotes;

    /** 查验结果 */
    private String checkResult;


}

