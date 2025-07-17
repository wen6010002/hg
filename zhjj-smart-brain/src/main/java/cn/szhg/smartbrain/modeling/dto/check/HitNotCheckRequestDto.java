package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 中控未查验模型入参
 */
@Data
public class HitNotCheckRequestDto extends ModelHomeDto {

    /** 查验任务单号 */
    private String inspectionRecordNo;

}

