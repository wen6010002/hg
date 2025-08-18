package cn.szhg.profile.politicalportrait.service;


import cn.szhg.profile.politicalportrait.vo.fourform.FourFormCountVO;
import cn.szhg.profile.politicalportrait.vo.fourform.FourFormVO;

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
     * 政治生态画像-四种形态
     * 第二种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> secondFormInfo(String unitName);

    /**
     * 政治生态画像-四种形态
     * 第三种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> thirdFormInfo(String unitName);

    /**
     * 政治生态画像-四种形态
     * 第四种形态列表
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> fourthFormInfo(String unitName);
}
