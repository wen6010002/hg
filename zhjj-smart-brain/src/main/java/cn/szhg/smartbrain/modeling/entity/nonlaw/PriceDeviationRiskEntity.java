package cn.szhg.smartbrain.modeling.entity.nonlaw;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 价格偏离风险模型实体
 */
@Data
@TableName("price_deviation_risk_model_clue")
public class PriceDeviationRiskEntity extends BaseEntity {

    /** 中标企业 */
    @TableField(value = "bid_company")
    private String bidCompany;

    /** 商品名称 */
    @TableField(value = "product_name")
    private String productName;

    /** 商品型号 */
    @TableField(value = "product_type")
    private String productType;

    /** 商品品牌 */
    @TableField(value = "product_brand")
    private String productBrand;

    /** 风险时间段 */
    @TableField(value = "time_period")
    private String timePeriod;

    /** 采购次数 */
    @TableField(value = "number_of_procurement")
    private String numberOfProcurement;

    /** 最低报价 */
    @TableField(value = "lowest_quotation")
    private String lowestQuotation;

    /** 最高报价 */
    @TableField(value = "max_quotation")
    private String maxQuotation;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

