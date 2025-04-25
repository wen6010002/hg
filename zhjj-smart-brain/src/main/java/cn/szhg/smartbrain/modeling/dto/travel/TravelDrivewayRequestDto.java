package cn.szhg.smartbrain.modeling.dto.travel;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class TravelDrivewayRequestDto extends ModelHomeDto {


    /** 问题主体 */
    private String entityName;

    /** 连续跟科次数 */
    private Integer rCount;

}

