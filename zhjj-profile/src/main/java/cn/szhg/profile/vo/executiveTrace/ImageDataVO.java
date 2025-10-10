package cn.szhg.profile.vo.executiveTrace;

import cn.szhg.api.smartbrain.vo.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 关联大脑总览-审像数据
 */
@Data
public class ImageDataVO implements Serializable {

    /** 查验审批统计 */
    private List<CheckStatisticsVo> checkStatisticsVos;

    /** 货运散点 */
    private CheckSplashedVo checkSplashedVo;

    /** 基础信息统计 */
    private CheckCustomInformationVo checkCustomInformationVo;

}
