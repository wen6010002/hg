package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleEntity;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodsHandleMapper extends BaseMapper<GoodsHandleEntity> {

    Page<GoodsHandleVo> queryGoodsHandle(Page<GoodsHandleRequestDto> page, @Param("dto") GoodsHandleRequestDto GoodsHandleRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Page<GoodsHandleVo> queryGoodsHandleOther(Page<GoodsHandleRequestDto> page, @Param("dto") GoodsHandleRequestDto GoodsHandleRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Long selectPersonNum();

    Integer selectCustomsNum();

    List<GoodsHandleDetailEntity> selectId(@Param("id") String id);
}
