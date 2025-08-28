package cn.szhg.smartbrain.modeling.dto.check;

import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 查验记录异常模型入参
 */
@Data
public class CheckRecordAbnormalRequestDto extends ModelHomeDto {

    /** 查验科室*/
    private String deptName;

    /** 查验人员 */
    private String chkPerson;

}
