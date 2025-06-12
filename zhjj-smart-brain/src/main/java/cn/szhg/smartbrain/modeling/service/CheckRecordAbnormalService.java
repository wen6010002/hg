package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface CheckRecordAbnormalService {

    Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto);

    DataTopVo getCheckRecordAbnormalTop();

    AllCluesEntity createCheckRaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<CheckDetailResponseVo> queryCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto);
}
