package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 解控前删单实体
 */
@Data
public class ControlDeleteOrderRequestDto extends ModelHomeDto {

    /** 操作人*/
    private String handelUserName;
}

