package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.image.MachineRevertEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MachineRevertMapper;
import cn.szhg.smartbrain.modeling.service.MachineRevertService;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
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
public class MachineRevertServiceImpl implements MachineRevertService {

    private final MachineRevertMapper machineRevertMapper;
    private final CheckFacadeService checkFacadeService;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<MachineRevertVo> queryMachineRevert(Page<MachineRevertRequestDto> page, MachineRevertRequestDto machineRevertRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(machineRevertRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return machineRevertMapper.selectMachineRevertOther(page,machineRevertRequestDto,activeList);
        }else {
            return machineRevertMapper.selectMachineRevert(page,machineRevertRequestDto);
        }
    }

    @Override
    public DataTopVo getMachineRevertTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(machineRevertMapper.selectCount(
                    new LambdaQueryWrapper<MachineRevertEntity>()
                            .eq(MachineRevertEntity::getActive, 1)
            ));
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
