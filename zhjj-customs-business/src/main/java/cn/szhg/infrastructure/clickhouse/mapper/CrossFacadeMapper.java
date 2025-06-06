package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CrossFacadeMapper {

    List<CrossDetailResponseVo> selectCrossFocusDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);
}
