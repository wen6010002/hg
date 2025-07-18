package cn.szhg.smartbrain.modeling.vo.cross.overview;


import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import lombok.Data;

import java.util.List;


/**
 * 跨境电商查验模型散点回参
 * */

@Data
public class CrossCheckSplashedVo {

    /** 散点数据 */
    private List<CrossFocusDetailResponseVo> detailTimes;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

}

