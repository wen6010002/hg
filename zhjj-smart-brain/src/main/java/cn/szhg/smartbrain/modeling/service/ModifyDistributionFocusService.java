package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckInsApprovalVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.VirtualLocalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ModifyDistributionFocusService {


    Page<ModifyDistributionFocusVo> queryModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto);

    DataTopVo getModifyDistributionFocusTop();

    AllCluesEntity createModifyEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<CheckDetailResponseVo> queryModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    List<VirtualLocalVo> queryModifyDistributionFocusVirtual(CheckDetailRequestDto checkDetailRequestDto);

    CheckSplashedVo queryModifyDistributionFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);

    CheckCustomInformationVo queryModifyDistributionFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto);

    List<CheckInsApprovalVo> queryModifyDistributionFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto);
}
