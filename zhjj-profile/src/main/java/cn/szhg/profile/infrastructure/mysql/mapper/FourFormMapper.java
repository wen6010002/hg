package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 四种形态数据访问层
 *
 * @author jinwuang
 */
@Mapper
public interface FourFormMapper {
    /**
     * 政治生态画像-第一种形态分析
     *
     * @param unitName 单位名称
     * @return 第一种形态信息列表
     */
    List<FourFormVO> firstFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第一种形态分析
     *
     * @param code 关号
     * @return 第一种形态信息列表
     */
    List<FourFormVO> firstFormInfoByCode(@Param("code") String code);

    /**
     * 政治生态画像-第二种形态分析
     *
     * @param unitName 单位名称
     * @return 第二种形态信息列表
     */
    List<FourFormVO> secondFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第二种形态分析
     *
     * @param code 关号
     * @return 第二种形态信息列表
     */
    List<FourFormVO> secondFormInfoByCode(@Param("code") String code);

    /**
     * 政治生态画像-第三种形态分析
     *
     * @param unitName 单位名称
     * @return 第三种形态信息列表
     */
    List<FourFormVO> thirdFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第三种形态分析
     *
     * @param code 关号
     * @return 第三种形态信息列表
     */
    List<FourFormVO> thirdFormInfoByCode(@Param("code") String code);

    /**
     * 政治生态画像-第四种形态分析
     *
     * @param unitName 单位名称
     * @return 第四种形态信息列表
     */
    List<FourFormVO> fourthFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第四种形态分析
     *
     * @param code 关号
     * @return 第四种形态信息列表
     */
    List<FourFormVO> fourthFormInfoByCode(@Param("code") String code);
}
