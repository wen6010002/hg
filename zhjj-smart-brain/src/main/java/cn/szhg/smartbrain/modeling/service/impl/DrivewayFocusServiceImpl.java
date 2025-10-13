package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.TravelDataVO;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import cn.szhg.api.smartbrain.vo.overview.TravelSplashedVo;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.travel.DrivewayFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DrivewayFocusMapper;
import cn.szhg.smartbrain.modeling.service.DrivewayFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.groupAndCountTravel;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameTravel;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.dropDuplicatesTravelForRecord;


@Service
@Slf4j
@RequiredArgsConstructor
public class DrivewayFocusServiceImpl implements DrivewayFocusService {

    private final DrivewayFocusMapper drivewayFocusMapper;
    private final TravelFacadeService travelFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;
    private final SysUserFacadeService sysUserFacadeService;




    @Override
    public Page<DrivewayFocusVo> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, DrivewayFocusRequestDto drivewayFocusRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(drivewayFocusRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return drivewayFocusMapper.selectDrivewayFocusOther(page,drivewayFocusRequestDto,activeList,customsCodeList);
        }else {
            return drivewayFocusMapper.selectDrivewayFocus(page,drivewayFocusRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getDrivewayFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(drivewayFocusMapper.selectCount(
                    new LambdaQueryWrapper<DrivewayFocusEntity>()
                            .eq(DrivewayFocusEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(drivewayFocusMapper.selectCarsNum());
            dataTopVoNew.setPersonNum(sysUserFacadeService.getCoveredPeopleNumber().getData());


            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createDriveFocusEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        DrivewayFocusEntity drivewayFocusEntity = drivewayFocusMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(drivewayFocusEntity.getCustomsCode(),drivewayFocusEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(drivewayFocusEntity.getIEFlag());
        allCluesEntityNew.setEntityName(drivewayFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(drivewayFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setAscription(drivewayFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(drivewayFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(drivewayFocusEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public DrivewayFocusDetailVo queryDrivewayFocusDetail(TravelDetailRequestDto travelDetailRequestDto) {
        DrivewayFocusDetailVo drivewayFocusDetailVo = new DrivewayFocusDetailVo();

        String license = travelFacadeService.selectLicense(travelDetailRequestDto.getLicence()).getData();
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
        List<PassengerVehicle> passengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(passengerVehicles)){
            List<TravelResponseDetailVo> travelResponseDetailVos = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(passengerVehicles);

            /*按照进出境入场时间进行分配*/
            for (TravelResponseDetailVo vo : travelResponseDetailVos) {
                vo.setScatterTime(vo.getIETime());
                vo.setScatterYaxis(vo.getCustomsCode()+"-"+vo.getDutyDept());
            }

            /*封装返回结果*/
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
        List<PassengerVehicle> passengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(passengerVehicles)) {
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
        // 查询当前企业数据
        List<PassengerVehicle> currentPassengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto).getDatas();
        List<TravelResponseDetailVo> currentList = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(currentPassengerVehicles);

        if (CollUtil.isEmpty(currentList)) {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }

        // 查询全部企业数据
        travelDetailRequestDto.setLicence("");
        List<PassengerVehicle> allPassengerVehicles = travelFacadeService.selectTravelDetail(travelDetailRequestDto).getDatas();
        List<TravelResponseDetailVo> allList = TravelDetailConvertor.INSTANCE.mapTravelDetailToVo(allPassengerVehicles);

        // 根据人员类型处理 onlyPerson 字段（统一处理）
        List<TravelResponseDetailVo> processedCurrentList = processPersonField(travelDetailRequestDto, new ArrayList<>(currentList));
        List<TravelResponseDetailVo> processedAllList = processPersonField(travelDetailRequestDto, new ArrayList<>(allList));

        // 去重
        List<TravelResponseDetailVo> dedupCurrentList = dropDuplicatesTravelForRecord(processedCurrentList);
        List<TravelResponseDetailVo> dedupAllList = dropDuplicatesTravelForRecord(processedAllList);

        // 分组统计
        Map<String, CheckStatisticsVo> currentMap = groupAndCountTravel(dedupCurrentList);
        Map<String, CheckStatisticsVo> allMap = groupAndCountTravel(dedupAllList);

        // 合并结果
        return mergeStatistics(travelDetailRequestDto,currentMap, allMap);
    }

    @Override
    public TravelDataVO getDriveFocusOverview(String id, String modelCode) {
        DrivewayFocusEntity drivewayFocusEntity = drivewayFocusMapper.selectById(id);
        if (ObjectUtil.isNull(drivewayFocusEntity)) {
            log.info("获取车道集中度总览数据为空！");
            return new TravelDataVO();
        }

        TravelDetailRequestDto dto = new TravelDetailRequestDto();
        dto.setLicence(drivewayFocusEntity.getRegulatoryObjectName());
        dto.setPersonName(drivewayFocusEntity.getSupervisoryObjectName());
        dto.setPersonType(drivewayFocusEntity.getSupervisoryObjectType());
        dto.setStartTime(drivewayFocusEntity.getStartTime());
        dto.setEndTime(drivewayFocusEntity.getEndTime());
        dto.setCustomsCode(drivewayFocusEntity.getCustomsCode());
        dto.setDeptName(drivewayFocusEntity.getDepartmentName());
        dto.setModelCode(modelCode);

        TravelDataVO travelDataVO = new TravelDataVO();
        travelDataVO.setCheckStatisticsVos(queryTravelStatistics(dto));
        travelDataVO.setTravelSplashedVo(queryDrivewayFocusSplashed(dto));
        travelDataVO.setTravelPassOutVos(queryDrivewayFocusPassOut(dto));
        return travelDataVO;
    }


    // 根据 personType 设置 onlyPerson
    private List<TravelResponseDetailVo> processPersonField(TravelDetailRequestDto dto, List<TravelResponseDetailVo> list) {
        if (dto.getPersonType().contains(ParamsType.EXAMINE.getCode())) {
            list.forEach(vo -> vo.setOnlyPerson(vo.getChief()));
            return list;
        } else {
            return splitAndAddOnlyNameTravel(list);
        }
    }

    // 合并当前企业与全部企业的统计数据
    private List<CheckStatisticsVo> mergeStatistics(TravelDetailRequestDto travelDetailRequestDto,
            Map<String, CheckStatisticsVo> currentMap,
            Map<String, CheckStatisticsVo> allMap) {

        return currentMap.values().stream()
                .map(currentVo -> {
                    String key = getGroupKey(travelDetailRequestDto,currentVo); // 使用实际分组 key
                    CheckStatisticsVo allVo = allMap.get(key);

                    if (allVo != null) {
                        currentVo.setCheckAllCount(allVo.getCheckCount());
                        currentVo.setCaughtAllCount(allVo.getCaughtCount());
                        currentVo.setCaughtAllRate(allVo.getCaughtRate());
                    } else {
                        // 安全兜底
                        currentVo.setCheckAllCount(0);
                        currentVo.setCaughtAllCount(0);
                        currentVo.setCaughtAllRate(0.0);
                    }
                    return currentVo;
                })
                .collect(Collectors.toList());
    }

    // 提取分组 key
    private String getGroupKey(TravelDetailRequestDto dto,CheckStatisticsVo vo) {
        if (dto.getPersonType().contains(ParamsType.EXAMINE.getCode())) {
            return vo.getChief() + "-" + vo.getDeptName();

        } else {
            return vo.getCheckPerson() + "-" + vo.getDeptName();

        }
    }

}
