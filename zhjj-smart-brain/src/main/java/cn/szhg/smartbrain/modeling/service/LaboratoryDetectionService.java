package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface LaboratoryDetectionService {
    /**
     *
     * @param page
     * @param LaboratoryDetectionRequestDto
     * @return
     */
    Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getLaboratoryDetectionTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createLabDeteEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    CheckDetailResponseVo queryLaboratoryDetectionDetail(CheckDetailRequestDto checkDetailRequestDto);
}
