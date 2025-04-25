package cn.szhg.smartbrain.modeling.dto.travel;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;


@Data
public class DrivewayFocusRequestDto extends ModelHomeDto {

    /** 旅检查验科室 */
    private String departmentName;

    /** 监督主体*/
    private String personName;

    /** 监管主体*/
    private String entityName;


    /** 集中度 */
    private String concentration;

    /** 风险类型*/
    private String riskType;


}

