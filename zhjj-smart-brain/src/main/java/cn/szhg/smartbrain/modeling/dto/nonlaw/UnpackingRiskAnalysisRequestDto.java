package cn.szhg.smartbrain.modeling.dto.nonlaw;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 拆包风险分析模型入参
 */
@Data
public class UnpackingRiskAnalysisRequestDto extends ModelHomeDto {

    /** 中标企业 */
    private String companyName;

    /** 风险类型（部门或人） */
    private String riskType;

    /** 风险部门/风险人 */
    private String department;

}

