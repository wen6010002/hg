package cn.szhg.smartbrain.modeling.dto.image;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class ImageFocusRequestDto extends ModelHomeDto {

    /** 监督主体*/
    private String personName;

    /** 监管主体*/
    private String entityName;

    /** 集中度 */
    private Float concentration;
}

