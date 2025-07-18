package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.dto.search.SearchLaneDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchTrajectoryDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.infrastructure.clickhouse.mapper.TravelFacadeMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Autowired
    private TravelFacadeMapper travelFacadeMapper;

    @Override
    public String selectLicense(String license) {
        return travelFacadeMapper.selectLicense(license);
    }

    @Override
    public List<GoodsCategoryVo> selectGoodsCategory() {
        return travelFacadeMapper.selectGoodsCategory();
    }

    @Override
    public List<TravelHallDetailVo> selectTravelHall(TravelHallDetailDto travelHallDetailDto) {
        return travelFacadeMapper.selectTravelHall(travelHallDetailDto);
    }

    @Override
    public Page<PassengerIeUnique> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto) {
        return travelFacadeMapper.searchTrajectory(page,searchTrajectoryDetailRequestDto);
    }

    @Override
    public Page<PassengerVehicle> getLaneList(Page<SearchLaneDetailRequestDto> page,SearchLaneDetailRequestDto lane) {
        return travelFacadeMapper.getLaneList(page,lane);
    }

    @Override
    public List<PassengerVehicle> selectTravelDetail(TravelDetailRequestDto travelDetailRequestDto) {
        return travelFacadeMapper.selectTravelDetail(travelDetailRequestDto);
    }
}
