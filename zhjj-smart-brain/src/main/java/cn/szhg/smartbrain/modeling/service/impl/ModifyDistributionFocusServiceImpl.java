package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.VirtualVo;
import cn.szhg.api.smartbrain.vo.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.overview.CheckInsApprovalVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.VirtualLocalVo;
import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.ModifyDistributionFocusEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.*;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckFocusMapper;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModifyDistributionFocusMapper;
import cn.szhg.smartbrain.modeling.service.ModifyDistributionFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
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

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.groupAndApprovalCount;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyName;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.*;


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
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName().getData());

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
        return checkFacadeService.selectModifyDistributionFocusDetail(checkDetailRequestDto).getDatas();
    }

    @Override
    public List<VirtualLocalVo> queryModifyDistributionFocusVirtual(CheckDetailRequestDto checkDetailRequestDto) {
        if (CustomsConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityType())) {
            return checkFocusMapper.queryVirtualLocal(checkDetailRequestDto.getEntityName());
        } else {
            VirtualVo virtualVos = checkFacadeService.selectVirtualDate(checkDetailRequestDto).getData();
            return checkFocusMapper.queryVirtual(virtualVos.getSource());
        }
    }

    @Override
    public CheckSplashedVo queryModifyDistributionFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        List<HeadManifestExam> responseList = checkFacadeService.selectFreightInspection(checkDetailRequestDto).getDatas();
        if (CollUtil.isEmpty(responseList)) {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }

        // 转换为 VO
        List<CheckDetailResponseVo> voList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(responseList);

        // 根据人员类型设置 onlyPerson 并处理重复数据
        List<CheckDetailResponseVo> processedVoList;
        List<CheckDetailResponseVo> entryList;

        if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            processedVoList = new ArrayList<>(voList);
            processDuplicatesAndSetChief(checkDetailRequestDto, processedVoList);
            entryList = DropDuplicatesUtils.dropDuplicatesForEntry(new ArrayList<>(voList));
        } else {
            List<CheckDetailResponseVo> splitVoList = splitAndAddOnlyName(voList);
            processedVoList = new ArrayList<>(splitVoList);
            processDuplicatesAndSetCheckPerson(checkDetailRequestDto, processedVoList);
            entryList = DropDuplicatesUtils.dropDuplicatesForEntryCheckPerson(new ArrayList<>(voList));
        }

        // 统一设置散点图时间与 Y 轴标签
        setScatterFields(processedVoList);
        setScatterFields(entryList);

        // 构建返回结果
        CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
        checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(entryList));
        checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(processedVoList));
        checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
        checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

        return checkSplashedVo;
    }

    // 提取公共方法：设置散点图相关字段
    private void setScatterFields(List<CheckDetailResponseVo> voList) {
        for (CheckDetailResponseVo vo : voList) {
            vo.setScatterTime(vo.getManChkStartTime());
            vo.setScatterYaxis(vo.getCmCheckCustomsCode() + "-" + vo.getManChkDeptName() + "-" + vo.getOnlyPerson());
        }
    }

    @Override
    public CheckCustomInformationVo queryModifyDistributionFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto).getDatas();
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
        // 设置实体类型
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 查询当前企业数据
        List<CheckDetailResponseVo> currentList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto).getDatas();
        if (CollUtil.isEmpty(currentList)) {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }

        // 查询全部企业数据
        checkDetailRequestDto.setEntityName("");
        List<CheckDetailResponseVo> allList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto).getDatas();

        // 根据人员类型处理 onlyPerson 字段（统一处理）
        List<CheckDetailResponseVo> processedCurrentList = processPersonField(checkDetailRequestDto, new ArrayList<>(currentList));
        List<CheckDetailResponseVo> processedAllList = processPersonField(checkDetailRequestDto, new ArrayList<>(allList));

        // 设置 onlyKey（去重键）
        processDuplicatesAndSetOnlyKey(checkDetailRequestDto, processedCurrentList, processedAllList);

        // 分组统计
        Map<String, CheckInsApprovalVo> currentMap = groupAndApprovalCount(processedCurrentList);
        Map<String, CheckInsApprovalVo> allMap = groupAndApprovalCount(processedAllList);

        // 合并结果
        return mergeStatistics(checkDetailRequestDto,currentMap, allMap);
    }

    @Override
    public CheckFocusDataVO getModifyOverview(String id, String modelCode) {
        ModifyDistributionFocusEntity modifyDistributionFocusEntity = modifyDistributionFocusMapper.selectById(id);
        if (ObjectUtil.isNull(modifyDistributionFocusEntity)) {
            log.info("获取查验改派集中度总览数据为空！");
            return new CheckFocusDataVO();
        }
        CheckDetailRequestDto checkDetailRequestDto = new CheckDetailRequestDto(modifyDistributionFocusEntity.getRegulatoryObjectName(),modifyDistributionFocusEntity.getRegulatoryObjectType(),
                modifyDistributionFocusEntity.getSupervisoryObjectName(),modifyDistributionFocusEntity.getSupervisoryObjectType(),modifyDistributionFocusEntity.getIEFlag(),
                modifyDistributionFocusEntity.getAssignDeptName(),modifyDistributionFocusEntity.getTrafModeCn(),modifyDistributionFocusEntity.getCustomsCode(),
                modifyDistributionFocusEntity.getStartTime(),modifyDistributionFocusEntity.getEndTime(),modelCode);
        CheckFocusDataVO checkFocusDataVO = new CheckFocusDataVO();
        if (checkDetailRequestDto.getEntityType().contains(ParamsType.VIRTUAL.getCode())) {
            checkFocusDataVO.setVirtualLocalVos(queryModifyDistributionFocusVirtual(checkDetailRequestDto));
        }
        checkFocusDataVO.setCheckSplashedVo(queryModifyDistributionFocusSplashed(checkDetailRequestDto));
        checkFocusDataVO.setCheckCustomInformationVo(queryModifyDistributionFocusCustomInformation(checkDetailRequestDto));
        checkFocusDataVO.setCheckInsApprovalVos(queryModifyDistributionFocusInsApproval(checkDetailRequestDto));
        return checkFocusDataVO;
    }


    // 根据 personType 设置 onlyPerson 字段
    private List<CheckDetailResponseVo> processPersonField(CheckDetailRequestDto dto, List<CheckDetailResponseVo> list) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            list.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
            return list;
        } else {
            return splitAndAddOnlyName(list);
        }
    }


    // 合并当前企业与全部企业的统计数据
    private List<CheckInsApprovalVo> mergeStatistics(CheckDetailRequestDto dto,
            Map<String, CheckInsApprovalVo> currentMap,
            Map<String, CheckInsApprovalVo> allMap) {

        return currentMap.values().stream()
                .map(currentVo -> {
                    String key = getKeyFromVo(dto,currentVo);
                    CheckInsApprovalVo allVo = allMap.get(key);

                    if (allVo != null) {
                        currentVo.setCheckAllCount(allVo.getCheckCount());
                        currentVo.setAllRatio(allVo.getRatio());
                        currentVo.setProportionDifference(currentVo.getRatio() - allVo.getRatio());
                    } else {
                        // 安全兜底：避免 NPE
                        currentVo.setCheckAllCount(0);
                        currentVo.setAllRatio(0.0);
                        currentVo.setProportionDifference(currentVo.getRatio());
                    }
                    return currentVo;
                })
                .collect(Collectors.toList());
    }

    // 从 VO 中提取用于 map 的 key
    private String getKeyFromVo(CheckDetailRequestDto dto,CheckInsApprovalVo vo) {
        if (dto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
            return vo.getChief() + "-" + vo.getDeptName();
        } else {
            return vo.getCheckPerson() + "-" + vo.getDeptName();
        }

    }
}
