package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.TravelDrivewayEntity;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TravelDrivewayMapper extends BaseMapper<TravelDrivewayEntity> {

    Page<TravelDrivewayVo> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, @Param("dto") TravelDrivewayRequestDto TravelDrivewayRequestDto);

    Page<TravelDrivewayVo> queryTravelDrivewayOther(Page<TravelDrivewayRequestDto> page, @Param("dto") TravelDrivewayRequestDto TravelDrivewayRequestDto, @Param("activeList") List<String> activeList);

    Integer selectHandleNum();

    Integer selectPersonNum();


    Integer selectCarsNum();
}
