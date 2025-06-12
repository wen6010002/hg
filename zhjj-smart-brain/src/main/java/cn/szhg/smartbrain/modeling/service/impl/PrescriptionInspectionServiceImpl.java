package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.animalplant.PrescriptionInspectionEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PrescriptionInspectionMapper;
import cn.szhg.smartbrain.modeling.service.PrescriptionInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class PrescriptionInspectionServiceImpl implements PrescriptionInspectionService {

    @Autowired
    private PrescriptionInspectionMapper prescriptionInspectionMapper;

    @Autowired
    private AnimalPlantFacadeService animalPlantFacadeService;

    @Override
    public Page<PrescriptionInspectionVo> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto) {
        if (PrescriptionInspectionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return prescriptionInspectionMapper.queryPrescriptionInspectionOther(page,PrescriptionInspectionRequestDto,activeList);
        } else if (PrescriptionInspectionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return prescriptionInspectionMapper.queryPrescriptionInspectionOther(page,PrescriptionInspectionRequestDto,activeList);
        }else {
            return prescriptionInspectionMapper.queryPrescriptionInspection(page, PrescriptionInspectionRequestDto);
        }
    }

    @Override
    public DataTopVo getPrescriptionInspectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(prescriptionInspectionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(prescriptionInspectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(prescriptionInspectionMapper.selectPersonNum());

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
