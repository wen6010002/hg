package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.GoodsShiftEntity;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodsShiftMapper extends BaseMapper<GoodsShiftEntity> {

    Page<GoodsShiftVo> queryGoodsShiftOther(Page<GoodsShiftRequestDto> page, @Param("dto") GoodsShiftRequestDto GoodsShiftRequestDto, @Param("activeList") List<String> activeList);

    Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, @Param("dto") GoodsShiftRequestDto GoodsShiftRequestDto);

    Integer selectHandleNum();

    Integer selectCustomsNum();

    Integer selectPersonNum();
}
