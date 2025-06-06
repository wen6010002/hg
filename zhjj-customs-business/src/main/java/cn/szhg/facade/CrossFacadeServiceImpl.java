package cn.szhg.facade;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.service.MailFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.infrastructure.clickhouse.mapper.CrossFacadeMapper;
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
public class CrossFacadeServiceImpl implements CrossFacadeService {

    @Autowired
    private CrossFacadeMapper crossFacadeMapper;

    @Override
    public List<CrossDetailResponseVo> selectCrossFocusDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeMapper.selectCrossFocusDetail(crossDetailRequestDto);
    }
}
