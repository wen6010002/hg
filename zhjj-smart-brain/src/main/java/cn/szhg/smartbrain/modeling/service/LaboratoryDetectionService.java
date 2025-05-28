package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface LaboratoryDetectionService {

    Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto);

    DataTopVo getLaboratoryDetectionTop();

    AllCluesEntity createLabDeteEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
