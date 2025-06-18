package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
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
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.entity.utils.StatisticsInformationUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckFocusMapper;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.*;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.*;


@Service
@Slf4j
public class CheckFocusServiceImpl implements CheckFocusService {

    @Autowired
    private CheckFocusMapper checkFocusMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<CheckFocusVo> queryCheckFocus(Page<CheckFocusRequestDto> page, CheckFocusRequestDto checkFocusRequestDto) {
        if (checkFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return checkFocusMapper.selectCheckFocusOther(page, checkFocusRequestDto, activeList);
        } else if (checkFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return checkFocusMapper.selectCheckFocusOther(page, checkFocusRequestDto, activeList);
        } else {
            return checkFocusMapper.selectCheckFocus(page, checkFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getCheckFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(checkFocusMapper.selectHandleNum());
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
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        CheckFocusEntity checkFocusEntity = checkFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(checkFocusEntity.getId());
        allCluesEntityNew.setIEFlag(checkFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(checkFocusEntity.getActive());
        allCluesEntityNew.setEntityName(checkFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(checkFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(checkFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(checkFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(checkFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(checkFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
    }

    @Override
    public List<VirtualLocalVo> queryVirtual(CheckDetailRequestDto checkDetailRequestDto) {
        if (checkDetailRequestDto.getEntityName().equals(ParamsType.TAI_YI.getCode()) || checkDetailRequestDto.getEntityName().equals(ParamsType.MENG_DE.getCode()) || checkDetailRequestDto.getEntityName().equals(ParamsType.CAI_YV.getCode())) {
            return checkFocusMapper.queryVirtualLocal(checkDetailRequestDto.getEntityName());
        } else {
            VirtualVo virtualVos = checkFacadeService.selectVirtualDate(checkDetailRequestDto);
            return checkFocusMapper.queryVirtual(virtualVos.getSource());
        }
    }

    @Override
    public List<CheckStatisticsVo> queryCheckStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        /** 筛选当前企业*/
        List<CheckDetailResponseVo> checkDetailResponseVoList = checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
            if (!checkDetailResponseVoList.isEmpty()){
            /** 筛选全部企业*/
            checkDetailRequestDto.setEntityName("");
            List<CheckDetailResponseVo> checkDetailAllResponseVoList = checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);

            /** 当人员类型是审批科长*/
            if (checkDetailRequestDto.getEntityType().equals(ParamsType.CHIEF.getCode())) {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = new ArrayList<>(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = new ArrayList<>(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);
                /** 统一分组单位*/
                for (CheckDetailResponseVo vo : checkDetailResponseDuplicates) {
                    vo.setOnlyPerson(vo.getChief());
                }
                for (CheckDetailResponseVo vo : checkDetailAllResponseVoList) {
                    vo.setOnlyPerson(vo.getChief());
                }
                /** 统计当前企业的数据*/
                Map<String, CheckStatisticsVo> statisticsMap = groupAndCount(checkDetailResponseDuplicates);
                /** 统计全部企业的数据*/
                Map<String, CheckStatisticsVo> allStatisticsMap = groupAndCount(checkDetailAllResponseDuplicates);

                /** 将统计结果合并到一个列表中*/
                List<CheckStatisticsVo> result = new ArrayList<>();
                for (String key : statisticsMap.keySet()) {
                    CheckStatisticsVo vo = statisticsMap.get(key);
                    CheckStatisticsVo allVo = allStatisticsMap.get(key);

                    vo.setCheckAllCount(allVo.getCheckCount());
                    vo.setCaughtAllCount(allVo.getCaughtCount());
                    vo.setCaughtAllRate(allVo.getCaughtRate());

                    result.add(vo);
                }

                return result;
            }
            /** 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = splitAndAddOnlyName(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);

                /** 统计当前企业的数据*/
                Map<String, CheckStatisticsVo> statisticsMap = groupAndCount(checkDetailResponseDuplicates);
                /** 统计全部企业的数据*/
                Map<String, CheckStatisticsVo> allStatisticsMap = groupAndCount(checkDetailAllResponseDuplicates);

                /** 将统计结果合并到一个列表中*/
                List<CheckStatisticsVo> result = new ArrayList<>();
                for (String key : statisticsMap.keySet()) {
                    CheckStatisticsVo vo = statisticsMap.get(key);
                    CheckStatisticsVo allVo = allStatisticsMap.get(key);

                    vo.setCheckAllCount(allVo.getCheckCount());
                    vo.setCaughtAllCount(allVo.getCaughtCount());
                    vo.setCaughtAllRate(allVo.getCaughtRate());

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
    public CheckSplashedVo queryCheckFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (!checkDetailResponseVoLists.isEmpty()){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);

            List<CheckDetailResponseVo> checkDetailResponseEntry = new ArrayList<>(checkDetailResponseVoList);

            /** 当人员类型是审批科长*/
            if (checkDetailRequestDto.getEntityType().equals(ParamsType.CHIEF.getCode())) {
                processDuplicatesAndSetChief(checkDetailRequestDto, checkDetailResponseVoList);
                /**按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setOnlyPerson(vo.getChief());
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /**按照报关号进行去重*/
                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseEntry);
                /**按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : uniqueEntryList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /**封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;

            }
            /** 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);

                List<CheckDetailResponseVo> checkDetailResponseCheckPersonEntry = new ArrayList<>(checkDetailResponseDuplicates);

                processDuplicatesAndSetCheckPerson(checkDetailRequestDto, checkDetailResponseDuplicates);

                /**按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /**按照报关号进行去重*/
                List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntryCheckPerson(checkDetailResponseCheckPersonEntry);
                /**按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : uniqueEntryList) {
                    vo.setScatterTime(vo.getManChkStartTime());
                    vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getManChkDeptName()+"-"+vo.getOnlyPerson());
                }

                /**封装返回结果*/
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
    public CheckCustomInformationVo queryCheckFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (!checkDetailResponseVoLists.isEmpty()){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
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
            checkCustomInformationVo.setStrCheckPersons(statisticsResult.get("checkPerson"));
            checkCustomInformationVo.setStrChiefs(statisticsResult.get("chief"));

            return checkCustomInformationVo;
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

        /** 按次*/
        List<String> ManifestIdList = checkDetailResponseVoDuplicatesTimes.stream()
                .map(CheckDetailResponseVo::getManifestId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        /** 按单*/
        List<String> EntryIDList = checkDetailResponseVoDuplicatesEntry.stream()
                .map(CheckDetailResponseVo::getEntryId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        List<ReassignmentVo> reassignmentVoManifest = checkFacadeService.selectReassignment(ManifestIdList,null);
        List<ReassignmentVo> reassignmentVoEntry = checkFacadeService.selectReassignment(null,EntryIDList);

        /**封装返回结果*/
        CheckReassignmentVo checkReassignmentVo = new CheckReassignmentVo();
        checkReassignmentVo.setDetailEntry(handleReassign(reassignmentVoEntry));
        checkReassignmentVo.setDetailTimes(handleReassign(reassignmentVoManifest));
        return checkReassignmentVo;
    }

    @Override
    public List<CheckInsApprovalVo> queryCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        /** 筛选当前企业*/
        List<CheckDetailResponseVo> checkDetailResponseVoList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto);
        if (!checkDetailResponseVoList.isEmpty()){
            /** 筛选全部企业*/
            checkDetailRequestDto.setEntityName("");
            List<CheckDetailResponseVo> checkDetailAllResponseVoList = checkFacadeService.selectCheckFocusInsApproval(checkDetailRequestDto);
            /** 当人员类型是审批科长*/
            if (checkDetailRequestDto.getEntityType().equals(ParamsType.CHIEF.getCode())) {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = new ArrayList<>(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = new ArrayList<>(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);
                /** 统一分组单位*/
                for (CheckDetailResponseVo vo : checkDetailResponseDuplicates) {
                    vo.setOnlyPerson(vo.getChief());
                }
                for (CheckDetailResponseVo vo : checkDetailAllResponseVoList) {
                    vo.setOnlyPerson(vo.getChief());
                }
                /** 统计当前企业的数据*/
                Map<String, CheckInsApprovalVo> statisticsMap = groupAndApprovalCount(checkDetailResponseDuplicates);
                /** 统计全部企业的数据*/
                Map<String, CheckInsApprovalVo> allStatisticsMap = groupAndApprovalCount(checkDetailAllResponseDuplicates);

                /** 将统计结果合并到一个列表中*/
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
            /** 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyName(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = splitAndAddOnlyName(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);

                /** 统计当前企业的数据*/
                Map<String, CheckInsApprovalVo> statisticsMap = groupAndApprovalCount(checkDetailResponseDuplicates);
                /** 统计全部企业的数据*/
                Map<String, CheckInsApprovalVo> allStatisticsMap = groupAndApprovalCount(checkDetailAllResponseDuplicates);

                /** 将统计结果合并到一个列表中*/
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
     * 去重并统一key,用于查验审批统计
     * @param  responseVoList 当前企业列表
     * @param  allResponseVoList 全部企业列表
     * @return 去重并定义后的列表
     */
    private void processDuplicatesAndSetOnlyKey(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList, List<CheckDetailResponseVo> allResponseVoList) {
        /** 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getVeLicense() + vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getVeLicense() + vo.getManifestId());
            }
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForConta(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getContaId() + vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getContaId() + vo.getManifestId());
            }
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getManifestId());
            }
        }
    }


    /**
     * 散点审批科长去重，用于散点
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    private void processDuplicatesAndSetChief(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
        }
    }


    /**
     * 散点查验人员去重，用于散点
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    private void processDuplicatesAndSetCheckPerson(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicenseCheckPerson(responseVoList);
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForContaCheckPerson(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestIdCheckPerson(responseVoList);
        }
    }


    /**
     * 去重,用于查验改派信息
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    private static List<CheckDetailResponseVo> processDuplicatesAndSetReassignment(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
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

        /** 按inspectionRecordNo和chkPerson分组，取modifyTime最大的记录*/
        Map<String, ReassignmentVo> latestRecords = new HashMap<>();
        for (ReassignmentVo vo : reassignmentVoEntry) {
            String key = vo.getInspectionRecordNo() + "_" + vo.getCheckPerson();
            if (!latestRecords.containsKey(key) || vo.getModifyTime().compareTo(latestRecords.get(key).getModifyTime()) > 0) {
                latestRecords.put(key, vo);
            }
        }

        /**找到每个inspectionRecordNo的最早和最晚的记录 */
        Map<String, ReassignmentVo> earliestRecords = new HashMap<>();
        for (ReassignmentVo vo : reassignmentVoEntry) {
            String key = vo.getInspectionRecordNo();
            if (!earliestRecords.containsKey(key) || vo.getModifyTime().compareTo(earliestRecords.get(key).getModifyTime()) < 0) {
                earliestRecords.put(key, vo);
            }
        }

        /** 合并最新和最早的记录*/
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

}