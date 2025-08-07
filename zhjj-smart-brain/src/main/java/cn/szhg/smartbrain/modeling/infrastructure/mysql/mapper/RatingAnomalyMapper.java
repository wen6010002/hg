package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.entity.nonlaw.RatingAnomalyEntity;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RatingAnomalyMapper extends BaseMapper<RatingAnomalyEntity> {

    Page<RatingAnomalyVo> queryRatingAnomalyOther(Page<RatingAnomalyRequestDto> page, @Param("dto") RatingAnomalyRequestDto RatingAnomalyRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<RatingAnomalyVo> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, @Param("dto") RatingAnomalyRequestDto RatingAnomalyRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
