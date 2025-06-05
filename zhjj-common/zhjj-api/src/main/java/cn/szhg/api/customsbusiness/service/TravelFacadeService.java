package cn.szhg.api.customsbusiness.service;

import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;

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


}
