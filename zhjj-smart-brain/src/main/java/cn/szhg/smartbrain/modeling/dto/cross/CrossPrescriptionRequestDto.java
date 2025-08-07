package cn.szhg.smartbrain.modeling.dto.cross;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 电商查验时效分析模型入参
 */
@Data
public class CrossPrescriptionRequestDto extends ModelHomeDto {

    /** 物流企业名称 */
    private String logisticsName;

    /** 查验人员 */
    private String checkPerson;

    /** 查验科室 */
    private String chkDeptName;


    /** 查验时长  */
    private Float examMinute;


}

