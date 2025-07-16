package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface PassValidityService {
    /**
     *
     * @param page
     * @param PassValidityRequestDto
     * @return
     */
    Page<PassValidityVo> queryPassValidity(Page<PassValidityRequestDto> page, PassValidityRequestDto PassValidityRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getPassValidityTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createPaAnaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
