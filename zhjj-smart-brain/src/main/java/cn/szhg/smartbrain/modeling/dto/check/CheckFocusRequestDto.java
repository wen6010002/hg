package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;



@Data
public class CheckFocusRequestDto  extends ModelHomeDto {

    /** 派单科室 */
    private String assignDeptName;

    /** 监督主体*/
    private String personName;

    /** 监管主体*/
    private String entityName;


    /** 监管对象主体 */
    private String entityType;


    /** 集中度 */
    private String concentration;


    /** 风险类型*/
    private String riskType;


    /** 所属关区代码 */
    private String customsCode;

}

