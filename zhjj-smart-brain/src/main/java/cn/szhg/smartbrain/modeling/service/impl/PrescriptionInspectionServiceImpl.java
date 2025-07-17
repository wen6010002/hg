package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.PrescriptionInspectionEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PrescriptionInspectionMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.PrescriptionInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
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
public class PrescriptionInspectionServiceImpl implements PrescriptionInspectionService {

    private final PrescriptionInspectionMapper prescriptionInspectionMapper;
    private final AnimalPlantFacadeService animalPlantFacadeService;
    private final ModelPublicService modelPublicService;

    @Override
    public Page<PrescriptionInspectionVo> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, PrescriptionInspectionRequestDto prescriptionInspectionRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(prescriptionInspectionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return prescriptionInspectionMapper.queryPrescriptionInspectionOther(page,prescriptionInspectionRequestDto,activeList);
        }else {
            return prescriptionInspectionMapper.queryPrescriptionInspection(page, prescriptionInspectionRequestDto);
        }
    }

    @Override
    public DataTopVo getPrescriptionInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(prescriptionInspectionMapper.selectCount(
                    new LambdaQueryWrapper<PrescriptionInspectionEntity>()
                            .eq(PrescriptionInspectionEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(prescriptionInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(prescriptionInspectionMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        PrescriptionInspectionEntity prescriptionInspectionEntity = prescriptionInspectionMapper.selectById(problemId);
        allCluesEntityNew.setClueId(prescriptionInspectionEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(prescriptionInspectionEntity.getActive());
        allCluesEntityNew.setEntityName(prescriptionInspectionEntity.getEntityName());
        allCluesEntityNew.setEntityType(prescriptionInspectionEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(prescriptionInspectionEntity.getCustomsCode());
        allCluesEntityNew.setAscription(prescriptionInspectionEntity.getCheckDeptName()+" "+prescriptionInspectionEntity.getCheckPerson());
        allCluesEntityNew.setStartTime(" ");
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryPrescriptionInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeService.selectPrescriptionInspectionDetail(animalPlantDetailRequestDto);
    }
}
