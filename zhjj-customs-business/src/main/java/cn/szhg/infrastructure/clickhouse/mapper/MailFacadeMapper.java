package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.entity.HeadManifestExamEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface MailFacadeMapper{

    List<MailDetailResponseVo> selectMailFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);
}
