package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;


/**
 * 属地查检处置时效分析模型入参
 */
@Data
public class TerritorialTimeRequestDto extends ModelHomeDto {

    /** 查验科室 */
    private String checkDeptName;

    /** 查验处理时长 */
    private Integer checkProcessTime;

}


