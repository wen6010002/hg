package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.image.MachineReleaseContinuouslyEntity;
import cn.szhg.smartbrain.modeling.entity.utils.*;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MachineReleaseContinuouslyMapper;
import cn.szhg.smartbrain.modeling.service.MachineReleaseContinuouslyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckInsApprovalVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.MachineReleaseStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameImage;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.processDuplicatesAndSetCheckPerson;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.processDuplicatesAndSetChief;


@Service
@Slf4j
public class MachineReleaseContinuouslyServiceImpl implements MachineReleaseContinuouslyService {

    @Autowired
    private MachineReleaseContinuouslyMapper machineReleaseContinuouslyMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<MachineReleaseContinuouslyVo> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto) {
        if (MachineReleaseContinuouslyRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,MachineReleaseContinuouslyRequestDto,activeList);
        } else if (MachineReleaseContinuouslyRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,MachineReleaseContinuouslyRequestDto,activeList);
        }else {
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuously(page,MachineReleaseContinuouslyRequestDto);
        }
    }

    @Override
    public DataTopVo getMachineReleaseContinuouslyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(machineReleaseContinuouslyMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(machineReleaseContinuouslyMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createMaReEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        MachineReleaseContinuouslyEntity machineReleaseContinuouslyEntity = machineReleaseContinuouslyMapper.selectById(problemId);
        allCluesEntityNew.setClueId(machineReleaseContinuouslyEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(machineReleaseContinuouslyEntity.getActive());
        allCluesEntityNew.setEntityName(machineReleaseContinuouslyEntity.getEntityName());
        allCluesEntityNew.setEntityType(machineReleaseContinuouslyEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(machineReleaseContinuouslyEntity.getCustomsCode());
        allCluesEntityNew.setAscription(machineReleaseContinuouslyEntity.getPersonId()+ " "+ machineReleaseContinuouslyEntity.getPersonName());
        allCluesEntityNew.setStartTime(machineReleaseContinuouslyEntity.getStartTime());
        allCluesEntityNew.setEndTime(machineReleaseContinuouslyEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<MachineReleaseContinuouslyDetailVo> queryMachineReleaseContinuouslyDetail(String id) {
        return machineReleaseContinuouslyMapper.queryMachineReleaseContinuouslyDetail(id);
    }

    @Override
    public List<MachineReleaseStatisticsVo> queryMacReleaseStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFreightImage(checkDetailRequestDto);
        if (!headManifestExams.isEmpty()){
        List<CheckDetailResponseVo> checkDetailResponseVo = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
        for (CheckDetailResponseVo vo : checkDetailResponseVo) {
            vo.setMacChief(UserMapUtil.getMappingValue(vo.getMacChief()));
        }
        Map<String, MachineReleaseStatisticsVo> resultMap = checkDetailResponseVo.stream()
                .collect(Collectors.groupingBy(
                        vo -> vo.getMacChief(),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    // 统计getMacChief数量
                                    Integer checkCount = Math.toIntExact(grouped.stream()
                                            .map(CheckDetailResponseVo::getMacChief)
                                            .count());
                                    Integer convertCount = grouped.stream()
                                            .mapToInt(CheckDetailResponseVo::getMacProcIdea)
                                            .sum();

                                    // 计算比例
                                    double ratio = (double) (checkCount - convertCount)/checkCount;

                                    // 构建结果对象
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
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFreightImage(checkDetailRequestDto);
        if (!headManifestExams.isEmpty()) {
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);

            /** 当人员类型是审批科长*/
            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
//                processDuplicatesAndSetChief(checkDetailRequestDto, checkDetailResponseVoList);
                /**按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()));
                    vo.setScatterTime(vo.getMacCheckDate());
                    vo.setScatterYaxis(vo.getOnlyPerson());
                }

                /**封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;

            }
            /** 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyNameImage(checkDetailResponseVoList);

                processDuplicatesAndSetCheckPerson(checkDetailRequestDto, checkDetailResponseDuplicates);

                /**按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setScatterTime(vo.getMacCheckDate());
                    vo.setScatterYaxis(vo.getOnlyPerson());
                }

                /**封装返回结果*/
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
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFreightImage(checkDetailRequestDto);
        if (!headManifestExams.isEmpty()){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
            /**按照报关单号进行去重*/
            List<CheckDetailResponseVo> uniqueList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseVoList);

            Map<String, String> statisticsResult = StatisticsInformationUtils.countUniqueValues(uniqueList);
            CheckCustomInformationVo checkCustomInformationVo = new CheckCustomInformationVo();
            checkCustomInformationVo.setEntryCount(uniqueList.size());
            checkCustomInformationVo.setStrDriverNames(statisticsResult.get("driverName"));
            checkCustomInformationVo.setStrLicenseNos(statisticsResult.get("veLicense"));
            checkCustomInformationVo.setStrTradeNames(statisticsResult.get("tradeName"));
            checkCustomInformationVo.setStrAgentNames(statisticsResult.get("agentName"));
            checkCustomInformationVo.setStrOwnerNames(statisticsResult.get("ownerName"));
            checkCustomInformationVo.setStrGoodsNames(statisticsResult.get("goodsNames"));

            return checkCustomInformationVo;
        }else {
            log.info("查询数据为空！");
            return new CheckCustomInformationVo();
        }
    }
}
