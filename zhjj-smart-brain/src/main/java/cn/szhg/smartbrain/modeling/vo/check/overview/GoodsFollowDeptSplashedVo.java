package cn.szhg.smartbrain.modeling.vo.check.overview;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import lombok.Data;

import java.util.List;


@Data
public class GoodsFollowDeptSplashedVo {

    /** 散点数据 */
    private List<CheckDetailResponseVo> details;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

}

