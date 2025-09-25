package cn.szhg.smartbrain.modeling.facade;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.api.smartbrain.vo.AllCluesOverviewVo;
import cn.szhg.base.response.MultiResponse;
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
    public MultiResponse<AllClueInfo> getCustomClueList(String customCode, TimeCondition timeCondition) {
        return MultiResponse.of(allClueService.getCustomClueList(customCode, timeCondition));
    }

    @Override
    public SingleResponse<AbnormalCluesVo> getAbnormalClueSumByCustoms(String customCode) {
        return SingleResponse.of(allClueService.getAbnormalClueSumByCustoms(customCode));
    }

    @Override
    public SingleResponse<AllCluesOverviewVo> getAllClueSumByCustoms(String id, String modelCode) {
        CheckDetailRequestDto checkDetailRequestDto = getModelOverviewRequest(id,modelCode);
        AllCluesOverviewVo allCluesOverviewVo = getModelOverview(modelCode,checkDetailRequestDto);
        return  SingleResponse.of(allCluesOverviewVo);
    }

    private AllCluesOverviewVo getModelOverview(String modelCode, CheckDetailRequestDto checkDetailRequestDto) {
        try {
            return switch (modelCode) {
                case "ManFocus" -> getCheckOverview(checkDetailRequestDto);
                case "ModifyDistributionFocus" ->
                        getModifyOverview(checkDetailRequestDto);
//                case "DrivewayFocus" ->
//                        drivewayFocusService.getDriveFocusOverview(id);
//                case "GoodsHandle" ->
//                        goodsHandleService.getGoodsHandleOverview(id);
//                case "MachineUpdate" ->
//                        machineRevertService.getMaupOverview(id);
//                case "ImageFocus" ->
//                        imageFocusService.getImageOverview(id);
//                case "MachineReleaseContinuously" ->
//                        machineReleaseContinuouslyService.getMaReOverview(id);
//                case "MailCrossBorderFocus" ->
//                        mailCrossBorderFocusService.getMailOverview(id);
//                case "CrossBorderFocus" ->
//                        crossBorderFocusService.getBorderOverview(id);
//                case "CrossPrescription" ->
//                        crossPrescriptionService.getPrescriptionOverview(id);
//                case "DisclosureWork" ->
//                        disclosureWorkService.getDisclosureOverview(id);
                default -> {
                    log.error("未知的模型代码：{}", modelCode);
                    throw new RuntimeException("未知的模型代码：" + modelCode);
                }
            };
        }catch (Exception e) {
            log.error("返回总览数据失败：{}", e.getMessage());
            throw new RuntimeException("返回总览数据失败：" + e.getMessage());
        }
    }
    /**
     * 获取查验改派集中度模型总览页
     */
    private AllCluesOverviewVo getModifyOverview(CheckDetailRequestDto checkDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setVirtualLocalVos(modifyDistributionFocusService.queryModifyDistributionFocusVirtual(checkDetailRequestDto));
        allCluesOverviewVo.setCheckSplashedVo(modifyDistributionFocusService.queryModifyDistributionFocusSplashed(checkDetailRequestDto));
        allCluesOverviewVo.setCheckCustomInformationVo(modifyDistributionFocusService.queryModifyDistributionFocusCustomInformation(checkDetailRequestDto));
        allCluesOverviewVo.setCheckInsApprovalVos(modifyDistributionFocusService.queryModifyDistributionFocusInsApproval(checkDetailRequestDto));
        return allCluesOverviewVo;
    }


    /**
     * 获取查验集中度模型总览页
     */
    private AllCluesOverviewVo getCheckOverview(CheckDetailRequestDto checkDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setVirtualLocalVos(checkFocusService.queryCheckFocusVirtual(checkDetailRequestDto));
        allCluesOverviewVo.setCheckStatisticsVos(checkFocusService.queryCheckStatistics(checkDetailRequestDto));
        allCluesOverviewVo.setCheckSplashedVo(checkFocusService.queryCheckFocusSplashed(checkDetailRequestDto));
        allCluesOverviewVo.setCheckCustomInformationVo(checkFocusService.queryCheckFocusCustomInformation(checkDetailRequestDto));
        allCluesOverviewVo.setCheckReassignmentVo(checkFocusService.queryReassignment(checkDetailRequestDto));
        allCluesOverviewVo.setCheckInsApprovalVos(checkFocusService.queryCheckFocusInsApproval(checkDetailRequestDto));
        return allCluesOverviewVo;
    }

    private CheckDetailRequestDto getModelOverviewRequest(String id, String modelCode) {
        try {
            return switch (modelCode) {
                case "ManFocus" -> checkFocusService.getCheckOverviewRequest(id,modelCode);
                case "ModifyDistributionFocus" ->
                        modifyDistributionFocusService.getModifyOverviewRequest(id,modelCode);
//                case "DrivewayFocus" ->
//                        drivewayFocusService.getDriveFocusOverview(id);
//                case "GoodsHandle" ->
//                        goodsHandleService.getGoodsHandleOverview(id);
//                case "MachineUpdate" ->
//                        machineRevertService.getMaupOverview(id);
//                case "ImageFocus" ->
//                        imageFocusService.getImageOverview(id);
//                case "MachineReleaseContinuously" ->
//                        machineReleaseContinuouslyService.getMaReOverview(id);
//                case "MailCrossBorderFocus" ->
//                        mailCrossBorderFocusService.getMailOverview(id);
//                case "CrossBorderFocus" ->
//                        crossBorderFocusService.getBorderOverview(id);
//                case "CrossPrescription" ->
//                        crossPrescriptionService.getPrescriptionOverview(id);
//                case "DisclosureWork" ->
//                        disclosureWorkService.getDisclosureOverview(id);
                default -> {
                    log.error("未知的模型代码：{}", modelCode);
                    throw new RuntimeException("未知的模型代码：" + modelCode);
                }
            };
        }catch (Exception e) {
            log.error("返回总览数据失败：{}", e.getMessage());
            throw new RuntimeException("返回总览数据失败：" + e.getMessage());
        }
    }

}