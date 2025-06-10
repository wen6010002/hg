package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MachineReleaseContinuouslyService {

    Page<MachineReleaseContinuouslyVo> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto);

    DataTopVo getMachineReleaseContinuouslyTop();

    AllCluesEntity createMaReEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<MachineReleaseContinuouslyDetailVo> queryMachineReleaseContinuouslyDetail(String id);
}
