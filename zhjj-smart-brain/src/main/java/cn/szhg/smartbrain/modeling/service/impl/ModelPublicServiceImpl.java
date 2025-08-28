package cn.szhg.smartbrain.modeling.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.base.response.PageResponse;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.entity.constants.FieldConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelPublicMapper;
import cn.szhg.smartbrain.modeling.service.*;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class ModelPublicServiceImpl implements ModelPublicService {


    private final ModelPublicMapper modelPublicMapper;
    private final GoodsFollowDeptService goodsFollowDeptService;
    private final CheckFocusService checkFocusService;
    private final HitNotCheckService hitNotCheckService;
    private final ModifyDistributionFocusService modifyDistributionFocusService;
    private final CheckRecordAbnormalService checkRecordAbnormalService;
    private final FinalClearanceService finalClearanceService;
    private final TerritorialTimeService territorialTimeService;
    private final ControlDeleteOrderService controlDeleteOrderService;
    private final GoodsShiftService goodsShiftService;
    private final TravelDrivewayService travelDrivewayService;
    private final DrivewayFocusService drivewayFocusService;
    private final GoodsHandleService goodsHandleService;
    private final TravelHallService travelHallService;
    private final MachineRevertService machineRevertService;
    private final ImageFocusService imageFocusService;
    private final MachineReleaseContinuouslyService machineReleaseContinuouslyService;
    private final GoodDiffCodeService goodDiffCodeService;
    private final GoodDiffPriceService goodDiffPriceService;
    private final PassValidityService passValidityService;
    private final ImageExceptionOperateService imageExceptionOperateService;
    private final MailCrossBorderFocusService mailCrossBorderFocusService;
    private final CrossBorderFocusService crossBorderFocusService;
    private final CrossPrescriptionService crossPrescriptionService;
    private final DisclosureWorkService disclosureWorkService;
    private final CheckExceptionOperateService checkExceptionOperateService;
    private final BenchmarkingRiskService benchmarkingRiskService;
    private final UnpackingRiskAnalysisService unpackingRiskAnalysisService;
    private final PriceDeviationRiskService priceDeviationRiskService;
    private final RatingAnomalyService ratingAnomalyService;
    private final ProhibitedRestrictedGoodsService prohibitedRestrictedGoodsService;
    private final LaboratoryDetectionService laboratoryDetectionService;
    private final ExportControlCheckService exportControlCheckService;
    private final LicenceSupervisionService licenceSupervisionService;
    private final CheckFacadeService checkFacadeService;
    @Override
    public List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto) {
        return modelPublicMapper.getHistoryResult(operateRecordRequestDto);
    }

    @Override
    public Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto) {
        /* 获取当前登录用户信息*/
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        HandlingCluesRequestDto handlingCluesRequestNew = new HandlingCluesRequestDto();
        handlingCluesRequestNew.setHandlePerson(user.getUsername()+ " " +user.getRealname());
        handlingCluesRequestNew.setModelFiled(handlingCluesRequestDto.getModelFiled());
        handlingCluesRequestNew.setCreateTime(handlingCluesRequestDto.getCreateTime());
        handlingCluesRequestNew.setModelCode(handlingCluesRequestDto.getModelCode());
        handlingCluesRequestNew.setResidentTeam(FieldConstants.getOperateMapping(handlingCluesRequestDto.getCustomsCode()));
        handlingCluesRequestNew.setStatus(handlingCluesRequestDto.getStatus());
        handlingCluesRequestNew.setOperateReason(handlingCluesRequestDto.getOperateReason());
        handlingCluesRequestNew.setProblemId(handlingCluesRequestDto.getProblemId());
        handlingCluesRequestNew.setHandleTime(LocalDateTime.now());
        handlingCluesRequestNew.setUuid(UUID.randomUUID().toString().replace("-", ""));

        /* 更新线索状态*/
        try{
             modelPublicMapper.updateClue(handlingCluesRequestNew);
        }catch (Exception e){
            log.error("线索更新失败：{}", e.getMessage());
            throw new RuntimeException("线索更新失败:"+e.getMessage());
        }

        /*添加处理记录*/
        try{
            modelPublicMapper.addClue(handlingCluesRequestNew);
        }catch (Exception e){
            log.error("添加处理记录失败：{}", e.getMessage());
            throw new RuntimeException("添加处理记录失败："+e.getMessage());
        }

        /*添加到总处理记录*/
        try{
            AllCluesEntity allCluesEntityNew = createModelEntity(handlingCluesRequestDto.getModelCode(),
                    handlingCluesRequestDto.getProblemId(),handlingCluesRequestDto.getOperateReason(),
                    handlingCluesRequestNew.getHandleTime(),handlingCluesRequestNew.getHandlePerson());
            modelPublicMapper.addAllClue(allCluesEntityNew);
        }catch (Exception e){
            log.error("添加处理记录到总表失败：{}", e.getMessage());
            throw new RuntimeException("添加处理记录到总表失败:"+e.getMessage());
        }
        return Boolean.TRUE;
    }

    /**获取模型版本更新信息*/
    @Override
    public List<ModelVersionEntity> getModelVersion(String modelCode) {
        return modelPublicMapper.getModelVersion(modelCode);
    }


    /**获取模型原理信息及逻辑图地址*/
    @Override
    public List<ModelProcessVo> getModelProcess(String modelCode) {
        return modelPublicMapper.getModelProcess(modelCode);
    }


    /**获取模型参考指引信息*/
    @Override
    public List<ModelReferenceVo> getModelReference(String modelCode) {
        return modelPublicMapper.getModelReference(modelCode);
    }


    /**
     * 线索撤回
     * 判断线索处理最新的操作人和当前人是否相同（system除外）
     */
    @Override
    public Boolean withdrawClue(OperateRecordRequestDto operateRecordRequestDto) {
        String operator = modelPublicMapper.selectRecentOperator(operateRecordRequestDto);
        /* 获取当前登录用户信息*/
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String currentUser = user.getUsername()+ " " +user.getRealname();
        log.info("当前操作人:"+currentUser);
        log.info("线索最新操作人:"+operator);
        if (operator.equals("system") || currentUser.equals(operator)) {
            try {
                HandlingCluesRequestDto withDrawNew = new HandlingCluesRequestDto();
                withDrawNew.setHandlePerson(currentUser);
                withDrawNew.setModelCode(operateRecordRequestDto.getModelCode());
                withDrawNew.setStatus(HandelStatus.WITHDRAW.getCode());
                withDrawNew.setProblemId(operateRecordRequestDto.getProblemId());
                withDrawNew.setHandleTime(LocalDateTime.now());
                withDrawNew.setUuid(UUID.randomUUID().toString().replace("-", ""));

                modelPublicMapper.addClue(withDrawNew);

                modelPublicMapper.updateClue(withDrawNew);

                return Boolean.TRUE;
            } catch (Exception e) {
                log.error("线索撤回失败：{}", e.getMessage());
                throw new RuntimeException("线索撤回失败：" + e.getMessage());
            }
        }

        return Boolean.FALSE;
    }


    /**
     * 查验流程日志
     */
    @Override
    public PageResponse<CheckDetailWorkFlowVo> queryWorkflowDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailWorkflow(checkDetailRequestDto);
    }

    /**
     * 申报商品信息
     */
    @Override
    public PageResponse<CheckDetailGoodsVo> queryGoodsDetail(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailGoods(PageResponse,checkDetailRequestDto);
    }

    /**
     * 实验室报告信息
     */
    @Override
    public PageResponse<CheckDetailLabVo> queryLabDetail(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailLab(PageResponse,checkDetailRequestDto);
    }


    @Override
    public PageResponse<CheckDetailEntryWorkFlowVo> queryEntryWorkflowDetail(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailEntryWorkflow(PageResponse,checkDetailRequestDto);
    }

    /**
     * 报关单表头
     */
    @Override
    public List<CheckDetailResponseVo> getDeclarationHead(CheckSplashedRequestDto checkRequestDto) {
        return checkFacadeService.selectDeclarationHead(checkRequestDto);
    }

    /**
     * 报关单表体
     */
    @Override
    public PageResponse<CheckDetailResponseVo> getDeclarationBody(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDeclarationBody(PageResponse,checkDetailRequestDto);
    }

    /**
     * 报关单流程
     */
    @Override
    public PageResponse<CheckSplashedFlowVo> getWorkFlow(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto) {
        return  checkFacadeService.selectWorkFlow(PageResponse,checkDetailRequestDto);
    }

    /**
     * 布控基本情况表
     */
    @Override
    public PageResponse<CheckDetailResponseVo> getDeclarationInstr(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDeclarationInstr(PageResponse,checkDetailRequestDto);
    }

    /**
     * 查验记录单表头
     */
    @Override
    public PageResponse<CheckDetailResponseVo> getDeclarationExam(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDeclarationExam(PageResponse,checkDetailRequestDto);
    }

    /**
     * 改派单记录
     */
    @Override
    public List<CheckDetailResponseVo> getChangPending(CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectChangPending(checkDetailRequestDto);
    }

    /**
     * 获取不同模型的具体实体，添加到总记录表中
     */
    private AllCluesEntity createModelEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        try {
            return switch (modelCode) {
                case "GoodsFollowDept" ->
                        goodsFollowDeptService.createGoodsEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ManFocus" ->
                        checkFocusService.createCheckEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "HitNotCheck" ->
                        hitNotCheckService.createHitEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ModifyDistributionFocus" ->
                        modifyDistributionFocusService.createModifyEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "CheckRecordAbnormal" ->
                        checkRecordAbnormalService.createCheckRaEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "FinalClearance" ->
                        finalClearanceService.createFinalEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "TerritorialTime" ->
                        territorialTimeService.createTerritorEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ControlDeleteOrder" ->
                        controlDeleteOrderService.createConDelEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "GoodsShiftClue" ->
                        goodsShiftService.createShiftEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "TravelDriveway" ->
                        travelDrivewayService.createDrivewayEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "DrivewayFocus" ->
                        drivewayFocusService.createDriveFocusEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "GoodsHandle" ->
                        goodsHandleService.createGoodsHandleEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "TravelHall" ->
                        travelHallService.createHallEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "MachineUpdate" ->
                        machineRevertService.createMaupEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ImageFocus" ->
                        imageFocusService.createImageEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "MachineReleaseContinuously" ->
                        machineReleaseContinuouslyService.createMaReEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "GoodDiffCode" ->
                        goodDiffCodeService.createGoodsCodeEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "GoodDiffPrice" ->
                        goodDiffPriceService.createGoodsPriceEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "PassAnalysis" ->
                        passValidityService.createPaAnaEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ImageExceptionOperate" ->
                        imageExceptionOperateService.createImageExceptionEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "MailCrossBorderFocus" ->
                        mailCrossBorderFocusService.createMailEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "CrossBorderFocus" ->
                        crossBorderFocusService.createBorderEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "CrossPrescription" ->
                        crossPrescriptionService.createPrescriptionEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "DisclosureWork" ->
                        disclosureWorkService.createDisclosureEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "CheckExceptionOperate" ->
                        checkExceptionOperateService.createExceptionEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "BenchmarkingRisk" ->
                        benchmarkingRiskService.createBencharEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "UnpackingRiskAnalysis" ->
                        unpackingRiskAnalysisService.createUnpackEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "PriceDeviationRisk" ->
                        priceDeviationRiskService.createPriceDeviaEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "RatingAnomaly" ->
                        ratingAnomalyService.createRatingEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ProhibitedRestrictedGoods" ->
                        prohibitedRestrictedGoodsService.createProhibGoodsEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "LaboratoryDetection" ->
                        laboratoryDetectionService.createLabDeteEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "ExportControlCheck" ->
                        exportControlCheckService.createExportCheckEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                case "LicenceSupervision" ->
                        licenceSupervisionService.createLicenceSupervisionEntity(modelCode, problemId, operateReason, handleTime, handlePerson);
                default -> {
                    log.error("未知的模型代码：{}", modelCode);
                    throw new RuntimeException("未知的模型代码：" + modelCode);
                }
            };
        }catch (Exception e) {
            log.error("添加总记录表失败：{}", e.getMessage());
            throw new RuntimeException("添加总记录表失败：" + e.getMessage());
        }
    }
}
