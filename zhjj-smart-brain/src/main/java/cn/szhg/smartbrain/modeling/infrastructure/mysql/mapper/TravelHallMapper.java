package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.TravelHallEntity;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TravelHallMapper extends BaseMapper<TravelHallEntity> {

    Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, @Param("dto") TravelHallRequestDto TravelHallRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Page<TravelHallVo> queryTravelHallOther(Page<TravelHallRequestDto> page, @Param("dto") TravelHallRequestDto TravelHallRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Long selectPersonNum();

    Integer selectCustomsNum();
}
