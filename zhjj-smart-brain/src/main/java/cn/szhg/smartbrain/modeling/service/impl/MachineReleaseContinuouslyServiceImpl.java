package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.image.MachineReleaseContinuouslyEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MachineReleaseContinuouslyMapper;
import cn.szhg.smartbrain.modeling.service.MachineReleaseContinuouslyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class MachineReleaseContinuouslyServiceImpl implements MachineReleaseContinuouslyService {

    @Autowired
    private MachineReleaseContinuouslyMapper machineReleaseContinuouslyMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<MachineReleaseContinuouslyVo> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto) {
        if (MachineReleaseContinuouslyRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,MachineReleaseContinuouslyRequestDto,activeList);
        } else if (MachineReleaseContinuouslyRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,MachineReleaseContinuouslyRequestDto,activeList);
        }else {
            return machineReleaseContinuouslyMapper.selectMachineReleaseContinuously(page,MachineReleaseContinuouslyRequestDto);
        }
    }

    @Override
    public DataTopVo getMachineReleaseContinuouslyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(machineReleaseContinuouslyMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(machineReleaseContinuouslyMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createMaReEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        MachineReleaseContinuouslyEntity machineReleaseContinuouslyEntity = machineReleaseContinuouslyMapper.selectById(problemId);
        allCluesEntityNew.setClueId(machineReleaseContinuouslyEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(machineReleaseContinuouslyEntity.getActive());
        allCluesEntityNew.setEntityName(machineReleaseContinuouslyEntity.getEntityName());
        allCluesEntityNew.setEntityType(machineReleaseContinuouslyEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(machineReleaseContinuouslyEntity.getCustomsCode());
        allCluesEntityNew.setAscription(machineReleaseContinuouslyEntity.getPersonId()+ " "+ machineReleaseContinuouslyEntity.getPersonName());
        allCluesEntityNew.setStartTime(machineReleaseContinuouslyEntity.getStartTime());
        allCluesEntityNew.setEndTime(machineReleaseContinuouslyEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<MachineReleaseContinuouslyDetailVo> queryMachineReleaseContinuouslyDetail(String id) {
        return machineReleaseContinuouslyMapper.queryMachineReleaseContinuouslyDetail(id);
    }

}
