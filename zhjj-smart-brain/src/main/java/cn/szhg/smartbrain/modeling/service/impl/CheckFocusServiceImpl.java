package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.ReassignmentVo;
import cn.szhg.api.customsbusiness.vo.check.VirtualVo;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.CheckFocusEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.*;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckFocusMapper;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.*;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.*;


@Service
@Slf4j
@RequiredArgsConstructor
public class CheckFocusServiceImpl implements CheckFocusService {


    private final CheckFocusMapper checkFocusMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<CheckFocusVo> queryCheckFocus(Page<CheckFocusRequestDto> page, CheckFocusRequestDto checkFocusRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(checkFocusRequestDto.getActive());

        if (CollUtil.isNotEmpty(activeList)){
            return  checkFocusMapper.selectCheckFocusOther(page,checkFocusRequestDto, activeList,customsCodeList);
        } else {
            return checkFocusMapper.selectCheckFocus(page,checkFocusRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getCheckFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(checkFocusMapper.selectCount(
                    new LambdaQueryWrapper<CheckFocusEntity>()
                            .eq(CheckFocusEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(checkFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createCheckEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        CheckFocusEntity checkFocusEntity = checkFocusMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(checkFocusEntity.getCustomsCode(),checkFocusEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(checkFocusEntity.getIEFlag());
        allCluesEntityNew.setEntityName(checkFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(checkFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setAscription(checkFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(checkFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(checkFocusEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
    }

    @Override
    public List<VirtualLocalVo> queryCheckFocusVirtual(CheckDetailRequestDto checkDetailRequestDto) {
        if (CustomsConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityType())) {
            return checkFocusMapper.queryVirtualLocal(checkDetailRequestDto.getEntityName());
        } else {
            VirtualVo virtualVos = checkFacadeService.selectVirtualDate(checkDetailRequestDto);
            return checkFocusMapper.queryVirtual(virtualVos.getSource());
        }
    }

    @Override
    public List<CheckStatisticsVo> queryCheckStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 查询当前企业数据
        List<CheckDetailResponseVo> currentList = checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
        if (CollUtil.isEmpty(currentList)) {
            log.info("查询当前企业数据为空！");
            return Collections.emptyList();
        }

        //查询全部企业数据（清空企业名称）
        checkDetailRequestDto.setEntityName("");
        List<CheckDetailResponseVo> allList = checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
        if (CollUtil.isEmpty(allList)) {
            log.info("查询全部企业数据为空！");
            return Collections.emptyList();
        }

        // 根据人员类型处理数据
        List<CheckDetailResponseVo> currentDuplicates = processByPersonType(checkDetailRequestDto, currentList);
        List<CheckDetailResponseVo> allDuplicates = processByPersonType(checkDetailRequestDto, allList);

        // 去重并设置唯一标识
        processDuplicatesAndSetOnlyKey(checkDetailRequestDto, currentDuplicates, allDuplicates);

        // 统计当前企业 & 全部企业数据
        Map<String, CheckStatisticsVo> currentStats = groupAndCount(currentDuplicates);
        Map<String, CheckStatisticsVo> allStats = groupAndCount(allDuplicates);

        // 7. 合并结果
        return mergeStatistics(currentStats, allStats);
    }

    @Override
    public CheckSplashedVo queryCheckFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {

        // 1. 参数预处理
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 2. 查询数据
        List<HeadManifestExam> rawList = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (CollUtil.isEmpty(rawList)) {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }

        // 3. 转换为 VO 列表
        List<CheckDetailResponseVo> voList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(rawList);

        // 4. 根据人员类型处理数据
        List<CheckDetailResponseVo> processedList = processByPersonType(checkDetailRequestDto, voList);

        // 5. 复制用于去重处理
        List<CheckDetailResponseVo> entryList = new ArrayList<>(voList);

        // 6. 去重处理（按报关号）
        List<CheckDetailResponseVo> uniqueEntryList = dropDuplicatesByEntry(checkDetailRequestDto, entryList);

        // 7. 设置散点图字段
        setScatterFields(processedList);
        setScatterFields(uniqueEntryList);

        // 8. 数据聚合处理（时间轴分配）
        List<CheckDetailResponseVo> detailTimes = AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(processedList);
        List<CheckDetailResponseVo> detailEntry = AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList);

        // 9. 构造返回结果
        return buildCheckSplashedVo(detailTimes, detailEntry, checkDetailRequestDto);

//        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
//        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
//        if (CollUtil.isNotEmpty(checkDetailResponseVoLists)){
//            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
//
//            List<CheckDetailResponseVo> checkDetailResponseEntry = new ArrayList<>(checkDetailResponseVoList);
//
//            /* 当人员类型是审批科长*/
//            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
//                processDuplicatesAndSetChief(checkDetailRequestDto, checkDetailResponseVoList);
//                /*按照查验时间进行分配*/
//                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
//                    vo.setOnlyPerson(vo.getChief());
//                    vo.setScatterTime(vo.getManChkStartTime());
//                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
//                }
//
//                /*按照报关号进行去重*/
//                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseEntry);
//                /*按照查验时间进行分配*/
//                for (CheckDetailResponseVo vo : uniqueEntryList) {
//                    vo.setOnlyPerson(vo.getChief());
//                    vo.setScatterTime(vo.getManChkStartTime());
//                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
//                }
//
//                /*封装返回结果*/
//                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
//                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
//                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
//                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
//                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());
//
//                return checkSplashedVo;
//
//            }
//            /* 当人员类型是查验人员*/
//            else {
//                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);
//
//                List<CheckDetailResponseVo> checkDetailResponseCheckPersonEntry = new ArrayList<>(checkDetailResponseDuplicates);
//
//                processDuplicatesAndSetCheckPerson(checkDetailRequestDto, checkDetailResponseDuplicates);
//
//                /*按照查验时间进行分配*/
//                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
//                    vo.setScatterTime(vo.getManChkStartTime());
//                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
//                }
//
//                /*按照报关号进行去重*/
//                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntryCheckPerson(checkDetailResponseCheckPersonEntry);
//                /*按照查验时间进行分配*/
//                for (CheckDetailResponseVo vo : uniqueEntryList) {
//                    vo.setScatterTime(vo.getManChkStartTime());
//                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
//                }
//
//                /*封装返回结果*/
//                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
//                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
//                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
//                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
//                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());
//
//                return checkSplashedVo;
//            }
//        }else {
//            log.info("查询数据为空！");
//            return new CheckSplashedVo();
//        }
    }

    @Override
    public CheckCustomInformationVo queryCheckFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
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

    @Override
    public CheckReassignmentVo queryReassignment(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<CheckDetailResponseVo> checkDetailResponseVoList = checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
        List<CheckDetailResponseVo> checkDetailResponseVoDuplicatesTimes = processDuplicatesAndSetReassignment(checkDetailRequestDto,checkDetailResponseVoList);
        List<CheckDetailResponseVo> checkDetailResponseVoDuplicatesEntry =  DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseVoList);

        /* 按次*/
        List<String> ManifestIdList = checkDetailResponseVoDuplicatesTimes.stream()
                .map(CheckDetailResponseVo::getManifestId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        /* 按单*/
        List<String> EntryIDList = checkDetailResponseVoDuplicatesEntry.stream()
                .map(CheckDetailResponseVo::getEntryId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        List<ReassignmentVo> reassignmentVoManifest = checkFacadeService.selectReassignment(ManifestIdList,null);
        List<ReassignmentVo> reassignmentVoEntry = checkFacadeService.selectReassignment(null,EntryIDList);

        /*封装返回结果*/
        CheckReassignmentVo checkReassignmentVo = new CheckReassignmentVo();
        checkReassignmentVo.setDetailEntry(handleReassign(reassignmentVoEntry));
        checkReassignmentVo.setDetailTimes(handleReassign(reassignmentVoManifest));
        return checkReassignmentVo;
    }

    @Override
    public List<CheckInsApprovalVo> queryCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto) {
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

    /**
     * 去重,用于查验改派信息
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    private static List<CheckDetailResponseVo> processDuplicatesAndSetReassignment(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /* 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
        }
        return responseVoList;
    }

    /**
     * 排序查验人
     */
    private String getCheckSort(ReassignmentVo vo) {
        if (vo.getManChkPersonFirstCode().compareTo(vo.getManChkPersonSecondCode()) > 0) {
            return vo.getManChkPersonFirst() + " " + vo.getManChkPersonSecond();
        } else {
            return vo.getManChkPersonSecond() + " " + vo.getManChkPersonFirst();
        }
    }


    /**
     * 处理改派数据
     */
    public List<CheckReassignmentListVo> handleReassign(List<ReassignmentVo> reassignmentVoEntry) {
        for (ReassignmentVo vo : reassignmentVoEntry) {
            vo.setCheckPerson(getCheckSort(vo));
        }

        /* 按inspectionRecordNo和chkPerson分组，取modifyTime最大的记录*/
        Map<String, ReassignmentVo> latestRecords = new HashMap<>();
        for (ReassignmentVo vo : reassignmentVoEntry) {
            String key = vo.getInspectionRecordNo() + "_" + vo.getCheckPerson();
            if (!latestRecords.containsKey(key) || vo.getModifyTime().compareTo(latestRecords.get(key).getModifyTime()) > 0) {
                latestRecords.put(key, vo);
            }
        }

        /* 找到每个inspectionRecordNo的最早和最晚的记录 */
        Map<String, ReassignmentVo> earliestRecords = new HashMap<>();
        for (ReassignmentVo vo : reassignmentVoEntry) {
            String key = vo.getInspectionRecordNo();
            if (!earliestRecords.containsKey(key) || vo.getModifyTime().compareTo(earliestRecords.get(key).getModifyTime()) < 0) {
                earliestRecords.put(key, vo);
            }
        }

        /* 合并最新和最早的记录*/
        List<CheckReassignmentListVo> result = new ArrayList<>();
        for (String inspectionRecordNo : latestRecords.keySet()) {
            ReassignmentVo latestVo = latestRecords.get(inspectionRecordNo);
            ReassignmentVo earliestVo = earliestRecords.get(inspectionRecordNo);

            if (!latestVo.getManChkPersonFirst().equals(earliestVo.getManChkPersonFirst())) {
                CheckReassignmentListVo checkReassignmentListVo = new CheckReassignmentListVo();
                checkReassignmentListVo.setEntryId(latestVo.getEntryId());
                checkReassignmentListVo.setInspectionRecordNo(inspectionRecordNo);
                checkReassignmentListVo.setLastPerson(latestVo.getManChkPersonFirst());
                checkReassignmentListVo.setEarlyPerson(earliestVo.getManChkPersonFirst());
                checkReassignmentListVo.setChief(latestVo.getRessignChief());
                result.add(checkReassignmentListVo);
            }
        }

        return result;
    }

    /**
     * 根据人员类型处理数据（用于查验分布统计）
     */
    private List<CheckDetailResponseVo> processByPersonType(CheckDetailRequestDto dto, List<CheckDetailResponseVo> list) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            List<CheckDetailResponseVo> duplicates = new ArrayList<>(list);
            duplicates.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
            return duplicates;
        } else {
            return splitAndAddOnlyName(list);
        }
    }

    /**
     * 根据人员类型处理数据（用于散点统计）
     */
    private List<CheckDetailResponseVo> processByPersonTypeSplashed(CheckDetailRequestDto dto, List<CheckDetailResponseVo> list) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            processDuplicatesAndSetChief(dto, list);
            list.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
        } else {
            list = splitAndAddOnlyName(list);
            processDuplicatesAndSetCheckPerson(dto, list);
        }
        return list;
    }

    /**
     * 去重处理，根据人员类型（用于散点统计）
     */
    private List<CheckDetailResponseVo> dropDuplicatesByEntry(CheckDetailRequestDto dto, List<CheckDetailResponseVo> list) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            return DropDuplicatesUtils.dropDuplicatesForEntry(list);
        } else {
            return DropDuplicatesUtils.dropDuplicatesForEntryCheckPerson(list);
        }
    }

    /**
     * 设置散点图字段
     */
    private void setScatterFields(List<CheckDetailResponseVo> list) {
        for (CheckDetailResponseVo vo : list) {
            vo.setScatterTime(vo.getManChkStartTime());
            vo.setScatterYaxis(vo.getCmCheckCustomsCode() + "-" + vo.getManChkDeptName() + "-" + vo.getOnlyPerson());
        }
    }


    /**
     * 合并统计结果（用于查验分布统计）
     */
    private List<CheckStatisticsVo> mergeStatistics(Map<String, CheckStatisticsVo> currentMap, Map<String, CheckStatisticsVo> allMap) {
        List<CheckStatisticsVo> result = new ArrayList<>();

        for (String key : currentMap.keySet()) {
            CheckStatisticsVo vo = currentMap.get(key);
            CheckStatisticsVo allVo = allMap.get(key);

            if (allVo != null) {
                vo.setCheckAllCount(allVo.getCheckCount());
                vo.setCaughtAllCount(allVo.getCaughtCount());
                vo.setCaughtAllRate(allVo.getCaughtRate());
            }

            result.add(vo);
        }

        return result;
    }

    /**
     * 合并统计结果（用于散点统计）
     */
    private CheckSplashedVo buildCheckSplashedVo(
            List<CheckDetailResponseVo> detailTimes,
            List<CheckDetailResponseVo> detailEntry,
            CheckDetailRequestDto dto) {
        CheckSplashedVo result = new CheckSplashedVo();
        result.setDetailEntry(detailEntry);
        result.setDetailTimes(detailTimes);
        result.setStartTime(dto.getStartTime());
        result.setEndTime(dto.getEndTime());
        return result;
    }
}