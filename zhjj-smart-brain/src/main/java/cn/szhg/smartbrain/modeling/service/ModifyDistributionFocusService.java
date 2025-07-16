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

    /**
     *
     * @param page
     * @param modifyDistributionFocusRequestDto
     * @return
     */
    Page<ModifyDistributionFocusVo> queryModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getModifyDistributionFocusTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createModifyEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> queryModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<VirtualLocalVo> queryModifyDistributionFocusVirtual(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    CheckSplashedVo queryModifyDistributionFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    CheckCustomInformationVo queryModifyDistributionFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckInsApprovalVo> queryModifyDistributionFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto);
}
