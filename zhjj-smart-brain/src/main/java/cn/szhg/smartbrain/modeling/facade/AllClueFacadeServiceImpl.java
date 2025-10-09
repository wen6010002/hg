package cn.szhg.smartbrain.modeling.facade;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.api.smartbrain.vo.AllCluesOverviewVo;
import cn.szhg.api.smartbrain.vo.MachineRevertDetailVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.service.*;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    private Map<String, ModelHandler> modelHandlerMap;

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

    // 构造函数中初始化处理器映射
    @PostConstruct
    public void initializeClueOverviewService() {
        this.modelHandlerMap = initializeModelHandlers();
    }

    /**
     * 初始化模型处理器映射
     */
    private Map<String, ModelHandler> initializeModelHandlers() {
        Map<String, ModelHandler> handlers = new HashMap<>();

        // 货运模型处理器
        handlers.put("ManFocus", new CheckModelHandler());
        handlers.put("ModifyDistributionFocus", new CheckModelHandler());
        handlers.put("ImageFocus", new CheckModelHandler());
        handlers.put("MachineReleaseContinuously", new CheckModelHandler());
        handlers.put("MailCrossBorderFocus", new CheckModelHandler());

        // 旅检模型处理器
        handlers.put("DrivewayFocus", new TravelModelHandler());
        handlers.put("GoodsHandle", new TravelModelHandler());
        handlers.put("DisclosureWork", new TravelModelHandler());

        // 特殊模型处理器
        handlers.put("MachineUpdate", new MachineUpdateHandler());
        handlers.put("CrossPrescription", new CrossPrescriptionHandler());
        handlers.put("CrossBorderFocus", new CrossBorderFocusHandler());

        return handlers;
    }

    /**
     * 根据ID和模型代码获取线索总览
     */
    public SingleResponse<AllCluesOverviewVo> getAllClueByModelCode(String id, String modelCode) {
        // 参数校验
        validateInput(id, modelCode);

        try {
            ModelHandler handler = modelHandlerMap.get(modelCode);
            if (handler == null) {
                throw new RuntimeException("不支持的 modelCode: " + modelCode);
            }

            AllCluesOverviewVo result = handler.handle(id, modelCode);

            // 确保返回值不为null
            if (result == null) {
                throw new RuntimeException("未能生成 AllCluesOverviewVo 数据");
            }

            return SingleResponse.of(result);
        } catch (Exception e) {
            log.error("查询线索总览失败，id={}, modelCode={}", id, modelCode, e);
            throw new RuntimeException("查询失败：" + e.getMessage(), e);
        }
    }

    /**
     * 输入参数校验
     */
    private void validateInput(String id, String modelCode) {
        if (id == null || id.trim().isEmpty()) {
            throw new RuntimeException("ID 不能为空");
        }
        if (modelCode == null) {
            throw new RuntimeException("modelCode 不能为空");
        }
    }

    // 定义模型处理器接口
    private interface ModelHandler {
        AllCluesOverviewVo handle(String id, String modelCode);
    }

    // 货运模型处理器
    private class CheckModelHandler implements ModelHandler {

        public CheckModelHandler() {
        }

        @Override
        public AllCluesOverviewVo handle(String id, String modelCode) {
            CheckDetailRequestDto requestDto = getCheckModelOverviewRequest(id, modelCode);
            if( requestDto == null) {
                return null;
            }
            return getCheckModelOverview(modelCode, requestDto);
        }
    }

    // 旅检模型处理器
    private class TravelModelHandler implements ModelHandler {
        public TravelModelHandler() {}
        @Override
        public AllCluesOverviewVo handle(String id, String modelCode) {
            TravelDetailRequestDto requestDto = getTravelModelOverviewRequest(id, modelCode);
            return getTravelModelOverview(modelCode, requestDto);
        }
    }

    // 特殊模型处理器：MachineUpdate
    private class MachineUpdateHandler implements ModelHandler {
        @Override
        public AllCluesOverviewVo handle(String id, String modelCode) {
            List<MachineRevertDetailVo> machineRevertDetailVos = machineRevertService.queryMachineRevertDetail(id);
            AllCluesOverviewVo result = new AllCluesOverviewVo();
            result.setMachineRevertDetailVos(machineRevertDetailVos);
            return result;
        }
    }

    // 特殊模型处理器：CrossPrescription
    private class CrossPrescriptionHandler implements ModelHandler {
        @Override
        public AllCluesOverviewVo handle(String id, String modelCode) {
            CrossDetailRequestDto crossDetailRequestDto = crossPrescriptionService.getCrossModelOverviewRequest(id);
            return getCrossPreModelOverview(crossDetailRequestDto);
        }
    }

    // 特殊模型处理器：CrossBorderFocus
    private class CrossBorderFocusHandler implements ModelHandler {
        @Override
        public AllCluesOverviewVo handle(String id, String modelCode) {
            CrossDetailRequestDto crossDetailRequestDto = crossBorderFocusService.getBorderOverviewRequest(id);
            return getCrossBorderModelOverview(crossDetailRequestDto);
        }
    }

    /**
     * 获取货运模型总览页数据
     */
    private AllCluesOverviewVo getCheckModelOverview(String modelCode, CheckDetailRequestDto checkDetailRequestDto) {
        try {
            return switch (modelCode) {
                case "ManFocus" -> getCheckOverview(checkDetailRequestDto);
                case "ModifyDistributionFocus" -> getModifyOverview(checkDetailRequestDto);
                case "ImageFocus" -> getImageOverview(checkDetailRequestDto);
                case "MachineReleaseContinuously" -> getMaReOverview(checkDetailRequestDto);
                case "MailCrossBorderFocus" -> getMailOverview(checkDetailRequestDto);
                default -> {
                    log.error("未知的货运模型代码：{}", modelCode);
                    throw new RuntimeException("未知的货运模型代码：" + modelCode);
                }
            };
        } catch (Exception e) {
            log.error("返回货运总览数据失败：{}", e.getMessage(), e);
            throw new RuntimeException("返回货运总览数据失败：" + e.getMessage(), e);
        }
    }

    /**
     * 获取旅检监督模型总览页数据
     */
    private AllCluesOverviewVo getTravelModelOverview(String modelCode, TravelDetailRequestDto travelDetailRequestDto) {
        try {
            return switch (modelCode) {
                case "DrivewayFocus" -> getDriveFocusOverview(travelDetailRequestDto);
                case "GoodsHandle" -> getGoodsHandleOverview(travelDetailRequestDto);
                case "DisclosureWork" -> getDisclosureOverview(travelDetailRequestDto);
                default -> {
                    log.error("未知的旅检模型代码：{}", modelCode);
                    throw new RuntimeException("未知的旅检模型代码：" + modelCode);
                }
            };
        } catch (Exception e) {
            log.error("返回旅检总览数据失败：{}", e.getMessage(), e);
            throw new RuntimeException("返回旅检总览数据失败：" + e.getMessage(), e);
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
     * 获取审像集中度模型总览页
     */
    private AllCluesOverviewVo getImageOverview(CheckDetailRequestDto checkDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setCheckStatisticsVos(imageFocusService.queryImageFocusStatistics(checkDetailRequestDto));
        allCluesOverviewVo.setCheckSplashedVo(imageFocusService.queryImageFocusSplashed(checkDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取机检连续直放模型总览页数据
     */
    private AllCluesOverviewVo getMaReOverview(CheckDetailRequestDto checkDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setCheckCustomInformationVo(machineReleaseContinuouslyService.queryMacReleaseCustomInformation(checkDetailRequestDto));
        allCluesOverviewVo.setMachineReleaseStatisticsVos(machineReleaseContinuouslyService.queryMacReleaseStatistics(checkDetailRequestDto));
        allCluesOverviewVo.setCheckSplashedVo(machineReleaseContinuouslyService.queryMacReleaseSplashed(checkDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取查验集中度模型总览页
     */
    private AllCluesOverviewVo getCheckOverview(CheckDetailRequestDto checkDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        if (checkDetailRequestDto.getEntityType().contains(ParamsType.VIRTUAL.getCode())) {
            allCluesOverviewVo.setVirtualLocalVos(checkFocusService.queryCheckFocusVirtual(checkDetailRequestDto));
        }
        allCluesOverviewVo.setCheckStatisticsVos(checkFocusService.queryCheckStatistics(checkDetailRequestDto));
        allCluesOverviewVo.setCheckSplashedVo(checkFocusService.queryCheckFocusSplashed(checkDetailRequestDto));
        allCluesOverviewVo.setCheckCustomInformationVo(checkFocusService.queryCheckFocusCustomInformation(checkDetailRequestDto));
        allCluesOverviewVo.setCheckReassignmentVo(checkFocusService.queryReassignment(checkDetailRequestDto));
        allCluesOverviewVo.setCheckInsApprovalVos(checkFocusService.queryCheckFocusInsApproval(checkDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取邮件查验集中度模型总览页
     */
    private AllCluesOverviewVo getMailOverview(CheckDetailRequestDto checkDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setMailFocusStatisticsVos(mailCrossBorderFocusService.queryMailFocusStatistics(checkDetailRequestDto));
        allCluesOverviewVo.setMailCheckSplashedVo(mailCrossBorderFocusService.queryMailFocusSplashed(checkDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取电商查验集中度模型总览页数据
     */
    private AllCluesOverviewVo getCrossBorderModelOverview(CrossDetailRequestDto crossDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setCrossCheckSplashedVo(crossBorderFocusService.queryCrossBorderFocusSplashed(crossDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取电商查验时效模型总览页数据
     */
    private AllCluesOverviewVo getCrossPreModelOverview(CrossDetailRequestDto crossDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setCrossPrescriptionDetailPage(crossPrescriptionService.pageCrossPrescriptionDetail(crossDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取货运模型总览页所需参数
     */
    private CheckDetailRequestDto getCheckModelOverviewRequest(String id, String modelCode) {
        try {
            return switch (modelCode) {
                case "ManFocus" -> checkFocusService.getCheckOverviewRequest(id, modelCode);
                case "ModifyDistributionFocus" ->
                        modifyDistributionFocusService.getModifyOverviewRequest(id, modelCode);
                case "ImageFocus" -> imageFocusService.getImageOverviewRequest(id, modelCode);
                case "MachineReleaseContinuously" ->
                        machineReleaseContinuouslyService.getMaReOverviewRequest(id, modelCode);
                case "MailCrossBorderFocus" -> mailCrossBorderFocusService.getMailOverviewRequest(id, modelCode);
                default -> {
                    log.error("未知的货运模型代码：{}", modelCode);
                    throw new RuntimeException("未知的货运模型代码：" + modelCode);
                }
            };
        } catch (Exception e) {
            log.error("返回货运总览数据失败：{}", e.getMessage(), e);
            throw new RuntimeException("返回货运总览数据失败：" + e.getMessage(), e);
        }
    }

    /**
     * 获取物品处置模型总览页数据
     */
    private AllCluesOverviewVo getGoodsHandleOverview(TravelDetailRequestDto travelDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setGoodsHandleDetailEntities(goodsHandleService.queryGoodsHandleDetail(travelDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取主动披露模型总览页数据
     */
    private AllCluesOverviewVo getDisclosureOverview(TravelDetailRequestDto travelDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setDisclosureWorkDetailVo(disclosureWorkService.queryDisclosureWorkDetail(travelDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取车道集中模型总览页数据
     */
    private AllCluesOverviewVo getDriveFocusOverview(TravelDetailRequestDto travelDetailRequestDto) {
        AllCluesOverviewVo allCluesOverviewVo = new AllCluesOverviewVo();
        allCluesOverviewVo.setCheckStatisticsVos(drivewayFocusService.queryTravelStatistics(travelDetailRequestDto));
        allCluesOverviewVo.setTravelSplashedVo(drivewayFocusService.queryDrivewayFocusSplashed(travelDetailRequestDto));
        allCluesOverviewVo.setTravelPassOutVos(drivewayFocusService.queryDrivewayFocusPassOut(travelDetailRequestDto));
        return allCluesOverviewVo;
    }

    /**
     * 获取旅检监督模型总览页所需参数
     */
    private TravelDetailRequestDto getTravelModelOverviewRequest(String id, String modelCode) {
        try {
            return switch (modelCode) {
                case "DrivewayFocus" -> drivewayFocusService.getDriveFocusOverviewRequest(id, modelCode);
                case "GoodsHandle" -> goodsHandleService.getGoodsHandleOverviewRequest(id);
                case "DisclosureWork" -> disclosureWorkService.getDisclosureOverviewRequest(id);
                default -> {
                    log.error("未知的旅检模型代码：{}", modelCode);
                    throw new RuntimeException("未知的旅检模型代码：" + modelCode);
                }
            };
        } catch (Exception e) {
            log.error("返回旅检总览数据失败：{}", e.getMessage(), e);
            throw new RuntimeException("返回旅检总览数据失败：" + e.getMessage(), e);
        }
    }

}