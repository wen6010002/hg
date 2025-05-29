package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface PrescriptionInspectionService {

    Page<PrescriptionInspectionVo> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto);

    DataTopVo getPrescriptionInspectionTop();

    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
