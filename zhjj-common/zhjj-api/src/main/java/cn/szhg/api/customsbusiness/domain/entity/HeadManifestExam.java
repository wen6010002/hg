package cn.szhg.api.customsbusiness.domain.entity;

import cn.hutool.core.date.DatePattern;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("head_manifest_exam")
public class HeadManifestExam implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ENTRY_ID")
    private String entryId;

    @TableField("PRE_ENTRY_ID")
    private String preEntryId;

    @TableField("I_E_FLAG")
    private String flag;

    @TableField("I_E_PORT")
    private String iEPort;

    @TableField("I_E_DATE")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime iEDate;

    @TableField("D_DATE")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime declDate;

    @TableField("DESTINATION_PORT")
    private String destinationPort;

    @TableField("TRAF_NAME")
    private String trafName;

    @TableField("VOYAGE_NO")
    private String voyageNo;

    @TableField("TRAF_MODE")
    private String trafMode;

    @TableField("TRADE_CO")
    private String tradeCo;

    @TableField("TRADE_NAME")
    private String tradeName;

    @TableField("DISTRICT_CODE")
    private String districtCode;

    @TableField("OWNER_CODE")
    private String ownerCode;

    @TableField("OWNER_NAME")
    private String ownerName;

    @TableField("AGENT_CODE")
    private String agentCode;

    @TableField("AGENT_NAME")
    private String agentName;

    @TableField("CONTR_NO")
    private String contrNo;

    @TableField("BILL_NO")
    private String billNo;

    @TableField("TRADE_COUNTRY")
    private String tradeCountry;

    @TableField("TRADE_MODE")
    private String tradeMode;

    @TableField("CUT_MODE")
    private String cutMode;

    @TableField("TRANS_MODE")
    private String transMode;

    @TableField("CONTAINER_NO")
    private double containerNo;

    @TableField("PACK_NO")
    private double packNo;

    @TableField("GROSS_WT")
    private double grossWt;

    @TableField("NET_WT")
    private double netWt;

    @TableField("WRAP_TYPE")
    private String wrapType;

    @TableField("MANUAL_NO")
    private String manualNo;

    @TableField("LICENSE_NO")
    private String licenseNo;

    @TableField("APPR_NO")
    private String apprNo;

    @TableField("NOTE_S")
    private String noteS;

    @TableField("DECL_PORT")
    private String declPort;

    @TableField("CO_OWNER")
    private String coOwner;

    @TableField("TAXY_RG_NO")
    private String taxyRgNo;

    @TableField("RELATIVE_ID")
    private String relativeId;

    @TableField("BONDED_NO")
    private String bondedNo;

    @TableField("BP_NO")
    private String bpNo;

    @TableField("TYPIST_NO")
    private String typistNo;

    @TableField("INPUT_NO")
    private String inputNo;

    @TableField("P_DATE")
    private Timestamp pDate;

    @TableField("MODI_NO")
    private double modiNo;

    @TableField("EDI_ID")
    private String ediId;

    @TableField("STATUS_RESULT")
    private String statusResult;

    @TableField("DECLARE_NO")
    private String declareNo;

    @TableField("EDI_REMARK")
    private String ediRemark;

    @TableField("CUSTOMS_FIELD")
    private String customsField;

    @TableField("ENTRY_TYPE")
    private String entryType;

    @TableField("RELATIVE_MANUAL_NO")
    private String relativeManualNo;

    @TableField("PRICE_RANGE")
    private double priceRange;

    @TableField("SPECIAL_FLAG")
    private String specialFlag;

    @TableField("DELAY_DAYS")
    private double delayDays;

    @TableField("DELAY_ACCOUNT")
    private double delayAccount;

    @TableField("OP_TIME")
    private String opTime;

    @TableField("HEAD_IS_DELETE")
    private long headIsDelete;

    @TableField("DECL_PORT_CN")
    private String declPortCn;

    @TableField("I_E_PORT_CN")
    private String iEPortCn;

    @TableField("TRADE_COUNTRY_CN")
    private String tradeCountryCn;

    @TableField("TRADE_MODE_CN")
    private String tradeModeCn;

    @TableField("TRADE_NAME_CREDIT")
    private String tradeNameCredit;

    @TableField("TRAF_MODE_CN")
    private String trafModeCn;

    @TableField("MANIFEST_ID")
    private String manifestId;

    @TableField("MANIFEST_ID_FROM")
    private String manifestIdFrom;

    @TableField("CHK_I_E_DATE")
    private Timestamp chkIEDate;

    @TableField("MANIFEST_I_E_FLAG")
    private String manifestIEFlag;

    @TableField("CUSTOMS_CODE")
    private String customsCode;

    @TableField("BINDING_TYPE")
    private String bindingType;

    @TableField("BILL_NUM")
    private long billNum;

    @TableField("BINDING_DATE")
    private Timestamp bindingDate;

    @TableField("MANIFEST_I_E_DATE")
    private Timestamp manifestIEDate;

    @TableField("IE_CHANNEL_NO")
    private String ieChannelNo;

    @TableField("IE_REL_ER")
    private String ieRelEr;

    @TableField("IE_REL_DATE")
    private Timestamp ieRelDate;

    @TableField("IO_CHANNEL_NO")
    private String ioChannelNo;

    @TableField("IO_REL_ER")
    private String ioRelEr;

    @TableField("IO_REL_DATE")
    private Timestamp ioRelDate;

    @TableField("DRIVER_NAME")
    private String driverName;

    @TableField("DRIVER_ID")
    private String driverId;

    @TableField("CREATE_DATE")
    private Timestamp createDate;

    @TableField("VE_WT")
    private double veWt;

    @TableField("GOODS_WT")
    private double goodsWt;

    @TableField("REAL_GROSS_WT")
    private double realGrossWt;

    @TableField("VE_LICENSE_NO")
    private String veLicenseNo;

    @TableField("DECL_CUSTOMS_CODE")
    private String declCustomsCode;

    @TableField("DECL_CUSTOMS_REAL_GROSS_WT")
    private double declCustomsRealGrossWt;

    @TableField("MAIN_FORM_TYPE")
    private String mainFormType;

    @TableField("BORDER_IE_REL_ER")
    private String borderIeRelEr;

    @TableField("BORDER_IE_REL_DATE")
    private Timestamp borderIeRelDate;

    @TableField("I_DATE")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime approachDate;

    @TableField("CLASSES")
    private String classes;

    @TableField("DUTY_DEPT")
    private String dutyDept;

    @TableField("DUTY_CHK_PERSON")
    private String dutyChkPerson;

    @TableField("DUTY_PROC_PERSON")
    private String dutyProcPerson;

    @TableField("CF_CHECK_STATE")
    private String cfCheckState;

    @TableField("CF_CREATE_TIME")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private String cfCreateTime;


    @TableField("CHECK_STATUS")
    private String checkStatus;

    @TableField("CF_CHECK_TYPE")
    private String cfCheckType;

    @TableField("CF_CHECK_CUSTOMS_CODE")
    private String cfCheckCustomsCode;

    @TableField("CHECK_NUM")
    private String checkNum;

    @TableField("CHECK_START_TIME")
    private Timestamp checkStartTime;

    @TableField("CHECK_END_TIME")
    private Timestamp checkEndTime;

    @TableField("CHECK_PERSON_NAME")
    private String checkPersonName;

    @TableField("CHECK_PERSON_DEPT")
    private String checkPersonDept;

    @TableField("CHECK_PERSON_CONTACT_NUMBER")
    private String checkPersonContactNumber;

    @TableField("CF_CHECK_REQUEST_TOTAL")
    private String cfCheckRequestTotal;

    @TableField("CHECK_RESULT_TOTAL")
    private String checkResultTotal;

    @TableField("CF_CHECK_PROC_IDEA")
    private String cfCheckProcIdea;

    @TableField("CHECK_PROC_RESULT")
    private String checkProcResult;

    @TableField("CF_MANIFEST_ID")
    private String cfManifestId;

    @TableField("CF_BILL_NO")
    private String cfBillNo;

    @TableField("CF_ENTRY_ID")
    private String cfEntryId;

    @TableField("LISENCE_ID")
    private String lisenceId;

    @TableField("LISENCE_NAME")
    private String lisenceName;

    @TableField("LISENCE_NO")
    private String lisenceNo;

    @TableField("LISENCE_CODE")
    private String lisenceCode;

    @TableField("RISK_TYPE")
    private String riskType;

    @TableField("CF_TRAF_MODE")
    private String cfTrafMode;

    @TableField("RSK_PERSON_NAME")
    private String rskPersonName;

    @TableField("RSK_PERSON_DEPT")
    private String rskPersonDept;

    @TableField("RSK_PERSON_CONTACT_NUMBER")
    private String rskPersonContactNumber;

    @TableField("WOOD_CHECK_FLAG")
    private String woodCheckFlag;

    @TableField("FOLLOW_FLAG")
    private String followFlag;

    @TableField("ORDER_TYPE")
    private String orderType;

    @TableField("CF_CUSTOMS_CODE")
    private String cfCustomsCode;

    @TableField("REMARK")
    private String remark;

    @TableField("DECLEAR_TIME")
    private Timestamp declearTime;

    @TableField("CF_I_E_FLAG")
    private String cfIEFlag;

    @TableField("CF_VOYAGE_NO")
    private String cfVoyageNo;

    @TableField("CF_DOCUMENT_TYPE")
    private String cfDocumentType;

    @TableField("IS_LCL")
    private String isLcl;

    @TableField("MAC_ROW_STATE")
    private String macRowState;

    @TableField("MAC_ASSISTANCE_APPLY")
    private String macAssistanceApply;

    @TableField("MAC_ASSISTANCE_TIME")
    private Timestamp macAssistanceTime;

    @TableField("CF_DISTRIBUTE_TIME")
    private Timestamp cfDistributeTime;

    @TableField("REMARK_MACHINE")
    private String remarkMachine;

    @TableField("REMARK_MANUAL")
    private String remarkManual;

    @TableField("INSPECTION_RECORD_NO")
    private String inspectionRecordNo;

    @TableField("INSPECTION_CUSTOMS_CODE")
    private String inspectionCustomsCode;

    @TableField("INSPECTION_DEPT_ID")
    private String inspectionDeptId;

    @TableField("INSPECTION_DEPT_NAME")
    private String inspectionDeptName;

    @TableField("CHECK_RATE")
    private String checkRate;

    @TableField("CF_CONTA_ID")
    private String cfContaId;

    @TableField("CHECK_AREA")
    private String checkArea;

    @TableField("CF_HEPS_INSERT_TIME")
    private Timestamp cfHepsInsertTime;

    @TableField("CF_CHECK_CUSTOMS_CODE_CN")
    private String cfCheckCustomsCodeCn;

    @TableField("MR_ID")
    private String mrId;

    @TableField("MR_CREATE_TIME")
    private Timestamp mrCreateTime;

    @TableField("MR_CREATOR")
    private String mrCreator;

    @TableField("MR_CREATOR_ID")
    private String mrCreatorId;

    @TableField("MR_MODIFY_TIME")
    private Timestamp mrModifyTime;

    @TableField("MR_MODIFIER")
    private String mrModifier;

    @TableField("MR_WF_STATUS")
    private String mrWfStatus;

    @TableField("ROW_STATUS")
    private String rowStatus;

    @TableField("MR_RECORD_NO")
    private String mrRecordNo;

    @TableField("CHECK_PROC_IDEA")
    private Integer macProcIdea;

    @TableField("CHECK_RESULT")
    private String checkResult;

    @TableField("CHECK_SITE_ID")
    private String checkSiteId;

    @TableField("CHECK_SITE_NAME")
    private String checkSiteName;

    @TableField("CHECK_PERSON1_CODE")
    private String macChkPersonFirst;

    @TableField("CHECK_PERSON2_CODE")
    private String macChkPersonSecond;

    @TableField("CHECK_FIRST_RESULT")
    private String macCheckFirstResult;

    @TableField("CHECK_FIRST_NOTES")
    private String macCheckFirstNotes;

    @TableField("CHECK_FIRST_TIME")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime macCheckFirstTime;

    @TableField("CHECK_SECOND_RESULT")
    private String macCheckSecondResult;

    @TableField("CHECK_SECOND_NOTES")
    private String macCheckSecondNotes;

    @TableField("CHECK_SECOND_TIME")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime macCheckSecondTime;

    @TableField("CHECK_CHIEF_CODE")
    private String macChief;

    @TableField("CHECK_CHIEF_NAME")
    private String macChiefName;

    @TableField("CHECK_CHIEF_RESULT")
    private String macCheckResult;

    @TableField("CHECK_CHIEF_NOTES")
    private String macCheckNotes;

    @TableField("CHECK_CHIEF_DATE")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime macCheckDate;

    @TableField("CHECK_TIME")
    private Timestamp checkTime;

    @TableField("CHECK_ADDR")
    private String checkAddr;

    @TableField("DATA_TYPE")
    private long dataType;

    @TableField("MR_CONTA_ID")
    private String mrContaId;

    @TableField("AREA_REAL")
    private String areaReal;

    @TableField("POUND")
    private String pound;


    @TableField("IS_SAMPLING_INSPECTION")
    private String isSamplingInspection;

    @TableField("MODIFY_COMMAND_REASON")
    private String modifyCommandReason;

    @TableField("MR_ENTRY_ID")
    private String mrEntryId;

    @TableField("CUSTOM_CODE")
    private String customCode;

    @TableField("MR_HEPS_INSERT_TIME")
    private Timestamp mrHepsInsertTime;

    @TableField("CM_ID")
    private String cmId;

    @TableField("CM_CREATE_TIME")
    private Timestamp cmCreateTime;

    @TableField("CM_CREATOR")
    private String cmCreator;

    @TableField("CM_CREATOR_ID")
    private String cmCreatorId;

    @TableField("CM_MODIFY_TIME")
    private Timestamp cmModifyTime;

    @TableField("CM_MODIFIER")
    private String cmModifier;

    @TableField("CM_MODIFIER_ID")
    private String cmModifierId;

    @TableField("CM_WF_STATUS")
    private String cmWfStatus;

    @TableField("MACHINE_STATUS")
    private String machineStatus;

    @TableField("REAL_CHECK_FLAG")
    private String realCheckFlag;

    @TableField("REAL_CHECK_TIME")
    private Timestamp realCheckTime;

    @TableField("REAL_CHECK_EXECUTE_TIME")
    private Timestamp realCheckExecuteTime;

    @TableField("REAL_CHECK_PERSON_CODE")
    private String realCheckPersonCode;

    @TableField("REAL_CHECK_PERSON_NAME")
    private String realCheckPersonName;

    @TableField("REAL_CHECK_NOTES")
    private String realCheckNotes;

    @TableField("REAL_CHECK_RESULT")
    private String realCheckResult;

    @TableField("DOUBLE_CHECK_FLAG")
    private String doubleCheckFlag;

    @TableField("DOUBLE_CHECK_TIME")
    private Timestamp doubleCheckTime;

    @TableField("DOUBLE_CHECK_TYPE")
    private String doubleCheckType;

    @TableField("DOUBLE_CHECK_RESULT")
    private String doubleCheckResult;

    @TableField("DOUBLE_CHECK_NOTES")
    private String checkNotes;

    @TableField("TRANSFER_FLAG")
    private String transferFlag;

    @TableField("TRANSFER_CUSTOMS_CODE")
    private String transferCustomsCode;

    @TableField("CM_CHECK_CUSTOMS_CODE")
    private String cmCheckCustomsCode;

    @TableField("RECORD_NO")
    private String recordNo;

    @TableField("DOCUMENT_NO")
    private String documentNo;

    @TableField("DOCUMENT_TYPE")
    private String documentType;

    @TableField("CM_CHECK_STATE")
    private String status;

    @TableField("CM_ENTRY_ID")
    private String cmEntryId;

    @TableField("CM_MANIFEST_ID")
    private String cmManifestId;

    @TableField("CM_BILL_NO")
    private String cmBillNo;

    @TableField("CHECK_REQUEST_TOTAL")
    private String checkRequestTotal;

    @TableField("CHECK_REQUEST_TOTAL_RESULT")
    private String checkRequestTotalResult;

    @TableField("HOLLOW_FLAG")
    private String hollowFlag;

    @TableField("CM_I_E_FLAG")
    private String cmIEFlag;

    @TableField("CM_CHECK_TYPE")
    private String cmCheckType;

    @TableField("CM_CONTA_ID")
    private String contaId;

    @TableField("CM_DISTRIBUTE_TIME")
    private Timestamp cmDistributeTime;

    @TableField("CONFIRM_FLAG")
    private String confirmFlag;

    @TableField("ORDERS_DEPT_ID")
    private String ordersDeptId;

    @TableField("ORDERS_DEPT_NAME")
    private String ordersDeptName;

    @TableField("ORDERS_PERSON_CODE")
    private String ordersPersonCode;

    @TableField("ORDERS_PERSON_NAME")
    private String ordersPersonName;

    @TableField("ORDERS_TIME")
    private Timestamp ordersTime;

    @TableField("ASSIGN_DEPT_ID")
    private String assignDeptId;

    @TableField("ASSIGN_DEPT_NAME")
    private String assignDeptName;

    @TableField("ASSIGN_PERSON_CODE")
    private String assignPersonCode;

    @TableField("ASSIGN_PERSON_NAME")
    private String assignPersonName;

    @TableField("ASSIGN_TIME")
    private Timestamp assignTime;

    @TableField("ASSIGN_INTERVENE_FLAG")
    private String assignInterveneFlag;

    @TableField("ASSIGN_INTERVENE_NOTES")
    private String assignInterveneNotes;

    @TableField("PAUSE_CHECK_TIME")
    private Timestamp pauseCheckTime;

    @TableField("PAUSE_CHECK_DEPT_ID")
    private String pauseCheckDeptId;

    @TableField("PAUSE_CHECK_DEPT_NAME")
    private String pauseCheckDeptName;

    @TableField("PAUSE_CHECK_PERSON_CODE")
    private String pauseCheckPersonCode;

    @TableField("PAUSE_CHECK_PERSON_NAME")
    private String pauseCheckPersonName;

    @TableField("RESTART_CHECK_TIME")
    private Timestamp restartCheckTime;

    @TableField("RESTART_CHECK_DEPT_ID")
    private String restartCheckDeptId;

    @TableField("RESTART_CHECK_DEPT_NAME")
    private String restartCheckDeptName;

    @TableField("RESTART_CHECK_PERSON_CODE")
    private String restartCheckPersonCode;

    @TableField("RESTART_CHECK_PERSON_NAME")
    private String restartCheckPersonName;

    @TableField("MAN_PROC_RESULT")
    private String manProcResult;

    @TableField("MAN_PROC_IDEA")
    private String manProcIdea;

    @TableField("MAN_RESULT_TOTAL")
    private String manResultTotal;

    @TableField("MAN_CHK_SITE_ID")
    private String manChkSiteId;

    @TableField("MAN_CHK_SITE_NAME")
    private String manChkSiteName;

    @TableField("MAN_CHK_TIME_START")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime manChkStartTime;

    @TableField("MAN_CHK_TIME_END")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime manChkEndTime;

    @TableField("MAN_CHK_DEPT_ID")
    private String manChkDeptId;

    @TableField("MAN_CHK_DEPT_NAME")
    private String manChkDeptName;

    @TableField("MAN_CHK_PERSON1_CODE")
    private String manChkPersonFirstCode;

    /** 人工查验人员1 */
    @TableField(exist = false)
    private String manChkPersonFirst;

    @TableField("MAN_CHK_PERSON1_NAME")
    private String manChkPersonFirstName;

    @TableField("MAN_CHK_PERSON2_CODE")
    private String manChkPersonSecondCode;

    @TableField("MAN_CHK_PERSON2_NAME")
    private String manChkPersonSecondName;

    /** 人工查验人员2 */
    @TableField(exist = false)
    private String manChkPersonSecond;

    @TableField("MAN_CHK_NOTES")
    private String manChkNotes;

    @TableField("MAN_CHK_CASE")
    private String manChkCase;

    @TableField("MAN_CHK_OTHER_DESC")
    private String manChkOtherDesc;

    @TableField("DOC_LISTING")
    private long docListing;

    @TableField("DOC_POUND")
    private long docPound;

    @TableField("DOC_CASE")
    private long docCase;

    @TableField("DOC_INSPECTION")
    private long docInspection;

    @TableField("DOC_CLASSIFIED")
    private long docClassified;

    @TableField("DOC_RULE")
    private long docRule;

    @TableField("DOC_OTHER")
    private long docOther;

    @TableField("EXT_GOODS_TYPE")
    private String extGoodsType;

    @TableField("EXT_WRAP_TYPE")
    private String extWrapType;

    @TableField("APPROVE_STATUS")
    private String approveStatus;

    @TableField("APPROVE_REASON")
    private String approveReason;

    @TableField("APPLY_APPROVAL_STATUS")
    private String applyApprovalStatus;

    @TableField("SUBMIT_SOURCE")
    private String submitSource;

    @TableField("CONTA_CHECK_START_TIME")
    private Timestamp contaCheckStartTime;

    @TableField("CONTA_CHECK_END_TIME")
    private Timestamp contaCheckEndTime;

    @TableField("GOODS_CHECK_START_TIME")
    private Timestamp goodsCheckStartTime;

    @TableField("GOODS_CHECK_END_TIME")
    private Timestamp goodsCheckEndTime;

    @TableField("CM_HEPS_INSERT_TIME")
    private Timestamp cmHepsInsertTime;

    @TableField("BEFORE_UNLOAD_CHK")
    private String beforeUnloadChk;

    @TableField("BEFORE_UNLOAD_CHK_REMARK")
    private String beforeUnloadChkRemark;

    @TableField("AFTER_UNLOAD_CHK")
    private String afterUnloadChk;

    @TableField("AFTER_UNLOAD_CHK_REMARK")
    private String afterUnloadChkRemark;

    @TableField("MACHINE_CHECK_REMARK")
    private String machineCheckRemark;

    @TableField("APE_DEPART_ID")
    private String apeDepartId;

    @TableField("APE_DEPART_NAME")
    private String apeDepartName;

    @TableField("APE_PERSON_ID")
    private String apePersonId;

    @TableField("APE_PERSON_NAME")
    private String apePersonName;

    @TableField("APE_TIME")
    private Timestamp apeTime;

    @TableField("WF_MODIFIER_ID")
    private String wfModifierId;

    @TableField("WF_MODIFIER")
    private String wfModifier;

    @TableField("WF_MAN_PROC_RESULT")
    private String wfManProcResult;

    @TableField("WF_MAN_PROC_IDEA")
    private String wfManProcIdea;

    @TableField("MAIN_CHECK_PERSON")
    private String mainCheckPerson;

    @TableField("MAIN_CHECK_PERSON_ID")
    private String mainCheckPersonId;

    @TableField("VE_LICENSE_NO_FULL")
    private String veLicense;

    @TableField("REASSIGNMENT_COUNT")
    private String ressignCount;

    @TableField("REASSIGN_REASONS")
    private String ressignReasons;

    @TableField("REASSIGN_CHEIF")
    private String ressignChief;



    @TableField(exist = false)
    private String goodsName;

    @TableField(exist = false)
    private String codeTs;

    @TableField(exist = false)
    private String examMinute;

    @TableField(exist = false)
    private String goodsNo;

    @TableField(exist = false)
    private String country;

    @TableField(exist = false)
    private String goodsModel;

    @TableField(exist = false)
    private String tradeCurrCn;

    @TableField(exist = false)
    private String declPrice;

    @TableField(exist = false)
    private String goodsQty;

    @TableField(exist = false)
    private String goodsUnit;

    @TableField(exist = false)
    private String tradeTotal;

    @TableField(exist = false)
    private String chief;
}
