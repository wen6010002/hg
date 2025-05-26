package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;



@Data
public class TerritorialTimeRequestDto extends ModelHomeDto {

    /** 查验科室 */
    private String checkDeptName;

    /** 查验处理时长 */
    private Integer checkProcessTime;

}


