package cn.szhg.api.customsbusiness.vo.cross;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 跨境电商查验时效详情回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrossPrescriptionDetailResponseVo implements Serializable {

    /** 提运单号 */
    private String billNo;

    /** 查验关区 */
    private String customsCode;

    /** 申报关区 */
    private String declCustomsCode;

    /** 清单号 */
    private String invtNo;

    /** 申报企业 */
    private String agentName;
/**/
    /** 货主企业 */
    private String ownerName;

    /** 电商企业 */
    private String ebcName;

    /** 运输工具 */
    private String trafName;

    /** 物流企业 */
    private String logisticsName;

    /** 查验人员1 */
    private String ChkPersonFirst;

    /** 查验人员2 */
    private String ChkPersonSecond;

    /** 运抵时间 */
    private String arrivalTime;

    /** 查验结束时间 */
    private String checkDate;

    /** 进出境时间 */
    private String iEDate;

    /** 查验科室 */
    private String chkDeptName;

    /** 查验结果 */
    private String checkResult;

    /** 风险类型 */
    private String riskType;

    /** 平均查验时长 */
    private String examMinute;

    /** 运输方式 */
    private String trafMode;

    /** 清单备注 */
    private String notes;

    /** 查验备注 */
    private String lastModifyDesc;

}

