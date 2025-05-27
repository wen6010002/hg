package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface MailCrossBorderFocusService {

    Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto);

    DataTopVo getMailCrossBorderFocusTop();

    AllCluesEntity createMailEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
