package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;

import java.util.List;

/**
 * @author taosen
 */
public interface MailFacadeService {


    /**
     * 获取邮件查验集中度模型详情数据
     */
    List<MailDetailResponseVo> selectMailFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

}
