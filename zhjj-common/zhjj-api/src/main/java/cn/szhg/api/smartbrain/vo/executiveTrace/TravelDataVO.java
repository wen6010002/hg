package cn.szhg.api.smartbrain.vo.executiveTrace;

import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import cn.szhg.api.smartbrain.vo.overview.TravelSplashedVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 关联大脑总览-车道集中度数据
 */
@Data
public class TravelDataVO implements Serializable {

    /** 旅检散点 */
    private TravelSplashedVo travelSplashedVo;

    /** 旅检进出境情况 */
    private List<TravelPassOutVo> travelPassOutVos;

    /** 查验审批统计 */
    private List<CheckStatisticsVo> checkStatisticsVos;

}
