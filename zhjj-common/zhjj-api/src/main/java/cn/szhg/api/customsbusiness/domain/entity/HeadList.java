package cn.szhg.api.customsbusiness.domain.entity;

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
public class HeadList implements Serializable {

  private String entryId;

  private String preEntryId;

  private String iEFlag;

  private String iEPort;

  private Timestamp iEDate;

  private Timestamp dDate;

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

  private String headOpTime;

  private long headIsDelete;

  private String declPortCn;

  private String iEPortCn;

  private String tradeCountryCn;

  private String tradeModeCn;

  private String tradeNameCredit;

  private String trafModeCn;

  private String tradeVtCode;

  private String agentVtCode;

  private double gNo;

  private String codeTs;

  private String gName;

  private String gModel;

  private String originCountry;

  private double contrItem;

  private String tradeCurr;

  private double exchangeRate;

  private double declPrice;

  private double declTotal;

  private String dutyMode;

  private double gQty;

  private String gUnit;

  private double qty1;

  private String unit1;

  private double qty2;

  private String unit2;

  private double tradeTotal;

  private double rmbPrice;

  private double usdPrice;

  private double dutyValue;

  private double workUsd;

  private String classMark;

  private String gCertFlag;

  private String tariffMark;

  private String dutyType;

  private double realDuty;

  private double dutyCut;

  private double dutyRate;

  private double dRate;

  private double qtyDutyRate;

  private double qtyDRate;

  private String taxType;

  private double realTax;

  private double taxCut;

  private double taxRate;

  private double tRate;

  private double qtyTaxRate;

  private String regType;

  private double realReg;

  private double regCut;

  private double regRate;

  private double rRate;

  private double qtyRegRate;

  private double qtyRRate;

  private double realAnti;

  private double antiRate;

  private double aRate;

  private double qtyAntiRate;

  private String prdtNo;

  private String goodsId;

  private String declCodeTs;

  private String agreementId;

  private double realRsv1;

  private double r1Rate;

  private double realRsv2;

  private double rsv2Cut;

  private String listOpTime;

  private long listIsDelete;

  private String entryYear;

  private String gUnitCn;

  private String unit1Cn;

  private String unit2Cn;

  private String originCountryCn;

  private String tradeCurrCn;
}