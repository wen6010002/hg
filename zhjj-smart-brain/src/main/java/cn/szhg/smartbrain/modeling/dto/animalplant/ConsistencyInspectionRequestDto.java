package cn.szhg.smartbrain.modeling.dto.animalplant;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 动植物查验能力一致性入参
 */
@Data
public class ConsistencyInspectionRequestDto extends ModelHomeDto {

    /** 主体名称 */
    private String entityName;

    /** 商品名称 */
    private String goodsName;

    /** 任务单数量 */
    private Integer recordTotal;

    /** 查验人*/
    private String personName;

    /** 查验科室*/
    private String checkDept;

    /** 均差值*/
    private Double difference;

}

