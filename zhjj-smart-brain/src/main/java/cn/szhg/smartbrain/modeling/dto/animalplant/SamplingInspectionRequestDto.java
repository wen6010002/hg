package cn.szhg.smartbrain.modeling.dto.animalplant;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 动植物取样送检模型入参
 */
@Data
public class SamplingInspectionRequestDto extends ModelHomeDto {


    /** 主体名称 */
    private String entityName;

    /** 主体类型 */
    private String entityType;

    /** 商品名称 */
    private String goodsName;

    /** 查获率*/
    private Double caughtRatio;

    /** 查验人*/
    private String personName;

    /** 偏差值*/
    private Double difference;

}

