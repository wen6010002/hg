package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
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

    CrossPrescriptionDetailResponse queryCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto);

    Page<CrossPrescriptionDetailResponseVo> pageCrossPrescriptionDetail(Page<CrossDetailRequestDto> page, CrossDetailRequestDto crossDetailRequestDto);

    Page<CrossGoodsDetailResponseVo> pageCrossGoodsDetail(Page<CrossDetailRequestDto> page, CrossDetailRequestDto crossDetailRequestDto);
}
