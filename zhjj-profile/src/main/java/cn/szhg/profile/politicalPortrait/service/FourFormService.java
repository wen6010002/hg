package cn.szhg.profile.politicalPortrait.service;


import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormCountVO;
import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormVO;

import java.util.List;

/**
 * 政治生态画像-四种形态分析
 *
 * @author jinwuang
 */
public interface FourFormService {
    /**
     * 政治生态画像-四种形态分析
     *
     * @param unitName 单位名称
     */
    FourFormCountVO getCount(String unitName);

    /**
     * 政治生态画像-四种形态
     * 第一种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> firstFormInfo(String unitName);

    /**
     * 根据关号统计第一形态数量
     */
    Integer firstFormCountByCode(String code);

    /**
     * 政治生态画像-四种形态
     * 第二种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> secondFormInfo(String unitName);

    /**
     * 根据关号统计第二形态数量
     */
    Integer secondFormCountByCode(String code);

    /**
     * 政治生态画像-四种形态
     * 第三种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> thirdFormInfo(String unitName);

    /**
     * 根据关号统计第三形态数量
     */
    Integer thirdFormCountByCode(String code);

    /**
     * 政治生态画像-四种形态
     * 第四种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> fourthFormInfo(String unitName);

    /**
     * 根据关号统计第四形态数量
     */
    Integer fourthFormCountByCode(String code);
}
