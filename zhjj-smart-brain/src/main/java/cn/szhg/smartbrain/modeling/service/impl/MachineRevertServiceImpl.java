package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.image.MachineRevertEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MachineRevertMapper;
import cn.szhg.smartbrain.modeling.service.MachineRevertService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class MachineRevertServiceImpl implements MachineRevertService {

    @Autowired
    private MachineRevertMapper machineRevertMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<MachineRevertVo> queryMachineRevert(Page<MachineRevertRequestDto> page, MachineRevertRequestDto MachineRevertRequestDto) {
        if (MachineRevertRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return machineRevertMapper.selectMachineRevertOther(page,MachineRevertRequestDto,activeList);
        } else if (MachineRevertRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return machineRevertMapper.selectMachineRevertOther(page,MachineRevertRequestDto,activeList);
        }else {
            return machineRevertMapper.selectMachineRevert(page,MachineRevertRequestDto);
        }
    }

    @Override
    public DataTopVo getMachineRevertTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(machineRevertMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(machineRevertMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createMaupEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        MachineRevertEntity machineRevertEntity = machineRevertMapper.selectById(problemId);
        allCluesEntityNew.setClueId(machineRevertEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(machineRevertEntity.getActive());
        allCluesEntityNew.setEntityName(machineRevertEntity.getEntityName());
        allCluesEntityNew.setEntityType(machineRevertEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(machineRevertEntity.getCustomsCode());
        allCluesEntityNew.setAscription(machineRevertEntity.getCheckChiefCode());
        allCluesEntityNew.setStartTime(machineRevertEntity.getProblemTime());
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<MachineRevertDetailVo> queryMachineRevertDetail(String id) {
        return machineRevertMapper.queryMachineRevertDetail(id);
    }

}
