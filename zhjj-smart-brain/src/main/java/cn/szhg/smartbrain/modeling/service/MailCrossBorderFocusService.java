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

    Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto);

    DataTopVo getMailCrossBorderFocusTop();

    AllCluesEntity createMailEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<MailDetailResponseVo> queryMailCrossBorderFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    List<MailFocusStatisticsVo> queryMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto);

    MailCheckSplashedVo queryMailFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);
}
