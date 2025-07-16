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
    /**
     *
     * @param page
     * @param SamplingInspectionRequestDto
     * @return
     */
    Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, SamplingInspectionRequestDto SamplingInspectionRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getSamplingInspectionTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *
     * @param animalPlantDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> querySamplingInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

}
