package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import cn.szhg.smartbrain.modeling.vo.mail.overview.MailCheckSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MailCrossBorderFocusService {
    /**
     *
     * @param page
     * @param MailCrossBorderFocusRequestDto
     * @return
     */
    Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getMailCrossBorderFocusTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createMailEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<MailDetailResponseVo> queryMailCrossBorderFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<MailFocusStatisticsVo> queryMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    MailCheckSplashedVo queryMailFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);
}
