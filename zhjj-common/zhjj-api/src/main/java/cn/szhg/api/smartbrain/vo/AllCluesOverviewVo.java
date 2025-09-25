package cn.szhg.api.smartbrain.vo;


import cn.szhg.api.smartbrain.vo.check.overview.*;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 辅助画像-返回各个模型三级总览页面数据
 * */

@Data
public class AllCluesOverviewVo implements Serializable {
    /** 关区代码 */
    private List<VirtualLocalVo> virtualLocalVos;

    /** 关区线索总数 */
    private List<CheckStatisticsVo> checkStatisticsVos;

    /** 关区已处理数 */
    private CheckSplashedVo checkSplashedVo;

    /** 关区未处理数 */
    private CheckCustomInformationVo checkCustomInformationVo;

    /** 关区已处理数 */
    private CheckReassignmentVo checkReassignmentVo;

    /** 关区未处理数 */
    private List<CheckInsApprovalVo>  checkInsApprovalVos;


}

