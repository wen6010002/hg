package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.travel.TravelHallEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelHallMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.TravelHallService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class TravelHallServiceImpl implements TravelHallService {

    private final TravelHallMapper travelHallMapper;
    private final TravelFacadeService travelFacadeService;
    private final ModelPublicService modelPublicService;

    @Override
    public Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, TravelHallRequestDto travelHallRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(travelHallRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return travelHallMapper.queryTravelHallOther(page,travelHallRequestDto,activeList);
        }else {
            return travelHallMapper.queryTravelHall(page, travelHallRequestDto);
        }
    }

    @Override
    public DataTopVo getTravelHallTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(travelHallMapper.selectCount(
                    new LambdaQueryWrapper<TravelHallEntity>()
                            .eq(TravelHallEntity::getActive, 1)
            ));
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

        TravelHallEntity travelHallEntity = travelHallMapper.selectById(problemId);
        allCluesEntityNew.setClueId(travelHallEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(travelHallEntity.getActive());
        allCluesEntityNew.setEntityName(travelHallEntity.getMembers());
        allCluesEntityNew.setEntityType("旅客团伙");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(travelHallEntity.getCustomsCode());
        allCluesEntityNew.setAscription(travelHallEntity.getDutyDept());
        allCluesEntityNew.setStartTime(travelHallEntity.getStartTime());
        allCluesEntityNew.setEndTime(travelHallEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<TravelHallDetailVo> queryTravelHallDetail(TravelHallDetailDto travelHallDetailDto) {
        return travelFacadeService.selectTravelHall(travelHallDetailDto);
    }
}
