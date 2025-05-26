package cn.szhg.smartbrain.modeling.dto.travel;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class GoodsHandleRequestDto extends ModelHomeDto {

    /** 科室*/
    private String deptName;

    /** 问题主体 */
    private String entityName;

    /** 查验人员 */
    private String checkPerson;

}

