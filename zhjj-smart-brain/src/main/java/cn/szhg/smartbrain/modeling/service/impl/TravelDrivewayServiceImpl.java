package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.travel.TravelDrivewayEntity;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelDrivewayMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.TravelDrivewayService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.TravelDrivewayDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class TravelDrivewayServiceImpl implements TravelDrivewayService {

    private final TravelDrivewayMapper travelDrivewayMapper;
    private final TravelFacadeService travelFacadeService;
    private final ModelPublicService modelPublicService;

    @Override
    public Page<TravelDrivewayVo> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, TravelDrivewayRequestDto travelDrivewayRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(travelDrivewayRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return travelDrivewayMapper.queryTravelDrivewayOther(page,travelDrivewayRequestDto,activeList);
        }else {
            return travelDrivewayMapper.queryTravelDriveway(page, travelDrivewayRequestDto);
        }
    }

    @Override
    public DataTopVo getTravelDrivewayTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(travelDrivewayMapper.selectCount(
                    new LambdaQueryWrapper<TravelDrivewayEntity>()
                            .eq(TravelDrivewayEntity::getActive, 1)
            ));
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
        if (CollUtil.isNotEmpty(passengerVehicles)){
            List<TravelResponseDetailVo> travelResponseDetailVos = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(passengerVehicles);

            /* 按照进出境入场时间进行分配*/
            for (TravelResponseDetailVo vo : travelResponseDetailVos) {
                vo.setScatterTime(vo.getIETime());
                vo.setScatterYaxis(vo.getCustomsCode()+"-"+vo.getDutyDept());
            }

            /* 封装返回结果*/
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
        if (CollUtil.isNotEmpty(passengerVehicles)) {
            List<TravelPassOutVo> travelResponseDetailVos = TravelDetailConvertor.INSTANCE.mapTravelPassOutToVo(passengerVehicles);
            travelResponseDetailVos.get(0).setTimeDiff("0");
            travelResponseDetailVos.get(0).setType(travelResponseDetailVos.get(0).getFlag().equals("E") ? "外" : "内");

            /* 计算停留时长及赋值境内境外 */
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
