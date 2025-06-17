package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.GoodsFollowDeptEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.StatisticsInformationUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsFollowDeptMapper;
import cn.szhg.smartbrain.modeling.service.GoodsFollowDeptService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


@Service
@Slf4j
public class GoodsFollowDeptServiceImpl implements GoodsFollowDeptService {

    @Autowired
    private GoodsFollowDeptMapper goodsFollowDeptMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;
    @Override
    public Page<GoodsFollowDeptVo> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, GoodsFollowDeptRequestDto goodsFollowDeptRequestDto) {
        if (goodsFollowDeptRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return goodsFollowDeptMapper.queryGoodsFollowDeptOther(page,goodsFollowDeptRequestDto,activeList);
        } else if (goodsFollowDeptRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return goodsFollowDeptMapper.queryGoodsFollowDeptOther(page,goodsFollowDeptRequestDto,activeList);
        }else {
            return goodsFollowDeptMapper.queryGoodsFollowDept(page, goodsFollowDeptRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodsFollowDeptTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsFollowDeptMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(goodsFollowDeptMapper.selectCustomsNum());
            dataTopVoNew.setDeptNum(goodsFollowDeptMapper.selectDeptNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
    /**
    * 获取线索具体信息，为总记录表提供数据
    **/
    @Override
    public AllCluesEntity createGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        GoodsFollowDeptEntity goodsFollowDeptEntity = goodsFollowDeptMapper.selectById(problemId);
        allCluesEntityNew.setClueId(goodsFollowDeptEntity.getId());
        allCluesEntityNew.setIEFlag(goodsFollowDeptEntity.getIEFlag());
        allCluesEntityNew.setStatus(goodsFollowDeptEntity.getActive());
        allCluesEntityNew.setEntityName(goodsFollowDeptEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(goodsFollowDeptEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(goodsFollowDeptEntity.getCustomsCode());
        allCluesEntityNew.setAscription(goodsFollowDeptEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(goodsFollowDeptEntity.getStartTime());
        allCluesEntityNew.setEndTime(goodsFollowDeptEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;

    }

    @Override
    public List<CheckDetailResponseVo> queryGoodsFollowDeptDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectGoodsFollowDetail(checkDetailRequestDto);
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
    }

    @Override
    public List<GoodsFollowDeptCustomStatisticsVo> queryGoodsFollowDeptCustomStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        // TODO: 2025/6/12 车牌需改
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectGoodsFollowDetail(checkDetailRequestDto);
        if (!checkDetailResponseVoLists.isEmpty()){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
            /** 按照 iEPort 和 dutyDept 分组，统计 entryId 的数量*/
            Map<String, Integer> iEPortDutyDeptCountMap = checkDetailResponseVoList.stream()
                    .collect(Collectors.groupingBy(vo -> vo.getIEPort() + "_" + vo.getDutyDept(),
                            Collectors.collectingAndThen(Collectors.mapping(CheckDetailResponseVo::getEntryId, Collectors.toSet()),
                                    entryIdSet -> entryIdSet.size())));

            /**按照 iEPort 分组，统计 entryId 的总数*/
            Map<String, Integer> iEPortAllCountMap = checkDetailResponseVoList.stream()
                    .collect(Collectors.groupingBy(CheckDetailResponseVo::getIEPort,
                            Collectors.collectingAndThen(Collectors.mapping(CheckDetailResponseVo::getEntryId, Collectors.toSet()),
                                    entryIdSet -> entryIdSet.size())));

            List<GoodsFollowDeptCustomStatisticsVo> result = new ArrayList<>();


            Set<String> processedDeptNames = new HashSet<>();

            /**遍历列表，设置clearanceCount和clearanceAllCount，并计算account*/
            for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                String iEPortDutyDeptKey = vo.getIEPort() + "_" + vo.getDutyDept();
                Integer clearanceCount = iEPortDutyDeptCountMap.getOrDefault(iEPortDutyDeptKey, 0);
                Integer clearanceAllCount = iEPortAllCountMap.getOrDefault(vo.getIEPort(), 0);
                Double account = clearanceAllCount > 0 ? (double) clearanceCount / clearanceAllCount : 0.0;

                if (!processedDeptNames.contains(vo.getIEPort()+vo.getDutyDept())) {
                    GoodsFollowDeptCustomStatisticsVo statsVo = new GoodsFollowDeptCustomStatisticsVo();
                    statsVo.setCustomsCode(vo.getIEPort());
                    statsVo.setDeptName(vo.getDutyDept());
                    statsVo.setClearanceCount(clearanceCount);
                    statsVo.setClearanceAllCount(clearanceAllCount);
                    statsVo.setAccount(account);
                    result.add(statsVo);
                    processedDeptNames.add(vo.getIEPort()+vo.getDutyDept());
                }
            }
            return result;
        }else {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }
    }


    @Override
    public CheckSplashedVo queryGoodsFollowDeptSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (!checkDetailResponseVoLists.isEmpty()){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
            /**按照报关单号进行去重*/
            List<CheckDetailResponseVo> uniqueList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseVoList);

            /**按照车辆入场时间进行分配*/
            for (CheckDetailResponseVo vo : uniqueList) {
                vo.setScatterTime(vo.getApproachDate());
                vo.setScatterYaxis(vo.getIEPort()+"-"+vo.getDutyDept());
            }

            /**封装返回结果*/
            CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
            checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueList));
            checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
            checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

            return checkSplashedVo;
        }else {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }
    }

    @Override
    public CheckCustomInformationVo queryGoodsFollowDeptCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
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
}

