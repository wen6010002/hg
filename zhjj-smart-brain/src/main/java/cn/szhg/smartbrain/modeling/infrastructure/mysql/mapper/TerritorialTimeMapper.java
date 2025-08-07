package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.TerritorialTimeEntity;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TerritorialTimeMapper extends BaseMapper<TerritorialTimeEntity> {

    Page<TerritorialTimeVo> queryTerritorialTimeOther(Page<TerritorialTimeRequestDto> page, @Param("dto") TerritorialTimeRequestDto TerritorialTimeRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<TerritorialTimeVo> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, @Param("dto") TerritorialTimeRequestDto TerritorialTimeRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();
}
