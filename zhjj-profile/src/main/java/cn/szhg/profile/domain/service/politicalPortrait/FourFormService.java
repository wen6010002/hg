package cn.szhg.profile.domain.service.politicalPortrait;


import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormVO;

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
     * 获取某种形态列表
     *
     * @param customCode 单位名称
     * @return 某种形态信息列表
     */
    List<FourFormVO> getFourFormInfo(String customCode, String status);
}
