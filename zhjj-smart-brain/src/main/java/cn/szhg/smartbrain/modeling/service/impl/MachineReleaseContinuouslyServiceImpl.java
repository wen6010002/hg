package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.api.smartbrain.vo.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.MachineReleaseStatisticsVo;
import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.image.MachineReleaseContinuouslyEntity;
import cn.szhg.smartbrain.modeling.entity.utils.*;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MachineReleaseContinuouslyMapper;
import cn.szhg.smartbrain.modeling.service.MachineReleaseContinuouslyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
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

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameImage;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.processDuplicatesAndSetCheckPerson;


@Service
@Slf4j
@RequiredArgsConstructor
public class MachineReleaseContinuouslyServiceImpl implements MachineReleaseContinuouslyService {

    private final MachineReleaseContinuouslyMapper machineReleaseContinuouslyMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<MachineReleaseContinuouslyVo> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, MachineReleaseContinuouslyRequestDto machineReleaseContinuouslyRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(machineReleaseContinuouslyRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,machineReleaseContinuouslyRequestDto,activeList,customsCodeList);
        }else {
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuously(page,machineReleaseContinuouslyRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getMachineReleaseContinuouslyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(machineReleaseContinuouslyMapper.selectCount(
                    new LambdaQueryWrapper<MachineReleaseContinuouslyEntity>()
                            .eq(MachineReleaseContinuouslyEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(machineReleaseContinuouslyMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createMaReEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        MachineReleaseContinuouslyEntity machineReleaseContinuouslyEntity = machineReleaseContinuouslyMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(machineReleaseContinuouslyEntity.getCustomsCode(),machineReleaseContinuouslyEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(machineReleaseContinuouslyEntity.getEntityName());
        allCluesEntityNew.setEntityType(machineReleaseContinuouslyEntity.getEntityType());
        allCluesEntityNew.setAscription(machineReleaseContinuouslyEntity.getPersonId()+ " "+ machineReleaseContinuouslyEntity.getPersonName());
        allCluesEntityNew.setStartTime(machineReleaseContinuouslyEntity.getStartTime());
        allCluesEntityNew.setEndTime(machineReleaseContinuouslyEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<MachineReleaseContinuouslyDetailVo> queryMachineReleaseContinuouslyDetail(String id) {
        return machineReleaseContinuouslyMapper.queryMachineReleaseContinuouslyDetail(id);
    }

    @Override
    public List<MachineReleaseStatisticsVo> queryMacReleaseStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFreightImage(checkDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(headManifestExams)){
        List<CheckDetailResponseVo> checkDetailResponseVo = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
        for (CheckDetailResponseVo vo : checkDetailResponseVo) {
            vo.setMacChief(UserMapUtil.getMappingValue(vo.getMacChief()));
        }
        Map<String, MachineReleaseStatisticsVo> resultMap = checkDetailResponseVo.stream()
                .collect(Collectors.groupingBy(
                        CheckDetailResponseVo::getMacChief,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    /* 统计getMacChief数量 */
                                    Integer checkCount = Math.toIntExact(grouped.stream()
                                            .map(CheckDetailResponseVo::getMacChief)
                                            .count());
                                    Integer convertCount = grouped.stream()
                                            .mapToInt(CheckDetailResponseVo::getMacProcIdea)
                                            .sum();

                                    /* 计算比例 */
                                    double ratio = (double) (checkCount - convertCount)/checkCount;

                                    /*  构建结果对象*/
                                    MachineReleaseStatisticsVo vo = new MachineReleaseStatisticsVo();
                                    vo.setChief(grouped.get(0).getMacChief());
                                    vo.setCheckCount(checkCount);
                                    vo.setDirectCount(checkCount - convertCount);
                                    vo.setConvertCount(convertCount);
                                    vo.setDirectRate(ratio);
                                    return vo;
                                }
                        )
                ));

        return new ArrayList<>(resultMap.values());
    }else {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }
    }

    @Override
    public CheckSplashedVo queryMacReleaseSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFreightImage(checkDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(headManifestExams)) {
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);

            /* 当人员类型是审批科长*/
            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
                /*按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()));
                    vo.setScatterTime(vo.getMacCheckDate());
                    vo.setScatterYaxis(vo.getOnlyPerson());
                }

                /*封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;

            }
            /* 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyNameImage(checkDetailResponseVoList);

                processDuplicatesAndSetCheckPerson(checkDetailRequestDto, checkDetailResponseDuplicates);

                /*按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setScatterTime(vo.getMacCheckDate());
                    vo.setScatterYaxis(vo.getOnlyPerson());
                }

                /*封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;
            }
        }else
        {
        log.info("查询数据为空！");
        return new CheckSplashedVo();
        }

    }

    @Override
    public CheckCustomInformationVo queryMacReleaseCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFreightImage(checkDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(headManifestExams)){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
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
    public ImageDataVO getMaReOverview(String id, String modelCode) {
        MachineReleaseContinuouslyEntity machineReleaseContinuouslyEntity = machineReleaseContinuouslyMapper.selectById(id);
        if (ObjectUtil.isNull(machineReleaseContinuouslyEntity)) {
            log.info("获取机检连续直放总览数据为空！");
            return new ImageDataVO();
        }
        CheckDetailRequestDto checkDetailRequestDto =new CheckDetailRequestDto(machineReleaseContinuouslyEntity.getEntityName(),machineReleaseContinuouslyEntity.getEntityType(),
                machineReleaseContinuouslyEntity.getPersonName(),machineReleaseContinuouslyEntity.getPersonType(),machineReleaseContinuouslyEntity.getFlag(),
                null,null,machineReleaseContinuouslyEntity.getCustomsCode(),
                machineReleaseContinuouslyEntity.getStartTime(),machineReleaseContinuouslyEntity.getEndTime(),modelCode);

        ImageDataVO imageDataVO = new ImageDataVO();
        imageDataVO.setMachineReleaseStatisticsVos(queryMacReleaseStatistics(checkDetailRequestDto));
        imageDataVO.setCheckSplashedVo(queryMacReleaseSplashed(checkDetailRequestDto));
        imageDataVO.setCheckCustomInformationVo(queryMacReleaseCustomInformation(checkDetailRequestDto));
        return imageDataVO;
    }
}
