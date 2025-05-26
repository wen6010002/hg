package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.travel.TravelHallEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelHallMapper;
import cn.szhg.smartbrain.modeling.service.TravelHallService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static cn.szhg.smartbrain.home.untils.UUIDUtils.getUUIDWithoutDashes;

@Service
@Slf4j
public class TravelHallServiceImpl implements TravelHallService {

    @Autowired
    private TravelHallMapper travelHallMapper;
    @Override
    public Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, TravelHallRequestDto TravelHallRequestDto) {
        if (TravelHallRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return travelHallMapper.queryTravelHallOther(page,TravelHallRequestDto,activeList);
        } else if (TravelHallRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return travelHallMapper.queryTravelHallOther(page,TravelHallRequestDto,activeList);
        }else {
            return travelHallMapper.queryTravelHall(page, TravelHallRequestDto);
        }
    }

    @Override
    public DataTopVo getTravelHallTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(travelHallMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(travelHallMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(travelHallMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createHallEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<TravelHallEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        TravelHallEntity travelHallEntity = travelHallMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(travelHallEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(travelHallEntity.getActive());
        allCluesEntityNew.setEntityName(travelHallEntity.getMembers());
        allCluesEntityNew.setEntityType("旅客团伙");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(travelHallEntity.getCustomsCode());
        allCluesEntityNew.setAscription(travelHallEntity.getDutyDept());
        allCluesEntityNew.setStartTime(travelHallEntity.getStartTime().toString());
        allCluesEntityNew.setEndTime(travelHallEntity.getEndTime().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(getUUIDWithoutDashes());
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
