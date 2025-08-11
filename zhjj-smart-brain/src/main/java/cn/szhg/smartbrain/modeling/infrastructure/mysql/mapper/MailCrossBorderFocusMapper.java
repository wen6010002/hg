package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.mail.MailCrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MailCrossBorderFocusMapper extends BaseMapper<MailCrossBorderFocusEntity> {

    Page<MailCrossBorderFocusVo> queryMailCrossBorderFocusOther(Page<MailCrossBorderFocusRequestDto> page, @Param("dto") MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, @Param("dto") MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();
}
