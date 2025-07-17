package cn.szhg.smartbrain.modeling.vo.nonlaw;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 价格偏离风险模型出参
 */
@Data
public class PriceDeviationRiskVo extends ModelHomeVo {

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

}

