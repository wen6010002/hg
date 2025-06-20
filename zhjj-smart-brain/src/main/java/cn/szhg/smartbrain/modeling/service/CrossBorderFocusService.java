package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import cn.szhg.smartbrain.modeling.vo.cross.overview.CrossCheckSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface CrossBorderFocusService {

    Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto CrossBorderFocusRequestDto);

    DataTopVo getCrossBorderFocusTop();

    AllCluesEntity createBorderEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<CrossFocusDetailResponseVo> queryCrossBorderFocusDetail(CrossDetailRequestDto crossDetailRequestDto);

    CrossCheckSplashedVo queryCrossBorderFocusSplashed(CrossDetailRequestDto crossDetailRequestDto);
}
