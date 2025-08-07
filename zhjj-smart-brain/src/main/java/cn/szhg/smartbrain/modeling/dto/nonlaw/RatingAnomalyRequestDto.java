package cn.szhg.smartbrain.modeling.dto.nonlaw;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 评分异常模型入参
 */
@Data
public class RatingAnomalyRequestDto extends ModelHomeDto {

    /** 中标企业 */
    private String companyName;

    /** 项目名称 */
    private String projectName;

}

