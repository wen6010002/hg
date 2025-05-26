package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface CheckRecordAbnormalService {

    Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto);

    DataTopVo getCheckRecordAbnormalTop();

    AllCluesEntity createCheckRaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
