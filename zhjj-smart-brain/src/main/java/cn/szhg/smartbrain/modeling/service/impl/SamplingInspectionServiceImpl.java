package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.SamplingInspectionEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.SamplingInspectionMapper;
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
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, SamplingInspectionRequestDto samplingInspectionRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(samplingInspectionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return samplingInspectionMapper.querySamplingInspectionOther(page,samplingInspectionRequestDto,activeList,customsCodeList);
        }else {
            return samplingInspectionMapper.querySamplingInspection(page, samplingInspectionRequestDto,customsCodeList);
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
        SamplingInspectionEntity samplingInspectionEntity = samplingInspectionMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(samplingInspectionEntity.getCustomsCode(),samplingInspectionEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(samplingInspectionEntity.getEntityName());
        allCluesEntityNew.setEntityType(samplingInspectionEntity.getEntityType());
        allCluesEntityNew.setAscription(samplingInspectionEntity.getCheckDeptName()+" "+samplingInspectionEntity.getCheckPerson());

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> querySamplingInspectionDetail(AnimalPlantDetailRequestDto animalPlantDetailRequestDto) {
        animalPlantDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(animalPlantDetailRequestDto.getEntityType()));
        return animalPlantFacadeService.selectSamplingInspectionDetail(animalPlantDetailRequestDto).getDatas();
    }
}
