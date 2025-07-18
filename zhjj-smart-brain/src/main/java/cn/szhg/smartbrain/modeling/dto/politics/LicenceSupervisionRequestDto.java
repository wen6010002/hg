package cn.szhg.smartbrain.modeling.dto.politics;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 出口管制查验监督列表页查询参数
 */
@Data
public class LicenceSupervisionRequestDto extends ModelHomeDto {


    /** 商品名称 */
    private String goodsName;

    /** 贸易国 */
    private String tradeCountryCn;

    /** 许可证编号 */
    private String licenseNoClean;
}

