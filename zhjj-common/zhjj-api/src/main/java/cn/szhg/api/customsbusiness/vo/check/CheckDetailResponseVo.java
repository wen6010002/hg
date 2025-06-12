package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 货运查验统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailResponseVo extends FreightInspectionVo implements Serializable{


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

    /** 布控时间 */
    private String cfCreateTime;

    /** 当班科室 */
    private String dutyDept;

    /** 车辆进场时间 */
    private String approachDate;

    /** 进出境关区 */
    private String iEPort;

    /** 申报关区 */
    private String declPortCn;

    /** 查验关区 */
    private String customsCode;

    /** 派单科室 */
    private String assignDeptName;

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

    /** 查验描述 */
    private String checkNotes;

    /** 查验结果 */
    private String checkResult;

    /** 查验科室*/
    private String manChkDeptName;

    /** 进出境标志 */
    private String flag;

    /** 人工查验处理意见 */
    private String manProcIdea;

    /** 机件查验记录 */
    private String checkChiefNotes;

    /** 查验方式 */
    private String cfCheckType;

    /** 机件查验结果 */
    private String macCheckResult;

    /** 查验指令备注 */
    private String remark;

    /** 机检查验人员1 */
    private String macChkPersonFirst;

    /** 机检查验人员2 */
    private String macChkPersonSecond;

    /** 机检审批科长 */
    private String macChief;

    /** 机检查验日期 */
    private String macCheckDate;

    /**是否取样送检*/
    private String isSamplingInspection;

    /** 机件查验处理意见 */
    private String macProcIdea;

    /** 平均查验时效 */
    private String examMinute;

    /** 商品名称 */
    private String goodsName;

    /** 商品序号 */
    private String goodsNo;

    /** 国家 */
    private String country;

    /** 商品编码 */
    private String codeTs;

    /** 改派次数*/
    private String ressignCount;

    /** 改派理由 */
    private String ressignReasons;

    /** 改派人 */
    private String ressignChief;

    /**商品规格*/
    private String goodsModel;

    /**成交币制*/
    private String tradeCurrCn;

    /**成交单价*/
    private String declPrice;

    /**成交数量*/
    private String goodsQty;

    /**计量单位*/
    private String goodsUnit;

    /**成交金额*/
    private String tradeTotal;

    /**查验环节*/
    private String status;

    /**布控部门*/
    private String checkPersonDept;

    /**细化部门*/
    private String rskPersonDept;

    /**布控人*/
    private String checkPersonName;

    /**中控时间*/
    private String distributeTime;

    /**
     * 派单时间
     */
    private String assignTime;
    /**
     * 结果录入时间
     */
    private String hepsInsertTime;

    private String checkBoss;

    private String modifyTime;

    private String assignBoss;

    private String persons;

    private String checkRequestTotal;

    private String reaCount;

    private String reaReasons;

    private String reaChief;

}

