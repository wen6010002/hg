package cn.szhg.smartbrain.modeling.dto.travel.detail;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


/**
 * 旅检监督统一入参
 */
@Data
public class TravelDetailRequestDto {


    /** 线索号 */
    @NotBlank(message = "线索号不能为空")
    private String id;

    /** 车牌 */
    @NotBlank(message = "车牌不能为空")
    private String license;

}

