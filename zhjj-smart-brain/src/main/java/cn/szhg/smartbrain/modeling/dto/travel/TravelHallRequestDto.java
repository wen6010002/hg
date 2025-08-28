package cn.szhg.smartbrain.modeling.dto.travel;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 旅检大厅模型入参
 */
@Data
public class TravelHallRequestDto extends ModelHomeDto {


    /** 团伙通关次数 */
    private Integer totalCount;

    /** 科室 */
    private String dutyDept;

    /** 集中度 */
    private Float concentration;

}

