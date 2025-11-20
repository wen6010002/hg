package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.ReassignmentVo;
import cn.szhg.api.customsbusiness.vo.check.VirtualVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
import cn.szhg.api.smartbrain.vo.overview.*;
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
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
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
            dataTopVoNew.setPersonNum(checkFacadeService.selectPersonName().getData());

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
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto).getDatas());
    }

    @Override
    public List<VirtualLocalVo> queryCheckFocusVirtual(CheckDetailRequestDto checkDetailRequestDto) {
        if (CustomsConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityType())) {
            return checkFocusMapper.queryVirtualLocal(checkDetailRequestDto.getEntityName());
        } else {
            VirtualVo virtualVos = checkFacadeService.selectVirtualDate(checkDetailRequestDto).getData();
            return checkFocusMapper.queryVirtual(virtualVos.getSource());
        }
    }

    @Override
    public List<CheckStatisticsVo> queryCheckStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 查询当前企业数据
        List<CheckDetailResponseVo> currentList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto).getDatas());
        if (CollUtil.isEmpty(currentList)) {
            log.info("查询当前企业数据为空！");
            return Collections.emptyList();
        }

        //查询全部企业数据（清空企业名称）
        checkDetailRequestDto.setEntityName("");
        List<CheckDetailResponseVo> allList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto).getDatas());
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
        List<HeadManifestExam> rawList = checkFacadeService.selectFreightInspection(checkDetailRequestDto).getDatas();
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
    }

    @Override
    public CheckCustomInformationVo queryCheckFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto).getDatas();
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
        List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto).getDatas());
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

        List<ReassignmentVo> reassignmentVoManifest = checkFacadeService.selectReassignment(ManifestIdList,null).getDatas();
        List<ReassignmentVo> reassignmentVoEntry = checkFacadeService.selectReassignment(null,EntryIDList).getDatas();

        /*封装返回结果*/
        CheckReassignmentVo checkReassignmentVo = new CheckReassignmentVo();
        checkReassignmentVo.setDetailEntry(handleReassign(reassignmentVoEntry));
        checkReassignmentVo.setDetailTimes(handleReassign(reassignmentVoManifest));
        return checkReassignmentVo;
    }

    @Override
    public List<CheckInsApprovalVo> queryCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto) {
        // 设置实体类型映射
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 查询当前企业数据
        List<CheckDetailResponseVo> currentList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto).getDatas();
        if (CollUtil.isEmpty(currentList)) {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }

        // 创建查询全部企业数据的请求
        CheckDetailRequestDto allRequestDto = new CheckDetailRequestDto();
        // 复制原始请求参数
        BeanUtils.copyProperties(checkDetailRequestDto, allRequestDto);
        allRequestDto.setEntityName("");

        // 查询全部企业数据
        List<CheckDetailResponseVo> allList = checkFacadeService.selectCheckFocusInsApproval(allRequestDto).getDatas();

        // 根据人员类型处理数据
        List<CheckDetailResponseVo> processedCurrent;
        List<CheckDetailResponseVo> processedAll;

        if (ParamsType.CHIEF.getCode().equals(checkDetailRequestDto.getPersonType())) {
            // 审批科长：使用科长作为唯一标识
            processedCurrent = new ArrayList<>(currentList);
            processedAll = new ArrayList<>(allList);

            // 设置唯一人员为科长
            processedCurrent.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
            processedAll.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
        } else {
            // 查验人员：拆分并添加唯一名称
            processedCurrent = splitAndAddOnlyName(currentList);
            processedAll = splitAndAddOnlyName(allList);
        }

        // 处理重复数据并设置唯一键
        processDuplicatesAndSetOnlyKey(checkDetailRequestDto, processedCurrent, processedAll);

        // 统计分组数据
        Map<String, CheckInsApprovalVo> currentStats = groupAndApprovalCount(processedCurrent);
        Map<String, CheckInsApprovalVo> allStats = groupAndApprovalCount(processedAll);

        // 合并结果
        return mergeStatisticsApproval(checkDetailRequestDto,currentStats, allStats);
    }


    /**
     * 为画像提供总览页面参数+返回总览页全部数据
     */
    @Override
    public CheckFocusDataVO getCheckOverview(String id,String modelCode) {
        CheckFocusEntity checkFocusEntity = checkFocusMapper.selectById(id);
        if (ObjectUtil.isNull(checkFocusEntity)) {
            log.info("获取查验集中度总览数据为空！");
            return new CheckFocusDataVO();
        }
        CheckDetailRequestDto checkDetailRequestDto = new CheckDetailRequestDto(checkFocusEntity.getRegulatoryObjectName(),checkFocusEntity.getRegulatoryObjectType(),
                checkFocusEntity.getSupervisoryObjectName(),checkFocusEntity.getSupervisoryObjectType(),checkFocusEntity.getIEFlag(),
                checkFocusEntity.getAssignDeptName(),checkFocusEntity.getTrafModeCn(),checkFocusEntity.getCustomsCode(),
                checkFocusEntity.getStartTime(),checkFocusEntity.getEndTime(),modelCode);
        CheckFocusDataVO checkFocusDataVO = new CheckFocusDataVO();
        if (checkDetailRequestDto.getEntityType().contains(ParamsType.VIRTUAL.getCode())) {
            List<VirtualLocalVo> virtualLocalVos = queryCheckFocusVirtual(checkDetailRequestDto);
        }
        List<CheckStatisticsVo> checkStatisticsVos = queryCheckStatistics(checkDetailRequestDto);
        List<CheckInsApprovalVo> checkInsApprovalVos = queryCheckFocusInsApproval(checkDetailRequestDto);
        checkFocusDataVO.setCheckStatisticsVos(checkStatisticsVos);
        checkFocusDataVO.setCheckSplashedVo(queryCheckFocusSplashed(checkDetailRequestDto));
        checkFocusDataVO.setCheckCustomInformationVo(queryCheckFocusCustomInformation(checkDetailRequestDto));
        checkFocusDataVO.setCheckReassignmentVo(queryReassignment(checkDetailRequestDto));
        checkFocusDataVO.setCheckInsApprovalVos(checkInsApprovalVos);
        return checkFocusDataVO;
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
            return list.stream()
                    .map(vo -> {
                        CheckDetailResponseVo temp = null;
                        try {
                            temp = (CheckDetailResponseVo) vo.clone();
                        } catch (CloneNotSupportedException e) {
                            throw new RuntimeException(e);
                        }
                        temp.setOnlyPerson(temp.getChief());
                        return temp;
                    })
                    .collect(Collectors.toList());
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


    /**
     * 合并当前企业和全部企业的统计数据
     */
    private List<CheckInsApprovalVo> mergeStatisticsApproval(CheckDetailRequestDto checkDetailRequestDto,Map<String, CheckInsApprovalVo> currentStats,
                                                     Map<String, CheckInsApprovalVo> allStats) {
        return currentStats.values().stream()
                .map(currentVo -> {
                    CheckInsApprovalVo resultVo = new CheckInsApprovalVo();
                    // 复制当前企业统计数据
                    BeanUtils.copyProperties(currentVo, resultVo);

                    // 获取全部企业统计数据
                    CheckInsApprovalVo allVo = allStats.get(getKey(checkDetailRequestDto,currentVo));
                    if (allVo != null) {
                        resultVo.setCheckAllCount(allVo.getCheckCount());
                        resultVo.setAllRatio(allVo.getRatio());
                        resultVo.setProportionDifference(currentVo.getRatio() - allVo.getRatio());
                    }

                    return resultVo;
                })
                .collect(Collectors.toList());
    }

    /**
     * 获取统计项的唯一键（可根据实际业务调整）
     */
    private String getKey(CheckDetailRequestDto dto,CheckInsApprovalVo vo) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            return vo.getChief() + "_" + vo.getDeptName();
        } else {
            return vo.getCheckPerson() + "_" + vo.getDeptName();
        }
    }
}