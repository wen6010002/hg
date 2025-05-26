package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.integrated.PassValidityEntity;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PassValidityMapper extends BaseMapper<PassValidityEntity> {


    Integer selectHandleNum();

    Integer selectCustomsNum();

    Page<PassValidityVo> selectPassValidityOther(Page<PassValidityRequestDto> page, @Param("dto") PassValidityRequestDto PassValidityDto, @Param("activeList") List<String> activeList);

    Page<PassValidityVo> selectPassValidity(Page<PassValidityRequestDto> page, @Param("dto") PassValidityRequestDto PassValidityDto);
}
