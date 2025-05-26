package cn.szhg.smartbrain.modeling.dto.integrated;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;


@Data
public class ImageExceptionOperateRequestDto extends ModelHomeDto {


    /** 主体名称 */
    private String entityName;

    /** 关员 */
    private String personName;

}

