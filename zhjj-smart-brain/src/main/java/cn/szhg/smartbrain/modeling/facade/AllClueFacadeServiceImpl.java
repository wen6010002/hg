package cn.szhg.smartbrain.modeling.facade;

import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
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
import cn.szhg.smartbrain.modeling.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 线索模块门面实现
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
@Slf4j
public class AllClueFacadeServiceImpl implements AllClueFacadeService {

    private final AllClueService allClueService;
    private final CheckFocusService checkFocusService;
    private final ModifyDistributionFocusService modifyDistributionFocusService;
    private final DrivewayFocusService drivewayFocusService;
    private final GoodsHandleService goodsHandleService;
    private final MachineRevertService machineRevertService;
    private final ImageFocusService imageFocusService;
    private final MachineReleaseContinuouslyService machineReleaseContinuouslyService;
    private final MailCrossBorderFocusService mailCrossBorderFocusService;
    private final CrossBorderFocusService crossBorderFocusService;
    private final CrossPrescriptionService crossPrescriptionService;
    private final DisclosureWorkService disclosureWorkService;

    @Override
    public SingleResponse<Integer> getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition) {
        return SingleResponse.of(allClueService.getAbnormalClueSumByTableName(tableName, customCode, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getCountClueByStatus(String customCode, String status, TimeCondition timeCondition) {
        return SingleResponse.of(allClueService.getCountClueByStatus(customCode, status, timeCondition));
    }

    @Override
    public MultiResponse<AllClueInfo> getCustomClueList(TraceRequest request) {
        return MultiResponse.of(allClueService.getCustomClueList(request));
    }

    @Override
    public SingleResponse<AbnormalCluesVo> getAbnormalClueSumByCustoms(String customCode) {
        return SingleResponse.of(allClueService.getAbnormalClueSumByCustoms(customCode));
    }

    @Override
    public SingleResponse<CheckFocusDataVO> getCheckFocusOverview(String id, String modelCode) {
        return SingleResponse.of(checkFocusService.getCheckOverview(id,modelCode));
    }

    @Override
    public SingleResponse<CheckFocusDataVO> getModifyFocusOverview(String id, String modelCode) {
        return SingleResponse.of(modifyDistributionFocusService.getModifyOverview(id,modelCode));
    }

    @Override
    public SingleResponse<ImageDataVO> getImageFocusOverview(String id, String modelCode) {
        return SingleResponse.of(imageFocusService.getImageOverview(id,modelCode));
    }

    @Override
    public SingleResponse<ImageDataVO> getMaReleaseOverview(String id, String modelCode) {
        return SingleResponse.of(machineReleaseContinuouslyService.getMaReOverview(id,modelCode));
    }

    @Override
    public MultiResponse<MachineRevertDetailVo> getMachineRevertDetail(String id, String modelCode) {
        return MultiResponse.of(machineRevertService.queryMachineRevertDetail(id));
    }

    @Override
    public SingleResponse<TravelDataVO> getDriveFocusDataOverview(String id, String modelCode) {
        return SingleResponse.of(drivewayFocusService.getDriveFocusOverview(id,modelCode));
    }

    @Override
    public MultiResponse<GoodsHandleDetailEntity> getGoodsHandleDataOverview(String id, String modelCode) {
        return MultiResponse.of(goodsHandleService.getGoodsHandleOverview(id));
    }

    @Override
    public SingleResponse<MailDataVO> getMailFocusOverview(String id, String modelCode) {
        return SingleResponse.of(mailCrossBorderFocusService.getMailOverview(id,modelCode));
    }

    @Override
    public PageResponse<CrossPrescriptionDetailResponseVo> getCrossPrescriptionModelOverview(String id, String modelCode) {
        return crossPrescriptionService.getCrossModelOverview(id);
    }

    @Override
    public SingleResponse<DisclosureWorkDetailVo> getDisclosureDataOverview(String id, String modelCode) {
        return SingleResponse.of(disclosureWorkService.getDisclosureOverview(id));
    }

    @Override
    public SingleResponse<CrossCheckSplashedVo> getBorderFocusOverview(String id, String modelCode) {
        return SingleResponse.of(crossBorderFocusService.getBorderOverview(id));
    }

}