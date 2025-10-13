package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.smartbrain.vo.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConsistencyInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.ConsistencyInspectionEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.*;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ConsistencyInspectionMapper;
import cn.szhg.smartbrain.modeling.service.ConsistencyInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConsistencyInspectionVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.groupAndCount;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyName;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.*;


@Service
@Slf4j
@RequiredArgsConstructor
public class ConsistencyInspectionServiceImpl implements ConsistencyInspectionService {

    private final ConsistencyInspectionMapper consistencyInspectionMapper;
    private final AnimalPlantFacadeService animalPlantFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<ConsistencyInspectionVo> queryConsistencyInspection(Page<ConsistencyInspectionRequestDto> page, ConsistencyInspectionRequestDto consistencyInspectionRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(consistencyInspectionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return consistencyInspectionMapper.queryConsistencyInspectionOther(page,consistencyInspectionRequestDto,activeList,customsCodeList);
        }else {
            return consistencyInspectionMapper.queryConsistencyInspection(page, consistencyInspectionRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getConsistencyInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(consistencyInspectionMapper.selectCount(
                    new LambdaQueryWrapper<ConsistencyInspectionEntity>()
                            .eq(ConsistencyInspectionEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(consistencyInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(consistencyInspectionMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        ConsistencyInspectionEntity ConsistencyInspectionEntity = consistencyInspectionMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(ConsistencyInspectionEntity.getCustomsCode(),ConsistencyInspectionEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(ConsistencyInspectionEntity.getEntityName());
        allCluesEntityNew.setEntityType(ConsistencyInspectionEntity.getEntityType());
        allCluesEntityNew.setAscription(ConsistencyInspectionEntity.getCheckDeptName()+" "+ConsistencyInspectionEntity.getSupervisoryObject());
        allCluesEntityNew.setStartTime(ConsistencyInspectionEntity.getStartTime());
        allCluesEntityNew.setEndTime(ConsistencyInspectionEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryConsistencyInspectionDetail(AnimalPlantDetailRequestDto animalPlantDetailRequestDto) {
        animalPlantDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(animalPlantDetailRequestDto.getEntityType()));
        return animalPlantFacadeService.selectConsistencyInspectionDetail(animalPlantDetailRequestDto).getDatas();
    }

    @Override
    public List<CheckStatisticsVo> queryConsistencyStatistics(AnimalPlantDetailRequestDto animalPlantDetailRequestDto) {
        // 设置实体类型映射
        animalPlantDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(animalPlantDetailRequestDto.getEntityType()));

        // 查询当前企业数据
        List<CheckDetailResponseVo> currentList = animalPlantFacadeService.selectConsistencyInspectionDetail(animalPlantDetailRequestDto).getDatas();
        if (CollUtil.isEmpty(currentList)) {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }

        // 查询全部企业数据
        animalPlantDetailRequestDto.setEntityName("");
        List<CheckDetailResponseVo> allList = animalPlantFacadeService.selectConsistencyInspectionDetail(animalPlantDetailRequestDto).getDatas();

        // 根据人员类型处理 onlyPerson（统一入口）
        List<CheckDetailResponseVo> processedCurrentList = processPersonField(animalPlantDetailRequestDto, new ArrayList<>(currentList));
        List<CheckDetailResponseVo> processedAllList = processPersonField(animalPlantDetailRequestDto, new ArrayList<>(allList));

        // 设置去重 key（如 needed）
        processDuplicatesAndSetOnlyKeyAni(animalPlantDetailRequestDto, processedCurrentList, processedAllList);

        // 分组统计
        Map<String, CheckStatisticsVo> currentMap = groupAndCount(processedCurrentList);
        Map<String, CheckStatisticsVo> allMap = groupAndCount(processedAllList);

        // 合并结果
        return mergeWithAllData(animalPlantDetailRequestDto,currentMap, allMap);
    }

    @Override
    public CheckSplashedVo queryConsistencySplashed(AnimalPlantDetailRequestDto animalPlantDetailRequestDto) {
        animalPlantDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(animalPlantDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = animalPlantFacadeService.selectFreightInspection(animalPlantDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(checkDetailResponseVoLists)){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);

            List<CheckDetailResponseVo> checkDetailResponseEntry = new ArrayList<>(checkDetailResponseVoList);

            /* 当人员类型是审批科长*/
            if (animalPlantDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
                processDuplicatesAndSetChiefAni(animalPlantDetailRequestDto, checkDetailResponseVoList);
                /*按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setOnlyPerson(vo.getChief());
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /*按照报关号进行去重*/
                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseEntry);
                /*按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : uniqueEntryList) {
                    vo.setOnlyPerson(vo.getChief());
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /*封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(animalPlantDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(animalPlantDetailRequestDto.getEndTime());

                return checkSplashedVo;

            }
            /* 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);

                List<CheckDetailResponseVo> checkDetailResponseCheckPersonEntry = new ArrayList<>(checkDetailResponseDuplicates);

                processDuplicatesAndSetCheckPersonAni(animalPlantDetailRequestDto, checkDetailResponseDuplicates);

                /*按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /*按照报关号进行去重*/
                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntryCheckPerson(checkDetailResponseCheckPersonEntry);
                /*按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : uniqueEntryList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /*封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(animalPlantDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(animalPlantDetailRequestDto.getEndTime());

                return checkSplashedVo;
            }
        }else {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }
    }

    @Override
    public CheckCustomInformationVo queryConsistencyCustomInformation(AnimalPlantDetailRequestDto animalPlantDetailRequestDto) {
        animalPlantDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(animalPlantDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = animalPlantFacadeService.selectFreightInspection(animalPlantDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(checkDetailResponseVoLists)){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
            /*按照报关单号进行去重*/
            List<CheckDetailResponseVo> uniqueList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseVoList);

            Map<String, String> statisticsResult = StatisticsInformationUtils.countUniqueValues(uniqueList);

            return new CheckCustomInformationVo(statisticsResult, uniqueList.size());
        }else {
            log.info("查询数据为空！");
            return new CheckCustomInformationVo();
        }
    }


    // 根据人员类型设置 onlyPerson
    private List<CheckDetailResponseVo> processPersonField(AnimalPlantDetailRequestDto dto, List<CheckDetailResponseVo> list) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            list.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
            return list;
        } else {
            return splitAndAddOnlyName(list);
        }
    }

    // 合并当前企业与全部企业的统计数据
    private List<CheckStatisticsVo> mergeWithAllData(AnimalPlantDetailRequestDto animalPlantDetailRequestDto,
            Map<String, CheckStatisticsVo> currentMap,
            Map<String, CheckStatisticsVo> allMap) {

        return currentMap.values().stream()
                .map(currentVo -> {
                    String key = getGroupKey(animalPlantDetailRequestDto,currentVo); // 确保 key 与 groupAndCount 的分组逻辑一致
                    CheckStatisticsVo allVo = allMap.get(key);

                    if (allVo != null) {
                        currentVo.setCheckAllCount(allVo.getCheckCount());
                        currentVo.setCaughtAllCount(allVo.getCaughtCount());
                        currentVo.setCaughtAllRate(allVo.getCaughtRate());
                    } else {
                        // 安全兜底
                        currentVo.setCheckAllCount(0);
                        currentVo.setCaughtAllCount(0);
                        currentVo.setCaughtAllRate(0.0);
                    }
                    return currentVo;
                })
                .collect(Collectors.toList());
    }

    // 提取分组 key
    private String getGroupKey(AnimalPlantDetailRequestDto dto,CheckStatisticsVo vo) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            return vo.getChief() + "-" + vo.getDeptName();
        } else {
            return vo.getCheckPerson() + "-" + vo.getDeptName();
        }
    }

}
