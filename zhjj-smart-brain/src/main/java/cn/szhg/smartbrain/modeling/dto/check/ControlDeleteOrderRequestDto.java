package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class ControlDeleteOrderRequestDto extends ModelHomeDto {

    /** 操作人*/
    private String handelUserName;
}

