package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.cross.CrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CrossBorderFocusMapper extends BaseMapper<CrossBorderFocusEntity> {


    Integer selectHandleNum();

    Integer selectCustomsNum();

    Page<CrossBorderFocusVo> selectCrossBorderFocusOther(Page<CrossBorderFocusRequestDto> page, @Param("dto") CrossBorderFocusRequestDto CrossBorderFocusRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<CrossBorderFocusVo> selectCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, @Param("dto") CrossBorderFocusRequestDto CrossBorderFocusRequestDto,@Param("customsCodeList") List<String> customsCodeList);
}
