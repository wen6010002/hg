package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConsistencyInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.ConsistencyInspectionEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ConsistencyInspectionMapper;
import cn.szhg.smartbrain.modeling.service.ConsistencyInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConsistencyInspectionVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class ConsistencyInspectionServiceImpl implements ConsistencyInspectionService {

    @Autowired
    private ConsistencyInspectionMapper consistencyInspectionMapper;

    @Autowired
    private AnimalPlantFacadeService animalPlantFacadeService;

    @Override
    public Page<ConsistencyInspectionVo> queryConsistencyInspection(Page<ConsistencyInspectionRequestDto> page, ConsistencyInspectionRequestDto ConsistencyInspectionRequestDto) {
        if (ConsistencyInspectionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return consistencyInspectionMapper.queryConsistencyInspectionOther(page,ConsistencyInspectionRequestDto,activeList);
        } else if (ConsistencyInspectionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return consistencyInspectionMapper.queryConsistencyInspectionOther(page,ConsistencyInspectionRequestDto,activeList);
        }else {
            return consistencyInspectionMapper.queryConsistencyInspection(page, ConsistencyInspectionRequestDto);
        }
    }

    @Override
    public DataTopVo getConsistencyInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(consistencyInspectionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(consistencyInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(consistencyInspectionMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        ConsistencyInspectionEntity ConsistencyInspectionEntity = consistencyInspectionMapper.selectById(problemId);
        allCluesEntityNew.setClueId(ConsistencyInspectionEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(ConsistencyInspectionEntity.getActive());
        allCluesEntityNew.setEntityName(ConsistencyInspectionEntity.getEntityName());
        allCluesEntityNew.setEntityType(ConsistencyInspectionEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(ConsistencyInspectionEntity.getCustomsCode());
        allCluesEntityNew.setAscription(ConsistencyInspectionEntity.getCheckDeptName()+" "+ConsistencyInspectionEntity.getSupervisoryObject());
        allCluesEntityNew.setStartTime(ConsistencyInspectionEntity.getStartTime());
        allCluesEntityNew.setEndTime(ConsistencyInspectionEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryConsistencyInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeService.selectConsistencyInspectionDetail(animalPlantDetailRequestDto);
    }
}
