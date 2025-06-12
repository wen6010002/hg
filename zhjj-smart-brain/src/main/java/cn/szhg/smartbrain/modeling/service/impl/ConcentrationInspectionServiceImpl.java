package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConcentrationInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.ConcentrationInspectionEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ConcentrationInspectionMapper;
import cn.szhg.smartbrain.modeling.service.ConcentrationInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConcentrationInspectionVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class ConcentrationInspectionServiceImpl implements ConcentrationInspectionService {

    @Autowired
    private ConcentrationInspectionMapper concentrationInspectionMapper;

    @Autowired
    private AnimalPlantFacadeService animalPlantFacadeService;

    @Override
    public Page<ConcentrationInspectionVo> queryConcentrationInspection(Page<ConcentrationInspectionRequestDto> page, ConcentrationInspectionRequestDto ConcentrationInspectionRequestDto) {
        if (ConcentrationInspectionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return concentrationInspectionMapper.queryConcentrationInspectionOther(page,ConcentrationInspectionRequestDto,activeList);
        } else if (ConcentrationInspectionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return concentrationInspectionMapper.queryConcentrationInspectionOther(page,ConcentrationInspectionRequestDto,activeList);
        }else {
            return concentrationInspectionMapper.queryConcentrationInspection(page, ConcentrationInspectionRequestDto);
        }
    }

    @Override
    public DataTopVo getConcentrationInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(concentrationInspectionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(concentrationInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(concentrationInspectionMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        ConcentrationInspectionEntity ConcentrationInspectionEntity = concentrationInspectionMapper.selectById(problemId);
        allCluesEntityNew.setClueId(ConcentrationInspectionEntity.getId());
        allCluesEntityNew.setIEFlag(ConcentrationInspectionEntity.getIEFlag());
        allCluesEntityNew.setStatus(ConcentrationInspectionEntity.getActive());
        allCluesEntityNew.setEntityName(ConcentrationInspectionEntity.getEntityName());
        allCluesEntityNew.setEntityType(ConcentrationInspectionEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(ConcentrationInspectionEntity.getCustomsCode());
        allCluesEntityNew.setAscription(ConcentrationInspectionEntity.getDutyDept());
        allCluesEntityNew.setStartTime(ConcentrationInspectionEntity.getStartTime());
        allCluesEntityNew.setEndTime(ConcentrationInspectionEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryConcentrationInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeService.selectConcentrationInspectionDetail(animalPlantDetailRequestDto);
    }
}
