package cn.szhg.smartbrain.modeling.dto.animalplant;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 动植检查验时效分析模型入参
 */
@Data
public class PrescriptionInspectionRequestDto extends ModelHomeDto {

    /** 主体名称 */
    private String entityName;

    /** 主体类型 */
    private String entityType;

    /** 商品名称 */
    private String goodsName;

    /** 任务单数量 */
    private Integer recordTotal;

    /** 查验人*/
    private String personName;

    /** 查验科室*/
    private String checkDept;

    /** 时长比*/
    private Double nonSampleRatio;
}

