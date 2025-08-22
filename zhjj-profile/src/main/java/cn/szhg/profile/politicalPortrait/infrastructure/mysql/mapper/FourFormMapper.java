package cn.szhg.profile.politicalPortrait.infrastructure.mysql.mapper;

import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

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

    /**
     * 根据关号统计第一形态数量
     */
    @Select("select count(*) from first_form where code = #{code}")
    Integer firstFormCountByCode(String code);

    /**
     * 根据关号统计第二形态数量
     */
    @Select("select count(*) from second_form where code = #{code}")
    Integer secondFormCountByCode(String code);

    /**
     * 根据关号统计第三形态数量
     */
    @Select("select count(*) from third_form where code = #{code}")
    Integer thirdFormCountByCode(String code);

    /**
     * 根据关号统计第四形态数量
     */
    @Select("select count(*) from fourth_form where code = #{code}")
    Integer fourthFormCountByCode(String code);
}
