package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.travel.DrivewayFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DrivewayFocusMapper;
import cn.szhg.smartbrain.modeling.service.DrivewayFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.*;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.dropDuplicatesTravelForRecord;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.processDuplicatesAndSetOnlyKey;


@Service
@Slf4j
public class DrivewayFocusServiceImpl implements DrivewayFocusService {

    @Autowired
    private DrivewayFocusMapper drivewayFocusMapper;

    @Autowired
    private TravelFacadeService travelFacadeService;

    @Override
    public Page<DrivewayFocusVo> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, DrivewayFocusRequestDto DrivewayFocusRequestDto) {
        if (DrivewayFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return drivewayFocusMapper.selectDrivewayFocusOther(page,DrivewayFocusRequestDto,activeList);
        } else if (DrivewayFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return drivewayFocusMapper.selectDrivewayFocusOther(page,DrivewayFocusRequestDto,activeList);
        }else {
            return drivewayFocusMapper.selectDrivewayFocus(page,DrivewayFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getDrivewayFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(drivewayFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(drivewayFocusMapper.selectCarsNum());
            dataTopVoNew.setPersonNum(drivewayFocusMapper.selectPersonNum());


            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createDriveFocusEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        DrivewayFocusEntity drivewayFocusEntity = drivewayFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(drivewayFocusEntity.getId());
        allCluesEntityNew.setIEFlag(drivewayFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(drivewayFocusEntity.getActive());
        allCluesEntityNew.setEntityName(drivewayFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(drivewayFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(drivewayFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(drivewayFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(drivewayFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(drivewayFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public DrivewayFocusDetailVo queryDrivewayFocusDetail(TravelDetailRequestDto travelDetailRequestDto) {
        DrivewayFocusDetailVo drivewayFocusDetailVo = new DrivewayFocusDetailVo();

        String license = travelFacadeService.selectLicense(travelDetailRequestDto.getLicense());
        DrivewayFocusEntity drivewayFocusEntity = drivewayFocusMapper.selectById(travelDetailRequestDto.getId());

        drivewayFocusDetailVo.setIEFlag(drivewayFocusEntity.getIEFlag());
        drivewayFocusDetailVo.setDeptName(drivewayFocusEntity.getSupervisoryObject());
        drivewayFocusDetailVo.setCustomsCode(drivewayFocusEntity.getCustomsCode());
        drivewayFocusDetailVo.setLicense(drivewayFocusEntity.getRegulatoryObject());
        drivewayFocusDetailVo.setDeptChkCount(drivewayFocusEntity.getRcountCheck());
        drivewayFocusDetailVo.setPersonChkCount(drivewayFocusEntity.getRscountCheck());
        drivewayFocusDetailVo.setConcentration(drivewayFocusEntity.getConcentration());
        drivewayFocusDetailVo.setVeFrom(license);
        drivewayFocusDetailVo.setStartTime(drivewayFocusEntity.getStartTime());
        drivewayFocusDetailVo.setEndTime(drivewayFocusEntity.getEndTime());

        return drivewayFocusDetailVo;
    }

    @Override
    public TravelSplashedVo queryDrivewayFocusSplashed(TravelDetailRequestDto travelDetailRequestDto) {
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
    public List<TravelPassOutVo> queryDrivewayFocusPassOut(TravelDetailRequestDto travelDetailRequestDto) {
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

    @Override
    public List<CheckStatisticsVo> queryTravelStatistics(TravelDetailRequestDto travelDetailRequestDto) {
        /** 筛选当前车辆*/
        List<PassengerVehicle> passengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto);
        List<TravelResponseDetailVo> travelResponseDetailVos = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(passengerVehicles);
        if (!travelResponseDetailVos.isEmpty()){
            /** 筛选全部企业*/
            travelDetailRequestDto.setLicense("");
            List<PassengerVehicle> passengerVehicleAll = travelFacadeService.selectTravelDetail(travelDetailRequestDto);
            List<TravelResponseDetailVo> travelResponseDetailVoAll = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(passengerVehicleAll);


            /** 当人员类型是审批科长*/
            if (travelDetailRequestDto.getPersonType().contains(ParamsType.EXAMINE.getCode())) {
                List<TravelResponseDetailVo> passengerVehicleList = new ArrayList<>(travelResponseDetailVos);
                List<TravelResponseDetailVo> passengerVehicleAllList = new ArrayList<>(travelResponseDetailVoAll);

                List<TravelResponseDetailVo> DropDuplicatesVehicleList = dropDuplicatesTravelForRecord(passengerVehicleList);
                List<TravelResponseDetailVo> DropDuplicatesVehicleAllList = dropDuplicatesTravelForRecord(passengerVehicleAllList);

                /** 统一分组单位*/
                for (TravelResponseDetailVo vo : DropDuplicatesVehicleList) {
                    vo.setOnlyPerson(vo.getChief());
                }
                for (TravelResponseDetailVo vo : DropDuplicatesVehicleAllList) {
                    vo.setOnlyPerson(vo.getChief());
                }
                /** 统计当前企业的数据*/
                Map<String, CheckStatisticsVo> statisticsMap = groupAndCountTravel(DropDuplicatesVehicleList);
                /** 统计全部企业的数据*/
                Map<String, CheckStatisticsVo> allStatisticsMap = groupAndCountTravel(DropDuplicatesVehicleAllList);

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
                List<TravelResponseDetailVo> travelDetailResponseDuplicates = splitAndAddOnlyNameTravel(travelResponseDetailVos);
                List<TravelResponseDetailVo> travelDetailAllResponseDuplicates = splitAndAddOnlyNameTravel(travelResponseDetailVoAll);

                List<TravelResponseDetailVo> DropDuplicatesVehicleList = dropDuplicatesTravelForRecord(travelDetailResponseDuplicates);
                List<TravelResponseDetailVo> DropDuplicatesVehicleAllList = dropDuplicatesTravelForRecord(travelDetailAllResponseDuplicates);

                /** 统计当前企业的数据*/
                Map<String, CheckStatisticsVo> statisticsMap = groupAndCountTravel(DropDuplicatesVehicleList);
                /** 统计全部企业的数据*/
                Map<String, CheckStatisticsVo> allStatisticsMap = groupAndCountTravel(DropDuplicatesVehicleAllList);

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

}
