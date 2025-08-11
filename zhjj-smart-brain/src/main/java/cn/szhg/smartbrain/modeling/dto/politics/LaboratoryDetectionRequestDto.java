package cn.szhg.smartbrain.modeling.dto.politics;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 出口管制实验室检测详情入参
 */
@Data
public class LaboratoryDetectionRequestDto extends ModelHomeDto {


    /** 商品名称 */
    private String goodsName;

    /** 贸易国 */
    private String tradeCountryCn;

    /** 检测人 */
    private String personName;

    /** 检测机构 */
    private String testOrgName;
}

