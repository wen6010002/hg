package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;

import java.util.List;

/**
 * @author taosen
 */
public interface CrossFacadeService {


    /**
     * 获取跨境电商查验集中度模型详情数据
     */
    List<CrossDetailResponseVo> selectCrossFocusDetail(CrossDetailRequestDto crossDetailRequestDto);

}
