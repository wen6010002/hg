package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.VirtualVo;
import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.CheckFocusEntity;
import cn.szhg.smartbrain.modeling.entity.check.ModifyDistributionFocusEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.*;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckFocusMapper;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModifyDistributionFocusMapper;
import cn.szhg.smartbrain.modeling.service.ModifyDistributionFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
import cn.szhg.api.smartbrain.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.check.overview.CheckInsApprovalVo;
import cn.szhg.api.smartbrain.vo.check.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.check.overview.VirtualLocalVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.groupAndApprovalCount;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyName;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.*;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.processDuplicatesAndSetOnlyKey;


@Service
@Slf4j
@RequiredArgsConstructor
public class ModifyDistributionFocusServiceImpl implements ModifyDistributionFocusService {

    private final ModifyDistributionFocusMapper modifyDistributionFocusMapper;
    private final CheckFocusMapper checkFocusMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<ModifyDistributionFocusVo> queryModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(modifyDistributionFocusRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return modifyDistributionFocusMapper.selectModifyDistributionFocusOther(page,modifyDistributionFocusRequestDto,activeList,customsCodeList);
        }else {
            return modifyDistributionFocusMapper.selectModifyDistributionFocus(page,modifyDistributionFocusRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getModifyDistributionFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(modifyDistributionFocusMapper.selectCount(
                    new LambdaQueryWrapper<ModifyDistributionFocusEntity>()
                            .eq(ModifyDistributionFocusEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(modifyDistributionFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createModifyEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        ModifyDistributionFocusEntity modifyDistributionFocusEntity = modifyDistributionFocusMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(modifyDistributionFocusEntity.getCustomsCode(),modifyDistributionFocusEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(modifyDistributionFocusEntity.getIEFlag());
        allCluesEntityNew.setEntityName(modifyDistributionFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(modifyDistributionFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setAscription(modifyDistributionFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(modifyDistributionFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(modifyDistributionFocusEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectModifyDistributionFocusDetail(checkDetailRequestDto);
    }

    @Override
    public List<VirtualLocalVo> queryModifyDistributionFocusVirtual(CheckDetailRequestDto checkDetailRequestDto) {
        if (CustomsConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityType())) {
            return checkFocusMapper.queryVirtualLocal(checkDetailRequestDto.getEntityName());
        } else {
            VirtualVo virtualVos = checkFacadeService.selectVirtualDate(checkDetailRequestDto);
            return checkFocusMapper.queryVirtual(virtualVos.getSource());
        }
    }

    @Override
    public CheckSplashedVo queryModifyDistributionFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (CollUtil.isNotEmpty(checkDetailResponseVoLists)){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);

            List<CheckDetailResponseVo> checkDetailResponseEntry = new ArrayList<>(checkDetailResponseVoList);

            /* 当人员类型是审批科长*/
            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
                processDuplicatesAndSetChief(checkDetailRequestDto, checkDetailResponseVoList);
                /* 按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setOnlyPerson(vo.getChief());
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /* 按照报关号进行去重*/
                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseEntry);
                /* 按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : uniqueEntryList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /* 封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;

            }
            /* 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);

                List<CheckDetailResponseVo> checkDetailResponseCheckPersonEntry = new ArrayList<>(checkDetailResponseDuplicates);

                processDuplicatesAndSetCheckPerson(checkDetailRequestDto, checkDetailResponseDuplicates);

                /* 按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /* 按照报关号进行去重*/
                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntryCheckPerson(checkDetailResponseCheckPersonEntry);
                /* 按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : uniqueEntryList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /* 封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;
            }
        }else {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }
    }

    @Override
    public CheckCustomInformationVo queryModifyDistributionFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (CollUtil.isNotEmpty(checkDetailResponseVoLists)) {
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
            /* 按照报关单号进行去重*/
            List<CheckDetailResponseVo> uniqueList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseVoList);

            Map<String, String> statisticsResult = StatisticsInformationUtils.countUniqueValues(uniqueList);

            return new CheckCustomInformationVo(statisticsResult, uniqueList.size());
        } else {
            log.info("查询数据为空！");
            return new CheckCustomInformationVo();
        }
    }

    @Override
    public List<CheckInsApprovalVo> queryModifyDistributionFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        /* 筛选当前企业*/
        List<CheckDetailResponseVo> checkDetailResponseVoList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto);
        if (CollUtil.isNotEmpty(checkDetailResponseVoList)){
            /* 筛选全部企业*/
            checkDetailRequestDto.setEntityName("");
            List<CheckDetailResponseVo> checkDetailAllResponseVoList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto);
            /* 当人员类型是审批科长*/
            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = new ArrayList<>(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = new ArrayList<>(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);
                /* 统一分组单位*/
                for (CheckDetailResponseVo vo : checkDetailResponseDuplicates) {
                    vo.setOnlyPerson(vo.getChief());
                }
                for (CheckDetailResponseVo vo : checkDetailAllResponseVoList) {
                    vo.setOnlyPerson(vo.getChief());
                }
                /* 统计当前企业的数据*/
                Map<String, CheckInsApprovalVo> statisticsMap = groupAndApprovalCount(checkDetailResponseDuplicates);
                /* 统计全部企业的数据*/
                Map<String, CheckInsApprovalVo> allStatisticsMap = groupAndApprovalCount(checkDetailAllResponseDuplicates);

                /* 将统计结果合并到一个列表中*/
                List<CheckInsApprovalVo> result = new ArrayList<>();
                for (String key : statisticsMap.keySet()) {
                    CheckInsApprovalVo vo = statisticsMap.get(key);
                    CheckInsApprovalVo allVo = allStatisticsMap.get(key);

                    vo.setCheckAllCount(allVo.getCheckCount());
                    vo.setAllRatio(allVo.getRatio());
                    vo.setProportionDifference(vo.getRatio() - allVo.getRatio());
                    result.add(vo);
                }

                return result;
            }
            /* 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = splitAndAddOnlyName(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);

                /* 统计当前企业的数据*/
                Map<String, CheckInsApprovalVo> statisticsMap = groupAndApprovalCount(checkDetailResponseDuplicates);
                /* 统计全部企业的数据*/
                Map<String, CheckInsApprovalVo> allStatisticsMap = groupAndApprovalCount(checkDetailAllResponseDuplicates);

                /* 将统计结果合并到一个列表中*/
                List<CheckInsApprovalVo> result = new ArrayList<>();
                for (String key : statisticsMap.keySet()) {
                    CheckInsApprovalVo vo = statisticsMap.get(key);
                    CheckInsApprovalVo allVo = allStatisticsMap.get(key);

                    vo.setCheckAllCount(allVo.getCheckCount());
                    vo.setAllRatio(allVo.getRatio());
                    vo.setProportionDifference(vo.getRatio() - allVo.getRatio());

                    result.add(vo);
                }

                return result;
            }
        }else {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }
    }

    @Override
    public CheckDetailRequestDto getModifyOverviewRequest(String id,String modelCode) {
        CheckFocusEntity checkFocusEntity = checkFocusMapper.selectById(id);
        CheckDetailRequestDto dto = new CheckDetailRequestDto();
        dto.setEntityName(checkFocusEntity.getRegulatoryObjectName());
        dto.setEntityType(checkFocusEntity.getRegulatoryObjectType());
        dto.setFlag(checkFocusEntity.getIEFlag());
        dto.setPersonName(checkFocusEntity.getSupervisoryObjectName());
        dto.setPersonType(checkFocusEntity.getSupervisoryObjectType());
        dto.setStartTime(checkFocusEntity.getStartTime());
        dto.setEndTime(checkFocusEntity.getEndTime());
        dto.setCustomsCode(checkFocusEntity.getCustomsCode());
        dto.setTrafMode(checkFocusEntity.getTrafModeCn());
        dto.setDeptName(checkFocusEntity.getAssignDeptName());
        dto.setModelCode(modelCode);
        return dto;
    }
}
