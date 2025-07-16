package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.api.customsbusiness.vo.check.HitNotCheckInformationVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface HitNotCheckService {
    /**
     *
     * @param page
     * @param hitNotCheckRequestDto
     * @return
     */
    Page<HitNotCheckVo> queryHitNotCheck(Page<HitNotCheckRequestDto> page, HitNotCheckRequestDto hitNotCheckRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getHitNotCheckTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createHitEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> queryHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    CheckSplashedVo queryHitNotCheckSplashed(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    CheckCustomInformationVo queryHitNotCheckCustomInformation(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<HitNotCheckInformationVo> queryHitNotCheckCheckInformation(CheckDetailRequestDto checkDetailRequestDto);
}
