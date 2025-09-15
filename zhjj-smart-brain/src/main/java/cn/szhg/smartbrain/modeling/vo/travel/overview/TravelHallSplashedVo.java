package cn.szhg.smartbrain.modeling.vo.travel.overview;


import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 旅检大厅模型散点回参
 * */

@Data
public class TravelHallSplashedVo implements Serializable {

    /** 散点数据 */
    private List<SearchTrajectoryDetailVo> detailTimes;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

}

