package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.travel.TravelDrivewayEntity;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelDrivewayMapper;
import cn.szhg.smartbrain.modeling.service.TravelDrivewayService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.TravelDrivewayDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
public class TravelDrivewayServiceImpl implements TravelDrivewayService {

    @Autowired
    private TravelDrivewayMapper travelDrivewayMapper;


    @Autowired
    private TravelFacadeService travelFacadeService;
    @Override
    public Page<TravelDrivewayVo> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, TravelDrivewayRequestDto TravelDrivewayRequestDto) {
        if (TravelDrivewayRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return travelDrivewayMapper.queryTravelDrivewayOther(page,TravelDrivewayRequestDto,activeList);
        } else if (TravelDrivewayRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return travelDrivewayMapper.queryTravelDrivewayOther(page,TravelDrivewayRequestDto,activeList);
        }else {
            return travelDrivewayMapper.queryTravelDriveway(page, TravelDrivewayRequestDto);
        }
    }

    @Override
    public DataTopVo getTravelDrivewayTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(travelDrivewayMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(travelDrivewayMapper.selectCarsNum());
            dataTopVoNew.setPersonNum(travelDrivewayMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createDrivewayEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        TravelDrivewayEntity travelDrivewayEntity = travelDrivewayMapper.selectById(problemId);
        allCluesEntityNew.setClueId(travelDrivewayEntity.getId());
        allCluesEntityNew.setIEFlag(travelDrivewayEntity.getIEFlag());
        allCluesEntityNew.setStatus(travelDrivewayEntity.getActive());
        allCluesEntityNew.setEntityName(travelDrivewayEntity.getRegulatoryObject());
        allCluesEntityNew.setEntityType(travelDrivewayEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(travelDrivewayEntity.getCustomsCode());
        allCluesEntityNew.setAscription(travelDrivewayEntity.getSupervisoryObject());
        allCluesEntityNew.setStartTime(travelDrivewayEntity.getStartTime());
        allCluesEntityNew.setEndTime(travelDrivewayEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public TravelDrivewayDetailVo queryTravelDrivewayDetail(TravelDetailRequestDto travelDetailRequestDto) {
        TravelDrivewayDetailVo travelDrivewayDetailVo = new TravelDrivewayDetailVo();

        String license = travelFacadeService.selectLicense(travelDetailRequestDto.getLicense());
        TravelDrivewayEntity travelDrivewayEntity = travelDrivewayMapper.selectById(travelDetailRequestDto.getId());

        travelDrivewayDetailVo.setIEFlag(travelDrivewayEntity.getIEFlag());
        travelDrivewayDetailVo.setDeptName(travelDrivewayEntity.getSupervisoryObject());
        travelDrivewayDetailVo.setCustomsCode(travelDrivewayEntity.getCustomsCode());
        travelDrivewayDetailVo.setLicense(travelDrivewayEntity.getRegulatoryObject());
        travelDrivewayDetailVo.setRCount(travelDrivewayEntity.getRcount());
        travelDrivewayDetailVo.setVeFrom(license);
        travelDrivewayDetailVo.setStartTime(travelDrivewayEntity.getStartTime());
        travelDrivewayDetailVo.setEndTime(travelDrivewayEntity.getEndTime());

        return travelDrivewayDetailVo;
    }

    @Override
    public TravelSplashedVo queryTravelDrivewaySplashed(TravelDetailRequestDto travelDetailRequestDto) {
        List<PassengerVehicle> passengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto);
        if (!passengerVehicles.isEmpty()){
            List<TravelResponseDetailVo> travelResponseDetailVos = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(passengerVehicles);

            /**按照进出境入场时间进行分配*/
            for (TravelResponseDetailVo vo : travelResponseDetailVos) {
                vo.setScatterTime(vo.getIETime());
                vo.setScatterYaxis(vo.getCustomsCode()+"-"+vo.getDutyDept());
            }

            /**封装返回结果*/
            TravelSplashedVo travelSplashedVo = new TravelSplashedVo();
            travelSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTimeTravel(travelResponseDetailVos));
            travelSplashedVo.setStartTime(travelDetailRequestDto.getStartTime());
            travelSplashedVo.setEndTime(travelDetailRequestDto.getEndTime());

            return travelSplashedVo;
        }else {
            log.info("查询数据为空！");
            return new TravelSplashedVo();
        }
    }

    @Override
    public List<TravelPassOutVo> queryTravelDrivewayPassOut(TravelDetailRequestDto travelDetailRequestDto) {
        List<PassengerVehicle> passengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto);
        if (!passengerVehicles.isEmpty()) {
            List<TravelPassOutVo> travelResponseDetailVos = TravelDetailConvertor.INSTANCE.mapTravelPassOutToVo(passengerVehicles);
            travelResponseDetailVos.get(0).setTimeDiff("0");
            travelResponseDetailVos.get(0).setType(travelResponseDetailVos.get(0).getFlag().equals("E") ? "外" : "内");

            // 计算停留时长及赋值境内境外
            for (int i = 1; i < travelResponseDetailVos.size(); i++) {
                TravelPassOutVo current = travelResponseDetailVos.get(i);
                TravelPassOutVo previous = travelResponseDetailVos.get(i - 1);

                Duration duration = Duration.between(previous.getIETime(), current.getIETime());
                long days = duration.toDays();
                long hours = duration.toHoursPart();
                long minutes = duration.toMinutesPart();

                current.setTimeDiff(days + "天" + hours + "小时" + minutes + "分钟");
                current.setType(current.getFlag().equals("E") ? "外" : "内");
            }

            return travelResponseDetailVos;
        } else {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }
    }
}
