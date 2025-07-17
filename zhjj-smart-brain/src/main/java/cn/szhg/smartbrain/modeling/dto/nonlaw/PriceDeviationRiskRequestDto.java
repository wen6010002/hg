package cn.szhg.smartbrain.modeling.dto.nonlaw;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 价格偏离风险模型入参
 */
@Data
public class PriceDeviationRiskRequestDto extends ModelHomeDto {

    /** 中标企业 */
    private String companyName;

    /** 商品名称 */
    private String productName;


}

