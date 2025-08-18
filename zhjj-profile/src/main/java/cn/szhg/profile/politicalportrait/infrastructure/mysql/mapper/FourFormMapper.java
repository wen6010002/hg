package cn.szhg.profile.politicalportrait.infrastructure.mysql.mapper;

import cn.szhg.profile.politicalportrait.vo.fourform.FourFormVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FourFormMapper {
    /**
     * 政治生态画像-第一种形态分析
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> firstFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第二种形态分析
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> secondFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第三种形态分析
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> thirdFormInfo(@Param("unitName") String unitName);

    /**
     * 政治生态画像-第四种形态分析
     *
     * @param unitName 单位名称
     */
    List<FourFormVO> fourthFormInfo(@Param("unitName") String unitName);

}
