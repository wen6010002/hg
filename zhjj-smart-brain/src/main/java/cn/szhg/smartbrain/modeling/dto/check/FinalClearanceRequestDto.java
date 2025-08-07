package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 报告未出结关放行模型入参
 */
@Data
public class FinalClearanceRequestDto extends ModelHomeDto {

    /**
     * 派单科室
     */
    private String assignDeptName;

    /**
     * 派单人
     */
    private String assignPerson;

    /**
     * 送检样品
     */
    private String genralName;

    /**
     * 时间差
     */
    private Integer timeDiff;


}