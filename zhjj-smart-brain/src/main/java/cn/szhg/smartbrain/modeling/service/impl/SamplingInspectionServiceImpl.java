package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.animalplant.SamplingInspectionEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.SamplingInspectionMapper;
import cn.szhg.smartbrain.modeling.service.SamplingInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.SamplingInspectionVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class SamplingInspectionServiceImpl implements SamplingInspectionService {

    @Autowired
    private SamplingInspectionMapper samplingInspectionMapper;

    @Autowired
    private AnimalPlantFacadeService animalPlantFacadeService;

    @Override
    public Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, SamplingInspectionRequestDto SamplingInspectionRequestDto) {
        if (SamplingInspectionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return samplingInspectionMapper.querySamplingInspectionOther(page,SamplingInspectionRequestDto,activeList);
        } else if (SamplingInspectionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return samplingInspectionMapper.querySamplingInspectionOther(page,SamplingInspectionRequestDto,activeList);
        }else {
            return samplingInspectionMapper.querySamplingInspection(page, SamplingInspectionRequestDto);
        }
    }

    @Override
    public DataTopVo getSamplingInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(samplingInspectionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(samplingInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(samplingInspectionMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        SamplingInspectionEntity samplingInspectionEntity = samplingInspectionMapper.selectById(problemId);
        allCluesEntityNew.setClueId(samplingInspectionEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(samplingInspectionEntity.getActive());
        allCluesEntityNew.setEntityName(samplingInspectionEntity.getEntityName());
        allCluesEntityNew.setEntityType(samplingInspectionEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(samplingInspectionEntity.getCustomsCode());
        allCluesEntityNew.setAscription(samplingInspectionEntity.getCheckDeptName()+" "+samplingInspectionEntity.getCheckPerson());
        allCluesEntityNew.setStartTime(" ");
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> querySamplingInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeService.selectSamplingInspectionDetail(animalPlantDetailRequestDto);
    }
}
