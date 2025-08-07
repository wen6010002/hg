package cn.szhg.smartbrain.modeling.dto.image;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 机检连续直放模型入参
 */
@Data
public class MachineReleaseContinuouslyRequestDto extends ModelHomeDto {



    /** 问题主体 */
    private String entityName;


    /** 主体类型 */
    private String entityType;


    /** 关员名称 */
    private String personName;


    /** 连续天数*/
    private String diffDays;

}

