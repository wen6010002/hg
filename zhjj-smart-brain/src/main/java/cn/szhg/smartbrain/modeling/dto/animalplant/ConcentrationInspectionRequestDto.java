package cn.szhg.smartbrain.modeling.dto.animalplant;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 动植物连续跟科请求参数
 */
@Data
public class ConcentrationInspectionRequestDto extends ModelHomeDto {


    /** 连续跟科天数 */
    private Integer days;

    /** 当班科室 */
    private String dutyDept;

    /** 主体名称 */
    private String entityName;

    /** 主体类型 */
    private String entityType;

    /** 商品名称 */
    private String goodsName;

}

