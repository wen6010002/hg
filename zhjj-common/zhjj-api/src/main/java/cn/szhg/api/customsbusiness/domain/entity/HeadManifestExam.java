package cn.szhg.api.customsbusiness.domain.entity;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * todo
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class HeadManifestExam implements Serializable {

    private static final long serialVersionUID = 1L;

    private String entryId;

    private String preEntryId;

    private String flag;

    private String iEPort;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime iEDate;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime declDate;

    private String destinationPort;

    private String trafName;

    private String voyageNo;

    private String trafMode;

    private String tradeCo;

    private String tradeName;

    private String districtCode;

    private String ownerCode;

    private String ownerName;

    private String agentCode;

    private String agentName;

    private String contrNo;

    private String billNo;

    private String tradeCountry;

    private String tradeMode;

    private String cutMode;

    private String transMode;

    private double containerNo;

    private double packNo;

    private double grossWt;

    private double netWt;

    private String wrapType;

    private String manualNo;

    private String licenseNo;

    private String apprNo;

    private String noteS;

    private String declPort;

    private String coOwner;

    private String taxyRgNo;

    private String relativeId;

    private String bondedNo;

    private String bpNo;

    private String typistNo;

    private String inputNo;

    private Timestamp pDate;

    private double modiNo;

    private String ediId;

    private String statusResult;

    private String declareNo;

    private String ediRemark;

    private String customsField;

    private String entryType;

    private String relativeManualNo;

    private double priceRange;

    private String specialFlag;

    private double delayDays;

    private double delayAccount;

    private String opTime;

    private long headIsDelete;

    private String declPortCn;

    private String iEPortCn;

    private String tradeCountryCn;

    private String tradeModeCn;

    private String tradeNameCredit;

    private String trafModeCn;

    private String manifestId;

    private String manifestIdFrom;

    private Timestamp chkIEDate;

    private String manifestIEFlag;

    private String customsCode;

    private String bindingType;

    private long billNum;

    private Timestamp bindingDate;

    private Timestamp manifestIEDate;

    private String ieChannelNo;

    private String ieRelEr;

    private Timestamp ieRelDate;

    private String ioChannelNo;

    private String ioRelEr;

    private Timestamp ioRelDate;

    private String driverName;

    private String driverId;

    private Timestamp createDate;

    private double veWt;

    private double goodsWt;

    private double realGrossWt;

    private String veLicenseNo;

    private String declCustomsCode;

    private double declCustomsRealGrossWt;

    private String mainFormType;

    private String borderIeRelEr;

    private Timestamp borderIeRelDate;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime approachDate;

    private String classes;

    private String dutyDept;

    private String dutyChkPerson;

    private String dutyProcPerson;

    private String cfCheckState;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime cfCreateTime;


    private String checkStatus;

    private String cfCheckType;

    private String cfCheckCustomsCode;

    private String checkNum;

    private Timestamp checkStartTime;

    private Timestamp checkEndTime;

    private String checkPersonName;

    private String checkPersonDept;

    private String checkPersonContactNumber;

    private String cfCheckRequestTotal;

    private String checkResultTotal;

    private String cfCheckProcIdea;

    private String checkProcResult;

    private String cfManifestId;

    private String cfBillNo;

    private String cfEntryId;

    private String lisenceId;

    private String lisenceName;

    private String lisenceNo;

    private String lisenceCode;

    private String riskType;

    private String cfTrafMode;

    private String rskPersonName;

    private String rskPersonDept;

    private String rskPersonContactNumber;

    private String woodCheckFlag;

    private String followFlag;

    private String orderType;

    private String cfCustomsCode;

    private String remark;

    private Timestamp declearTime;

    private String cfIEFlag;

    private String cfVoyageNo;

    private String cfDocumentType;

    private String isLcl;

    private String macRowState;

    private String macAssistanceApply;

    private Timestamp macAssistanceTime;

    private Timestamp cfDistributeTime;

    private String remarkMachine;

    private String remarkManual;

    private String inspectionRecordNo;

    private String inspectionCustomsCode;

    private String inspectionDeptId;

    private String inspectionDeptName;

    private String checkRate;

    private String cfContaId;

    private String checkArea;

    private Timestamp cfHepsInsertTime;

    private String cfCheckCustomsCodeCn;

    private String mrId;

    private Timestamp mrCreateTime;

    private String mrCreator;

    private String mrCreatorId;

    private Timestamp mrModifyTime;

    private String mrModifier;

    private String mrWfStatus;

    private String rowStatus;

    private String mrRecordNo;

    private Integer macProcIdea;

    private String checkResult;

    private String checkSiteId;

    private String checkSiteName;

    private String macChkPersonFirst;

    private String macChkPersonSecond;

    private String macCheckFirstResult;

    private String macCheckFirstNotes;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime macCheckFirstTime;

    private String macCheckSecondResult;

    private String macCheckSecondNotes;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime macCheckSecondTime;

    private String macChief;

    private String macChiefName;

    private String macCheckResult;

    private String macCheckNotes;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime macCheckDate;

    private Timestamp checkTime;

    private String checkAddr;

    private long dataType;

    private String mrContaId;

    private String areaReal;

    private String pound;


    private String isSamplingInspection;

    private String modifyCommandReason;

    private String mrEntryId;

    private String customCode;

    private Timestamp mrHepsInsertTime;

    private String cmId;

    private Timestamp cmCreateTime;

    private String cmCreator;

    private String cmCreatorId;

    private Timestamp cmModifyTime;

    private String cmModifier;

    private String cmModifierId;

    private String cmWfStatus;

    private String machineStatus;

    private String realCheckFlag;

    private Timestamp realCheckTime;

    private Timestamp realCheckExecuteTime;

    private String realCheckPersonCode;

    private String realCheckPersonName;

    private String realCheckNotes;

    private String realCheckResult;

    private String doubleCheckFlag;

    private Timestamp doubleCheckTime;

    private String doubleCheckType;

    private String doubleCheckResult;

    private String checkNotes;

    private String transferFlag;

    private String transferCustomsCode;

    private String cmCheckCustomsCode;

    private String recordNo;

    private String documentNo;

    private String documentType;

    private String status;

    private String cmEntryId;

    private String cmManifestId;

    private String cmBillNo;

    private String checkRequestTotal;

    private String checkRequestTotalResult;

    private String hollowFlag;

    private String cmIEFlag;

    private String cmCheckType;

    private String contaId;

    private Timestamp cmDistributeTime;

    private String confirmFlag;

    private String ordersDeptId;

    private String ordersDeptName;

    private String ordersPersonCode;

    private String ordersPersonName;

    private Timestamp ordersTime;

    private String assignDeptId;

    private String assignDeptName;

    private String assignPersonCode;

    private String assignPersonName;

    private Timestamp assignTime;

    private String assignInterveneFlag;

    private String assignInterveneNotes;

    private Timestamp pauseCheckTime;

    private String pauseCheckDeptId;

    private String pauseCheckDeptName;

    private String pauseCheckPersonCode;

    private String pauseCheckPersonName;

    private Timestamp restartCheckTime;

    private String restartCheckDeptId;

    private String restartCheckDeptName;

    private String restartCheckPersonCode;

    private String restartCheckPersonName;

    private String manProcResult;

    private String manProcIdea;

    private String manResultTotal;

    private String manChkSiteId;

    private String manChkSiteName;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime manChkStartTime;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime manChkEndTime;

    private String manChkDeptId;

    private String manChkDeptName;

    private String manChkPersonFirstCode;

    /** 人工查验人员1 */
    private String manChkPersonFirst;

    private String manChkPersonFirstName;

    private String manChkPersonSecondCode;

    private String manChkPersonSecondName;

    /** 人工查验人员2 */
    private String manChkPersonSecond;

    private String manChkNotes;

    private String manChkCase;

    private String manChkOtherDesc;

    private long docListing;

    private long docPound;

    private long docCase;

    private long docInspection;

    private long docClassified;

    private long docRule;

    private long docOther;

    private String extGoodsType;

    private String extWrapType;

    private String approveStatus;

    private String approveReason;

    private String applyApprovalStatus;

    private String submitSource;

    private Timestamp contaCheckStartTime;

    private Timestamp contaCheckEndTime;

    private Timestamp goodsCheckStartTime;

    private Timestamp goodsCheckEndTime;

    private Timestamp cmHepsInsertTime;

    private String beforeUnloadChk;

    private String beforeUnloadChkRemark;

    private String afterUnloadChk;

    private String afterUnloadChkRemark;

    private String machineCheckRemark;

    private String apeDepartId;

    private String apeDepartName;

    private String apePersonId;

    private String apePersonName;

    private Timestamp apeTime;

    private String wfModifierId;

    private String wfModifier;

    private String wfManProcResult;

    private String wfManProcIdea;

    private String mainCheckPerson;

    private String mainCheckPersonId;

    private String veLicense;

    private String ressignCount;

    private String ressignReasons;

    private String ressignChief;



    private String goodsName;

    private String codeTs;

    private String examMinute;

    private String goodsNo;

    private String country;

    private String goodsModel;

    private String tradeCurrCn;

    private String declPrice;

    private String goodsQty;

    private String goodsUnit;

    private String tradeTotal;

    private String chief;
}
