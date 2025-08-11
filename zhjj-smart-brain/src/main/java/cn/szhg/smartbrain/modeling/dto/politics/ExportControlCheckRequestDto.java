package cn.szhg.smartbrain.modeling.dto.politics;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 出口管制查验监督详情页入参
 */
@Data
public class ExportControlCheckRequestDto extends ModelHomeDto {


    /** 商品名称 */
    private String goodsName;

    /** 贸易国 */
    private String tradeCountryCn;

    /** 商品规格 */
    private String goodsModel;
}

