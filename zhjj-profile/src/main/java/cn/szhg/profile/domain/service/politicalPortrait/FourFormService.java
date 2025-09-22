package cn.szhg.profile.domain.service.politicalPortrait;


import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormVO;

import java.util.List;

/**
 * 政治生态画像-四种形态分析
 *
 * @author jinwuang
 */
public interface FourFormService {
    /**
     * 政治生态画像-四种形态
     * 各形态数量
     *
     * @param customCode 单位名称
     * @return 四种形态数量统计
     */
    FourFormCountVO getCount(String customCode);

    /**
     * 政治生态画像-四种形态
     * 第一种形态列表
     *
     * @param customCode 单位名称
     * @return 第一种形态信息列表
     */
    List<FourFormVO> firstFormInfo(String customCode);

    /**
     * 政治生态画像-四种形态
     * 第二种形态列表
     *
     * @param customCode 单位名称
     * @return 第二种形态信息列表
     */
    List<FourFormVO> secondFormInfo(String customCode);

    /**
     * 政治生态画像-四种形态
     * 第三种形态列表
     *
     * @param customCode 单位名称
     * @return 第三种形态信息列表
     */
    List<FourFormVO> thirdFormInfo(String customCode);

    /**
     * 政治生态画像-四种形态
     * 第四种形态列表
     *
     * @param customCode 单位名称
     * @return 第四种形态信息列表
     */
    List<FourFormVO> fourthFormInfo(String customCode);
}
