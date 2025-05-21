package cn.szhg.smartbrain.modeling.dto.integrated;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;


@Data
public class PassValidityRequestDto extends ModelHomeDto {

    /** 口岸类型 */
    private String customsType;

}

