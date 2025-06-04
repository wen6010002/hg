package cn.szhg.api.customsbusiness.service;

import cn.szhg.api.customsbusiness.vo.GoodsCategoryVo;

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
     * @return 类别list
     */
    List<GoodsCategoryVo> selectGoodsCategory();


}
