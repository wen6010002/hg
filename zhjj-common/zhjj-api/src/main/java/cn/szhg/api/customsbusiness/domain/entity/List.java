package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("list")
public class List implements Serializable {

  @TableId(value = "ENTRY_ID", type = IdType.INPUT)
  private String entryId;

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

  @TableField("QTY_1")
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

  @TableField("OP_TIME")
  private String opTime;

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