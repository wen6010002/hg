package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.VirtualVo;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.VirtualLocalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface CheckFocusService {

    Page<CheckFocusVo> queryCheckFocus(Page<CheckFocusRequestDto> page, CheckFocusRequestDto checkFocusRequestDto);

    DataTopVo getCheckFocusTop();

    AllCluesEntity createCheckEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson);

    List<CheckDetailResponseVo> queryCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    List<VirtualLocalVo> queryVirtual(CheckDetailRequestDto checkDetailRequestDto);

    List<CheckStatisticsVo> queryCheckStatistics(CheckDetailRequestDto checkDetailRequestDto);

    CheckSplashedVo queryCheckFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);

//    CheckSplashedVo queryReassignment(CheckDetailRequestDto checkDetailRequestDto);

    CheckCustomInformationVo queryCheckFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto);
}
