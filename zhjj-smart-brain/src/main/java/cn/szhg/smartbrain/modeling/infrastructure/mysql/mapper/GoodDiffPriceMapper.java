package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffPriceRequestDto;
import cn.szhg.smartbrain.modeling.entity.tariff.GoodDiffPriceEntity;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffPriceVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodDiffPriceMapper extends BaseMapper<GoodDiffPriceEntity> {

    Page<GoodDiffPriceVo> queryGoodDiffPriceOther(Page<GoodDiffPriceRequestDto> page, @Param("dto") GoodDiffPriceRequestDto GoodDiffPriceRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<GoodDiffPriceVo> queryGoodDiffPrice(Page<GoodDiffPriceRequestDto> page, @Param("dto") GoodDiffPriceRequestDto GoodDiffPriceRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();
}
