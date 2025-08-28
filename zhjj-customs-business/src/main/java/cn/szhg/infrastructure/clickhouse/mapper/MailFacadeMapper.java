package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface MailFacadeMapper{

    List<MailDetailResponseVo> selectMailFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<MailFocusStatisticsVo> selectMailFocusStatistics(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);
}
