package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffCodeRequestDto;
import cn.szhg.smartbrain.modeling.entity.tariff.GoodDiffCodeEntity;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffCodeVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodDiffCodeMapper extends BaseMapper<GoodDiffCodeEntity> {

    Page<GoodDiffCodeVo> queryGoodDiffCodeOther(Page<GoodDiffCodeRequestDto> page, @Param("dto") GoodDiffCodeRequestDto goodDiffCodeRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<GoodDiffCodeVo> queryGoodDiffCode(Page<GoodDiffCodeRequestDto> page, @Param("dto") GoodDiffCodeRequestDto goodDiffCodeRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();
}
