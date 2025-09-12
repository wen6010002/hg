package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.dto.search.SearchLaneDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchTrajectoryDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.vo.search.SearchLaneDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.base.response.PageResponse;

import java.util.List;

/**
 * @author taosen
 */
public interface TravelFacadeService {


    /**
     *车辆备案信息
     * @return 人数
     */
    String selectLicense(String license);


    /**
     *物品类别
     * @return 类别字典list
     */
    List<GoodsCategoryVo> selectGoodsCategory();

    /**
     *旅检大厅详情
     * @return 大厅实体
     */
    List<TravelHallDetailVo> selectTravelHall(TravelHallDetailDto travelHallDetailDto);

    /**
     *旅检大厅散点
     * @return 大厅散点数据
     */
    List<PassengerIeUnique> selectTravelHallInspection(TravelHallDetailDto travelHallDetailDto);

    /**
     *旅客轨迹详情
     * @return 旅客实体
     */
    PageResponse<SearchTrajectoryDetailVo> searchTrajectory(SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto);


    /**
     *小车道监督详情
     * @return 旅客实体
     */
    PageResponse<SearchLaneDetailVo> getLaneList(SearchLaneDetailRequestDto lane);



    /**
     *旅检详情信息
     */
    List<PassengerVehicle> selectTravelDetail(TravelDetailRequestDto travelDetailRequestDto);

}
