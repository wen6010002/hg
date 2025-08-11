package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.travel.TravelHallEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelHallMapper;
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
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, TravelHallRequestDto travelHallRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(travelHallRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return travelHallMapper.queryTravelHallOther(page,travelHallRequestDto,activeList,customsCodeList);
        }else {
            return travelHallMapper.queryTravelHall(page, travelHallRequestDto,customsCodeList);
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
        TravelHallEntity travelHallEntity = travelHallMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(travelHallEntity.getCustomsCode(),travelHallEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(travelHallEntity.getMembers());
        allCluesEntityNew.setEntityType(ParamsType.PASSENGER_GANG.getCode());
        allCluesEntityNew.setAscription(travelHallEntity.getDutyDept());
        allCluesEntityNew.setStartTime(travelHallEntity.getStartTime());
        allCluesEntityNew.setEndTime(travelHallEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<TravelHallDetailVo> queryTravelHallDetail(TravelHallDetailDto travelHallDetailDto) {
        return travelFacadeService.selectTravelHall(travelHallDetailDto);
    }
}
