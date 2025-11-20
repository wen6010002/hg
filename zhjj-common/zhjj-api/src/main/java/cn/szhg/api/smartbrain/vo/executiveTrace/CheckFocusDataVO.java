package cn.szhg.api.smartbrain.vo.executiveTrace;

import cn.szhg.api.smartbrain.vo.overview.*;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 关联大脑总览-查验集中度、改派集中度数据
 */
@Data
public class CheckFocusDataVO implements Serializable {

    /** 虚拟实体数据 */
    private List<VirtualLocalVo> virtualLocalVos;

    /** 查验审批统计 */
    private List<CheckStatisticsVo> checkStatisticsVos;

    /** 货运散点 */
    private CheckSplashedVo checkSplashedVo;

    /** 基础信息统计 */
    private CheckCustomInformationVo checkCustomInformationVo;

    /** 查验改派数据 */
    private CheckReassignmentVo checkReassignmentVo;

    /** 查验审批分布数据 */
    private List<CheckInsApprovalVo>  checkInsApprovalVos;
}
