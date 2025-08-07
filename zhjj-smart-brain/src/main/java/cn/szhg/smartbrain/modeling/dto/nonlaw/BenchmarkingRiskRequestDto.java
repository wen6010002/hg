package cn.szhg.smartbrain.modeling.dto.nonlaw;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 围标风险模型入参
 */
@Data
public class BenchmarkingRiskRequestDto extends ModelHomeDto {

    /** 先行公司 */
    private String companyName;


    /** 提升度 */
    private String lift;

}

