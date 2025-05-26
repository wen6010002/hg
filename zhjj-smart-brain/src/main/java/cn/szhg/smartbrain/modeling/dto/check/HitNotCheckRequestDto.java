package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class HitNotCheckRequestDto extends ModelHomeDto {

    /** 查验任务单号 */
    private String inspectionRecordNo;

}

