package cn.szhg.api.customsbusiness.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * todo
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class List implements Serializable {

  private String entryId;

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

  private String opTime;

  private long listIsDelete;

  private String entryYear;

  private String gUnitCn;

  private String unit1Cn;

  private String unit2Cn;

  private String originCountryCn;

  private String tradeCurrCn;
}