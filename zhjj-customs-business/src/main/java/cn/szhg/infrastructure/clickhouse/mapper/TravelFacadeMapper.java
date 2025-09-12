package cn.szhg.infrastructure.clickhouse.mapper;

import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.dto.search.SearchLaneDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchTrajectoryDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface TravelFacadeMapper {


    String selectLicense(@Param("license") String license);

    List<GoodsCategoryVo> selectGoodsCategory();

    List<TravelHallDetailVo> selectTravelHall(@Param("dto") TravelHallDetailDto travelHallDetailDto);

    Page<PassengerIeUnique> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, @Param("dto") SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto);

    Page<PassengerVehicle> getLaneList(Page<SearchLaneDetailRequestDto> PageResponse,@Param("dto") SearchLaneDetailRequestDto lane);

    List<PassengerVehicle> selectTravelDetail(@Param("dto") TravelDetailRequestDto travelDetailRequestDto);

    List<PassengerIeUnique> selectTravelHallInspection(@Param("dto") TravelHallDetailDto travelHallDetailDto);
}
