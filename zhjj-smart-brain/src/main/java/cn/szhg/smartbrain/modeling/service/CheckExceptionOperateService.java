package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface CheckExceptionOperateService {

    Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, CheckExceptionOperateRequestDto CheckExceptionOperateRequestDto);

    DataTopVo getCheckExceptionOperateTop();

    AllCluesEntity createExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
