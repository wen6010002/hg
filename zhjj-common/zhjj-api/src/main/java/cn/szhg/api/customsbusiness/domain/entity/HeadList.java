package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * todo
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("head_list")
public class HeadList implements Serializable {

  @TableField("ENTRY_ID")
  private String entryId;

  @TableField("PRE_ENTRY_ID")
  private String preEntryId;

  @TableField("I_E_FLAG")
  private String iEFlag;

  @TableField("I_E_PORT")
  private String iEPort;

  @TableField("I_E_DATE")
  private Timestamp iEDate;

  @TableField("D_DATE")
  private Timestamp dDate;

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

  @TableField("HEAD_OP_TIME")
  private String headOpTime;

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

  @TableField("TRADE_VT_CODE")
  private String tradeVtCode;

  @TableField("AGENT_VT_CODE")
  private String agentVtCode;

  @TableField("G_NO")
  private double gNo;

  @TableField("CODE_TS")
  private String codeTs;

  @TableField("G_NAME")
  private String gName;

  @TableField("G_MODEL")
  private String gModel;

  @TableField("ORIGIN_COUNTRY")
  private String originCountry;

  @TableField("CONTR_ITEM")
  private double contrItem;

  @TableField("TRADE_CURR")
  private String tradeCurr;

  @TableField("EXCHANGE_RATE")
  private double exchangeRate;

  @TableField("DECL_PRICE")
  private double declPrice;

  @TableField("DECL_TOTAL")
  private double declTotal;

  @TableField("DUTY_MODE")
  private String dutyMode;

  @TableField("G_QTY")
  private double gQty;

  @TableField("G_UNIT")
  private String gUnit;

  @TableField("QTY1")
  private double qty1;

  @TableField("UNIT_1")
  private String unit1;

  @TableField("QTY_2")
  private double qty2;

  @TableField("UNIT_2")
  private String unit2;

  @TableField("TRADE_TOTAL")
  private double tradeTotal;

  @TableField("RMB_PRICE")
  private double rmbPrice;

  @TableField("USD_PRICE")
  private double usdPrice;

  @TableField("DUTY_VALUE")
  private double dutyValue;

  @TableField("WORK_USD")
  private double workUsd;

  @TableField("CLASS_MARK")
  private String classMark;

  @TableField("G_CERT_FLAG")
  private String gCertFlag;

  @TableField("TARIFF_MARK")
  private String tariffMark;

  @TableField("DUTY_TYPE")
  private String dutyType;

  @TableField("REAL_DUTY")
  private double realDuty;

  @TableField("DUTY_CUT")
  private double dutyCut;

  @TableField("DUTY_RATE")
  private double dutyRate;

  @TableField("D_RATE")
  private double dRate;

  @TableField("QTY_DUTY_RATE")
  private double qtyDutyRate;

  @TableField("QTY_D_RATE")
  private double qtyDRate;

  @TableField("TAX_TYPE")
  private String taxType;

  @TableField("REAL_TAX")
  private double realTax;

  @TableField("TAX_CUT")
  private double taxCut;

  @TableField("TAX_RATE")
  private double taxRate;

  @TableField("T_RATE")
  private double tRate;

  @TableField("QTY_TAX_RATE")
  private double qtyTaxRate;

  @TableField("REG_TYPE")
  private String regType;

  @TableField("REAL_REG")
  private double realReg;

  @TableField("REG_CUT")
  private double regCut;

  @TableField("REG_RATE")
  private double regRate;

  @TableField("R_RATE")
  private double rRate;

  @TableField("QTY_REG_RATE")
  private double qtyRegRate;

  @TableField("QTY_R_RATE")
  private double qtyRRate;

  @TableField("REAL_ANTI")
  private double realAnti;

  @TableField("ANTI_RATE")
  private double antiRate;

  @TableField("A_RATE")
  private double aRate;

  @TableField("QTY_ANTI_RATE")
  private double qtyAntiRate;

  @TableField("PRDT_NO")
  private String prdtNo;

  @TableField("GOODS_ID")
  private String goodsId;

  @TableField("DECL_CODE_TS")
  private String declCodeTs;

  @TableField("AGREEMENT_ID")
  private String agreementId;

  @TableField("REAL_RSV1")
  private double realRsv1;

  @TableField("R1_RATE")
  private double r1Rate;

  @TableField("REAL_RSV2")
  private double realRsv2;

  @TableField("RSV2_CUT")
  private double rsv2Cut;

  @TableField("LIST_OP_TIME")
  private String listOpTime;

  @TableField("LIST_IS_DELETE")
  private long listIsDelete;

  @TableField("ENTRY_YEAR")
  private String entryYear;

  @TableField("G_UNIT_CN")
  private String gUnitCn;

  @TableField("UNIT_1_CN")
  private String unit1Cn;

  @TableField("UNIT_2_CN")
  private String unit2Cn;

  @TableField("ORIGIN_COUNTRY_CN")
  private String originCountryCn;

  @TableField("TRADE_CURR_CN")
  private String tradeCurrCn;
}