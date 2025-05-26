package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.ControlDeleteOrderEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ControlDeleteOrderMapper;
import cn.szhg.smartbrain.modeling.service.ControlDeleteOrderService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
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
public class ControlDeleteOrderServiceImpl implements ControlDeleteOrderService {

    @Autowired
    private ControlDeleteOrderMapper controlDeleteOrderMapper;

    @Override
    public Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, ControlDeleteOrderRequestDto controlDeleteOrderRequestDto) {
        if (controlDeleteOrderRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return controlDeleteOrderMapper.queryControlDeleteOrderOther(page,controlDeleteOrderRequestDto,activeList);
        } else if (controlDeleteOrderRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return controlDeleteOrderMapper.queryControlDeleteOrderOther(page,controlDeleteOrderRequestDto,activeList);
        }else {
            return controlDeleteOrderMapper.queryControlDeleteOrder(page, controlDeleteOrderRequestDto);
        }
    }

    @Override
    public DataTopVo getControlDeleteOrderTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(controlDeleteOrderMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(controlDeleteOrderMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(controlDeleteOrderMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createConDelEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<ControlDeleteOrderEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        ControlDeleteOrderEntity controlDeleteOrderEntity = controlDeleteOrderMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(controlDeleteOrderEntity.getId());
        allCluesEntityNew.setIEFlag(controlDeleteOrderEntity.getIEFlag());
        allCluesEntityNew.setStatus(controlDeleteOrderEntity.getActive());
        allCluesEntityNew.setEntityName(controlDeleteOrderEntity.getEntryId());
        allCluesEntityNew.setEntityType("报关单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(controlDeleteOrderEntity.getCustomsCode());
        allCluesEntityNew.setAscription(controlDeleteOrderEntity.getUserCode() + " " + controlDeleteOrderEntity.getUserName());
        allCluesEntityNew.setStartTime(controlDeleteOrderEntity.getOpTime().toString());
        allCluesEntityNew.setEndTime(controlDeleteOrderEntity.getReleaseTime().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(getUUIDWithoutDashes());
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
