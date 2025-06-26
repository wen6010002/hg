package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.travel.TravelDrivewayEntity;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelDrivewayMapper;
import cn.szhg.smartbrain.modeling.service.TravelDrivewayService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.TravelDrivewayDetailVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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
}
