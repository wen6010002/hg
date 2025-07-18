package cn.szhg.facade;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.MailFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.infrastructure.clickhouse.mapper.CheckFacadeMapper;
import cn.szhg.infrastructure.clickhouse.mapper.MailFacadeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * clickhouse邮件查验通用查询
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class MailFacadeServiceImpl implements MailFacadeService {

    @Autowired
    private MailFacadeMapper mailFacadeMapper;

    @Override
    public List<MailDetailResponseVo> selectMailFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return mailFacadeMapper.selectMailFocusDetail(checkDetailRequestDto);
    }

    @Override
    public List<MailFocusStatisticsVo> selectMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        return mailFacadeMapper.selectMailFocusStatistics(checkDetailRequestDto);
    }
}
