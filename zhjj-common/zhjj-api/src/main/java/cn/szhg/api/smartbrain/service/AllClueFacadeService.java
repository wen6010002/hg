package cn.szhg.api.smartbrain.service;

import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.api.smartbrain.vo.DisclosureWorkDetailVo;
import cn.szhg.api.smartbrain.vo.MachineRevertDetailVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.api.smartbrain.vo.executiveTrace.MailDataVO;
import cn.szhg.api.smartbrain.vo.executiveTrace.TravelDataVO;
import cn.szhg.api.smartbrain.vo.overview.CrossCheckSplashedVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * 线索模块门面接口
 */
public interface AllClueFacadeService {

    /**
     * 根据表名统计异常数据数量
     */
    SingleResponse<Integer> getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition);

    /**
     * 根据状态统计all_clue数据
     */
    SingleResponse<Integer> getCountClueByStatus(String customCode, String status, TimeCondition timeCondition);

    /**
     * 获取all_clue列表
     */
    MultiResponse<AllClueInfo> getCustomClueList(TraceRequest request);

    /**
     * 给画像大屏提供疑似异常线索数量
     */
    SingleResponse<AbnormalCluesVo> getAbnormalClueSumByCustoms(String customCode);

    /**
     * 查验集中度总览页面
     */
    SingleResponse<CheckFocusDataVO> getCheckFocusOverview(String id, String modelCode);

    /**
     * 查验改派集中度总览页面
     */
    SingleResponse<CheckFocusDataVO> getModifyFocusOverview(String id, String modelCode);


    /**
     * 审像集中度总览页面
     */
    SingleResponse<ImageDataVO> getImageFocusOverview(String id, String modelCode);

    /**
     * 机检连续直放总览页面
     */
    SingleResponse<ImageDataVO> getMaReleaseOverview(String id, String modelCode);

    /**
     * 审像退改总览页面
     */
    MultiResponse<MachineRevertDetailVo> getMachineRevertDetail(String id, String modelCode);

    /**
     * 车道集中总览页面
     */
    SingleResponse<TravelDataVO> getDriveFocusDataOverview(String id, String modelCode);

    /**
     * 物品处置总览页面
     */
    MultiResponse<GoodsHandleDetailEntity> getGoodsHandleDataOverview(String id, String modelCode);

    /**
     * 邮件集中度总览页面
     */
    SingleResponse<MailDataVO> getMailFocusOverview(String id, String modelCode);

    /**
     * 主动披露稽查总览页面
     */
    SingleResponse<DisclosureWorkDetailVo> getDisclosureDataOverview(String id, String modelCode);


    /**
     * 电商查验集中度总览页面
     */
    SingleResponse<CrossCheckSplashedVo> getBorderFocusOverview(String id, String modelCode);

    /**
     * 电商查验时效总览页面
     */
   PageResponse<CrossPrescriptionDetailResponseVo> getCrossPrescriptionModelOverview(String id, String modelCode);

}