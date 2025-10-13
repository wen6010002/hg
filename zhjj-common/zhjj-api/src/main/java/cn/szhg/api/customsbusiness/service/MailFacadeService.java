package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.base.response.MultiResponse;


/**
 * @author taosen
 */
public interface MailFacadeService {


    /**
     * 获取邮件查验集中度模型详情数据
     */
    MultiResponse<MailDetailResponseVo> selectMailFocusDetail(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 获取邮件查验集中度模型总览页数据-查验/审批统计
     */
    MultiResponse<MailFocusStatisticsVo> selectMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto);

}
