package cn.szhg.smartbrain.modeling.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelPublicMapper;
import cn.szhg.smartbrain.modeling.service.*;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class ModelPublicServiceImpl implements ModelPublicService {


    @Autowired
    private ModelPublicMapper modelPublicMapper;

    @Autowired
    private GoodsFollowDeptService goodsFollowDeptService;

    @Autowired
    private CheckFocusService checkFocusService;

    @Autowired
    private HitNotCheckService hitNotCheckService;

    @Autowired
    private ModifyDistributionFocusService modifyDistributionFocusService;

    @Autowired
    private CheckRecordAbnormalService checkRecordAbnormalService;

    @Autowired
    private FinalClearanceService finalClearanceService;

    @Autowired
    private TerritorialTimeService territorialTimeService;

    @Autowired
    private ControlDeleteOrderService controlDeleteOrderService;

    @Autowired
    private GoodsShiftService goodsShiftService;

    @Autowired
    private TravelDrivewayService travelDrivewayService;

    @Autowired
    private DrivewayFocusService drivewayFocusService;

    @Autowired
    private GoodsHandleService goodsHandleService;

    @Autowired
    private TravelHallService travelHallService;

    @Autowired
    private MachineRevertService machineRevertService;

    @Autowired
    private ImageFocusService imageFocusService;

    @Autowired
    private MachineReleaseContinuouslyService machineReleaseContinuouslyService;

    @Autowired
    private GoodDiffCodeService goodDiffCodeService;

    @Autowired
    private GoodDiffPriceService goodDiffPriceService;

    @Autowired
    private PassValidityService passValidityService;

    @Autowired
    private ImageExceptionOperateService imageExceptionOperateService;

    @Autowired
    private MailCrossBorderFocusService mailCrossBorderFocusService;

    @Autowired
    private CrossBorderFocusService crossBorderFocusService;

    @Autowired
    private CrossPrescriptionService crossPrescriptionService;

    @Autowired
    private DisclosureWorkService disclosureWorkService;

    @Autowired
    private CheckExceptionOperateService checkExceptionOperateService;

    @Autowired
    private BenchmarkingRiskService benchmarkingRiskService;

    @Autowired
    private UnpackingRiskAnalysisService unpackingRiskAnalysisService;

    @Autowired
    private PriceDeviationRiskService priceDeviationRiskService;

    @Autowired
    private RatingAnomalyService ratingAnomalyService;

    @Autowired
    private ProhibitedRestrictedGoodsService prohibitedRestrictedGoodsService;

    @Autowired
    private LaboratoryDetectionService laboratoryDetectionService;

    @Autowired
    private ExportControlCheckService exportControlCheckService;

    @Autowired
    private CheckFacadeService checkFacadeService;
    @Override
    public List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto) {
        return modelPublicMapper.getHistoryResult(operateRecordRequestDto);
    }

    @Override
    public Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto) {
        /** 获取当前登录用户信息*/
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        HandlingCluesRequestDto handlingCluesRequestNew = new HandlingCluesRequestDto();
        handlingCluesRequestNew.setHandlePerson(user.getUsername()+ " " +user.getRealname());
        handlingCluesRequestNew.setModelCode(handlingCluesRequestDto.getModelCode());
        handlingCluesRequestNew.setStatus(handlingCluesRequestDto.getStatus());
        handlingCluesRequestNew.setOperateReason(handlingCluesRequestDto.getOperateReason());
        handlingCluesRequestNew.setProblemId(handlingCluesRequestDto.getProblemId());
        handlingCluesRequestNew.setHandleTime(LocalDateTime.now());
        handlingCluesRequestNew.setUuid(UUID.randomUUID().toString().replace("-", ""));

        /**
         * 更新线索状态
         */
        try{
             modelPublicMapper.updateClue(handlingCluesRequestNew);
        }catch (Exception e){
            log.error("线索更新失败：{}", e.getMessage());
            throw new RuntimeException("线索更新失败:"+e.getMessage());
        }

        /**
         * 添加处理记录
         */
        try{
            modelPublicMapper.addClue(handlingCluesRequestNew);
        }catch (Exception e){
            log.error("添加处理记录失败：{}", e.getMessage());
            throw new RuntimeException("添加处理记录失败："+e.getMessage());
        }

        /**
         * 添加到总处理记录
         */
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

    /**
     * 获取模型版本更新信息
     */
    @Override
    public List<ModelVersionEntity> getModelVersion(String modelCode) {
        return modelPublicMapper.getModelVersion(modelCode);
    }


    /**
     * 获取模型原理信息及逻辑图地址
     */
    @Override
    public List<ModelProcessVo> getModelProcess(String modelCode) {
        return modelPublicMapper.getModelProcess(modelCode);
    }


    /**
     * 获取模型参考指引信息
     */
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
        /** 获取当前登录用户信息*/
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
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckDetailWorkFlowVo> queryWorkflowDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailWorkflow(page,checkDetailRequestDto);
    }

    /**
     * 申报商品信息
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckDetailGoodsVo> queryGoodsDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailGoods(page,checkDetailRequestDto);
    }

    /**
     * 实验室报告信息
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckDetailLabVo> queryLabDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailLab(page,checkDetailRequestDto);
    }


    @Override
    public Page<CheckDetailEntryWorkFlowVo> queryEntryWorkflowDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDetailEntryWorkflow(page,checkDetailRequestDto);
    }

    /**
     * 报关单表头
     * @param checkRequestDto
     * @return
     */
    @Override
    public List<CheckDetailResponseVo> getDeclarationHead(CheckSplashedRequestDto checkRequestDto) {
        return checkFacadeService.selectDeclarationHead(checkRequestDto);
    }

    /**
     * 报关单表体
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckDetailResponseVo> getDeclarationBody(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDeclarationBody(page,checkDetailRequestDto);
    }

    /**
     * 报关单流程
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckSplashedFlowVo> getWorkFlow(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto) {
        return  checkFacadeService.selectWorkFlow(page,checkDetailRequestDto);
    }

    /**
     * 布控基本情况表
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckDetailResponseVo> getDeclarationInstr(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDeclarationInstr(page,checkDetailRequestDto);
    }

    /**
     * 查验记录单表头
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    @Override
    public Page<CheckDetailResponseVo> getDeclarationExam(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectDeclarationExam(page,checkDetailRequestDto);
    }

    /**
     * 改派单记录
     * @param checkDetailRequestDto
     * @return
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
            switch (modelCode) {
                case "GoodsFollowDept":
                    return goodsFollowDeptService.createGoodsEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ManFocus":
                    return checkFocusService.createCheckEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "HitNotCheck":
                    return hitNotCheckService.createHitEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ModifyDistributionFocus":
                    return modifyDistributionFocusService.createModifyEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "CheckRecordAbnormal":
                    return checkRecordAbnormalService.createCheckRaEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "FinalClearance":
                    return finalClearanceService.createFinalEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "TerritorialTime":
                    return territorialTimeService.createTerritorEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ControlDeleteOrder":
                    return controlDeleteOrderService.createConDelEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "GoodsShiftClue":
                    return goodsShiftService.createShiftEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "TravelDriveway":
                    return travelDrivewayService.createDrivewayEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "DrivewayFocus":
                    return drivewayFocusService.createDriveFocusEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "GoodsHandle":
                    return goodsHandleService.createGoodsHandleEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "TravelHall":
                    return travelHallService.createHallEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "MachineUpdate":
                    return machineRevertService.createMaupEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ImageFocus":
                    return imageFocusService.createImageEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "MachineReleaseContinuously":
                    return machineReleaseContinuouslyService.createMaReEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "GoodDiffCode":
                    return goodDiffCodeService.createGoodsCodeEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "GoodDiffPrice":
                    return goodDiffPriceService.createGoodsPriceEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "PassAnalysis":
                    return passValidityService.createPaAnaEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ImageExceptionOperate":
                    return imageExceptionOperateService.createImageExceptionEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "MailCrossBorderFocus":
                    return mailCrossBorderFocusService.createMailEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "CrossBorderFocus":
                    return crossBorderFocusService.createBorderEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "CrossPrescription":
                    return crossPrescriptionService.createPrescriptionEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "DisclosureWork":
                    return disclosureWorkService.createDisclosureEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "CheckExceptionOperate":
                    return checkExceptionOperateService.createExceptionEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "BenchmarkingRisk":
                    return benchmarkingRiskService.createBencharEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "UnpackingRiskAnalysis":
                    return unpackingRiskAnalysisService.createUnpackEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "PriceDeviationRisk":
                    return priceDeviationRiskService.createPriceDeviaEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "RatingAnomaly":
                    return ratingAnomalyService.createRatingEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ProhibitedRestrictedGoods":
                    return prohibitedRestrictedGoodsService.createProhibGoodsEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "LaboratoryDetection":
                    return laboratoryDetectionService.createLabDeteEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                case "ExportControlCheck":
                    return exportControlCheckService.createExportCheckEntity(modelCode,problemId,operateReason,handleTime,handlePerson);
                default:
                    log.error("未知的模型代码：{}", modelCode);
                    throw new RuntimeException("未知的模型代码：" + modelCode);
            }
        }catch (Exception e) {
            log.error("添加总记录表失败：{}", e.getMessage());
            throw new RuntimeException("添加总记录表失败：" + e.getMessage());
        }
    }
}
