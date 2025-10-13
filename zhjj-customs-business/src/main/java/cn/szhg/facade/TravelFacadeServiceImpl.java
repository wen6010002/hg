package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.dto.search.SearchLaneDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchTrajectoryDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.search.SearchLaneDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.infrastructure.clickhouse.mapper.TravelFacadeMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * clickhouse查验通用查询
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class TravelFacadeServiceImpl implements TravelFacadeService {


    private final TravelFacadeMapper travelFacadeMapper;

    @Override
    public SingleResponse<String> selectLicense(String license) {
        return SingleResponse.of(travelFacadeMapper.selectLicense(license));
    }

    @Override
    public MultiResponse<GoodsCategoryVo> selectGoodsCategory() {
        return MultiResponse.of(travelFacadeMapper.selectGoodsCategory());
    }

    @Override
    public MultiResponse<TravelHallDetailVo> selectTravelHall(TravelHallDetailDto travelHallDetailDto) {
        return MultiResponse.of(travelFacadeMapper.selectTravelHall(travelHallDetailDto));
    }

    @Override
    public MultiResponse<PassengerIeUnique> selectTravelHallInspection(TravelHallDetailDto travelHallDetailDto) {
        return MultiResponse.of(travelFacadeMapper.selectTravelHallInspection(travelHallDetailDto));
    }

    @Override
    public PageResponse<SearchTrajectoryDetailVo> searchTrajectory(SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto) {
        Page<SearchTrajectoryDetailRequestDto> page = new Page<>(searchTrajectoryDetailRequestDto.getCurrentPage(), searchTrajectoryDetailRequestDto.getPageSize());
        Page<PassengerIeUnique> passengerIeUniquePage = travelFacadeMapper.searchTrajectory(page,searchTrajectoryDetailRequestDto);

        return PageResponse.of(
                TravelDetailConvertor.INSTANCE.mapCheckSearchTrajectoryDetailToVo(passengerIeUniquePage.getRecords()),
                (int) passengerIeUniquePage.getTotal(),
                searchTrajectoryDetailRequestDto.getPageSize(),
                searchTrajectoryDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<SearchLaneDetailVo> getLaneList(SearchLaneDetailRequestDto lane) {
        Page<SearchLaneDetailRequestDto> page = new Page<>(lane.getCurrentPage(), lane.getPageSize());
        Page<PassengerVehicle> passengerVehiclePage = travelFacadeMapper.getLaneList(page,lane);

        return PageResponse.of(
                TravelDetailConvertor.INSTANCE.mapCheckSearchLaneDetailToVo(passengerVehiclePage.getRecords()),
                (int) passengerVehiclePage.getTotal(),
                lane.getPageSize(),
                lane.getCurrentPage()
        );
    }

    @Override
    public MultiResponse<PassengerVehicle> selectTravelDetail(TravelDetailRequestDto travelDetailRequestDto) {
        return MultiResponse.of(travelFacadeMapper.selectTravelDetail(travelDetailRequestDto));
    }
}
