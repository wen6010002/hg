package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.travel.DrivewayFocusEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DrivewayFocusMapper;
import cn.szhg.smartbrain.modeling.service.DrivewayFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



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

        QueryWrapper<DrivewayFocusEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        DrivewayFocusEntity drivewayFocusEntity = drivewayFocusMapper.selectOne(queryWrapper);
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
        QueryWrapper<DrivewayFocusEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", travelDetailRequestDto.getId());
        DrivewayFocusEntity drivewayFocusEntity = drivewayFocusMapper.selectOne(queryWrapper);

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

}
