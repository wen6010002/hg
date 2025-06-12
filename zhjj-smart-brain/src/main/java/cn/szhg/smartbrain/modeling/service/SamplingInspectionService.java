package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.SamplingInspectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface SamplingInspectionService {

    Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, SamplingInspectionRequestDto SamplingInspectionRequestDto);

    DataTopVo getSamplingInspectionTop();

    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<CheckDetailResponseVo> querySamplingInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

}
