package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface HitNotCheckService {
    Page<HitNotCheckVo> queryHitNotCheck(Page<HitNotCheckRequestDto> page, HitNotCheckRequestDto hitNotCheckRequestDto);

    DataTopVo getHitNotCheckTop();

    AllCluesEntity createHitEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson);

    List<CheckDetailResponseVo> queryHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto);
}
