package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.HitNotCheckEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.entity.utils.StatisticsInformationUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.HitNotCheckMapper;
import cn.szhg.smartbrain.modeling.service.HitNotCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.api.customsbusiness.vo.check.HitNotCheckInformationVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


@Service
@Slf4j
public class HitNotCheckServiceImpl implements HitNotCheckService {

    @Autowired
    private HitNotCheckMapper hitNotCheckMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;



    @Override
    public Page<HitNotCheckVo> queryHitNotCheck(Page<HitNotCheckRequestDto> page, HitNotCheckRequestDto hitNotCheckRequestDto) {
        if (hitNotCheckRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return hitNotCheckMapper.queryHitNotCheckOther(page,hitNotCheckRequestDto,activeList);
        } else if (hitNotCheckRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return hitNotCheckMapper.queryHitNotCheckOther(page,hitNotCheckRequestDto,activeList);
        }else {
            return hitNotCheckMapper.queryHitNotCheck(page, hitNotCheckRequestDto);
        }
    }

    @Override
    public DataTopVo getHitNotCheckTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(hitNotCheckMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(hitNotCheckMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createHitEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson) {

        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        HitNotCheckEntity hitNotCheckEntity = hitNotCheckMapper.selectById(problemId);
        allCluesEntityNew.setClueId(hitNotCheckEntity.getId());
        allCluesEntityNew.setIEFlag(hitNotCheckEntity.getIEFlag());
        allCluesEntityNew.setStatus(hitNotCheckEntity.getActive());
        allCluesEntityNew.setEntityName(hitNotCheckEntity.getInspectionRecordNo());
        allCluesEntityNew.setEntityType("查验任务单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(hitNotCheckEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(" ");
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectHitNotCheckDetail(checkDetailRequestDto);
    }

    @Override
    public CheckSplashedVo queryHitNotCheckSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightInspection(checkDetailRequestDto);
        if (!checkDetailResponseVoLists.isEmpty()){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);
            /**按照查验任务号进行去重*/
            List<CheckDetailResponseVo> uniqueRecordList = DropDuplicatesUtils.dropDuplicatesForRecord(checkDetailResponseVoList);

            /**按照任务单创建时间进行分配*/
            for (CheckDetailResponseVo vo : uniqueRecordList) {
                vo.setScatterTime(vo.getCfCreateTime());
                vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getInspectionDeptName());
            }


            /**按照报关号进行去重*/
            List<CheckDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForEntry(checkDetailResponseVoList);

            /**按照查验时间进行分配*/
            for (CheckDetailResponseVo vo : uniqueEntryList) {
                vo.setScatterTime(vo.getCfCreateTime());
                vo.setScatterYaxis(vo.getCmCheckCustomsCode()+"-"+vo.getInspectionDeptName());
            }

            /**封装返回结果*/
            CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
            checkSplashedVo.setDetailEntry(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueEntryList));
            checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(uniqueRecordList));
            checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
            checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

            return checkSplashedVo;
        }else {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }
    }

    @Override
    public CheckCustomInformationVo queryHitNotCheckCustomInformation(CheckDetailRequestDto checkDetailRequestDto) {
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
    public List<HitNotCheckInformationVo> queryHitNotCheckCheckInformation(CheckDetailRequestDto checkDetailRequestDto) {
        List<HitNotCheckInformation> hitNotCheckInformationVos = checkFacadeService.selectHitNotCheckInformation(checkDetailRequestDto);
            if(!hitNotCheckInformationVos.isEmpty()){
            return CheckDetailConvertor.INSTANCE.mapHitDetailToVo(hitNotCheckInformationVos);
        }else {
                log.info("查询数据为空！");
                return new ArrayList<>();
            }
    }
}
