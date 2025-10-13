package cn.szhg.api.smartbrain.vo.overview;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
/**
 * 货运查验模型散点回参
 *
 * @author jin*/

@Data
public class CheckSplashedVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /** 次数散点数据 */
    private List<CheckDetailResponseVo> detailTimes;

    /** 报关单散点数据 */
    private List<CheckDetailResponseVo> detailEntry;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

}

