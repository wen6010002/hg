package cn.szhg.smartbrain.modeling.vo.check.overview;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 中控未查验模型列表
 */
@Data
public class HitNotCheckSplashedVo implements Serializable {

    /** 散点数据 */
    private List<CheckDetailResponseVo> details;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

}

