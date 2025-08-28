package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.ModifyDistributionFocusEntity;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ModifyDistributionFocusMapper extends BaseMapper<ModifyDistributionFocusEntity> {


    Page<ModifyDistributionFocusVo> selectModifyDistributionFocusOther(Page<ModifyDistributionFocusRequestDto> page, @Param("dto") ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ModifyDistributionFocusVo> selectModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, @Param("dto") ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
