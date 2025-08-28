package cn.szhg.smartbrain.modeling.dto.politics;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 出口管制商品监督模型入参
 */
@Data
public class ProhibitedRestrictedGoodsRequestDto extends ModelHomeDto {

    /** 商品名称 */
    private String goodsName;

    /** 贸易国 */
    private String tradeCountryCn;

}

