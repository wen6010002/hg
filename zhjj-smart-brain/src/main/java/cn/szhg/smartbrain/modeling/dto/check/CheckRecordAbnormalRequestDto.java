package cn.szhg.smartbrain.modeling.dto.check;

import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class CheckRecordAbnormalRequestDto extends ModelHomeDto {

    /** 查验科室*/
    private String deptName;

    /** 查验人员1 */
    private String chkPerson;

}
