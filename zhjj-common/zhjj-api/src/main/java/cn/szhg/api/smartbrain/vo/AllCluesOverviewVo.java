package cn.szhg.api.smartbrain.vo;


import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.api.smartbrain.vo.overview.*;
import cn.szhg.base.response.PageResponse;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 辅助画像-返回各个模型三级总览页面数据
 * */

@Data
public class AllCluesOverviewVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /** 虚拟实体数据 */
    private List<VirtualLocalVo> virtualLocalVos;

    /** 查验审批统计 */
    private List<CheckStatisticsVo> checkStatisticsVos;

    /** 货运散点 */
    private CheckSplashedVo checkSplashedVo;

    /** 旅检散点 */
    private TravelSplashedVo travelSplashedVo;

    /** 旅检进出境情况 */
    private List<TravelPassOutVo> travelPassOutVos;

    /** 基础信息统计 */
    private CheckCustomInformationVo checkCustomInformationVo;

    /** 查验改派数据 */
    private CheckReassignmentVo checkReassignmentVo;

    /** 查验审批分布数据 */
    private List<CheckInsApprovalVo>  checkInsApprovalVos;


    /** 机检直放查验审批分布数据 */
    private List<MachineReleaseStatisticsVo> machineReleaseStatisticsVos;

    /** 邮件查验审批分布数据 */
    private List<MailFocusStatisticsVo> mailFocusStatisticsVos;

    /** 邮件散点数据 */
    private MailCheckSplashedVo mailCheckSplashedVo;


    /** 电商集中度散点数据 */
    private CrossCheckSplashedVo crossCheckSplashedVo;


    /** 电商查验时效详情列表数据 */
    private PageResponse<CrossPrescriptionDetailResponseVo> crossPrescriptionDetailPage;

    /** 审像退改详情列表数据 */
    private List<MachineRevertDetailVo> machineRevertDetailVos;


    /** 物品处置详情列表数据 */
    private List<GoodsHandleDetailEntity> goodsHandleDetailEntities;


    /** 主动披露详情列表数据 */
    private DisclosureWorkDetailVo disclosureWorkDetailVo;


}

