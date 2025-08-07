package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.entity.politics.ProhibitedRestrictedGoodsEntity;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProhibitedRestrictedGoodsMapper extends BaseMapper<ProhibitedRestrictedGoodsEntity> {

    Page<ProhibitedRestrictedGoodsVo> queryProhibitedRestrictedGoodsOther(Page<ProhibitedRestrictedGoodsRequestDto> page, @Param("dto") ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ProhibitedRestrictedGoodsVo> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, @Param("dto") ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

}
