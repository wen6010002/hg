package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.SamplingInspectionEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.SamplingInspectionMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.SamplingInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.SamplingInspectionVo;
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
public class SamplingInspectionServiceImpl implements SamplingInspectionService {

    private final SamplingInspectionMapper samplingInspectionMapper;
    private final AnimalPlantFacadeService animalPlantFacadeService;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, SamplingInspectionRequestDto samplingInspectionRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(samplingInspectionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return samplingInspectionMapper.querySamplingInspectionOther(page,samplingInspectionRequestDto,activeList);
        }else {
            return samplingInspectionMapper.querySamplingInspection(page, samplingInspectionRequestDto);
        }
    }

    @Override
    public DataTopVo getSamplingInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(samplingInspectionMapper.selectCount(
                    new LambdaQueryWrapper<SamplingInspectionEntity>()
                            .eq(SamplingInspectionEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(samplingInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(samplingInspectionMapper.selectCount(null));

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
