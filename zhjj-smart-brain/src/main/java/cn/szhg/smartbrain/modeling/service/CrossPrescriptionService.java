package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface CrossPrescriptionService {

    Page<CrossPrescriptionVo> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, CrossPrescriptionRequestDto CrossPrescriptionRequestDto);

    DataTopVo getCrossPrescriptionTop();

    AllCluesEntity createPrescriptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
