package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CustomInfoVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.ResumeVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 政治生态画像数据访问层
 *
 * @author jinwuang
 */
@Mapper
public interface PoliticalPortraitMapper {

    /**
     * 政治生态画像-执纪审查情况
     *
     * @param customCode 单位名称
     * @param years 年份
     * @return 执纪审查统计信息
     */
    ResumeVO selectZjscCount(String customCode, String years);

    /**
     * 获取所有海关单位
     *
     * @return 海关单位信息列表
     */

    List<CustomInfoVO> getAllCustomToGroup();

    /**
     * 政治生态画像-工作总结
     * 查询文件列表
     *
     * @param request 查询条件
     * @return 文件列表
     */
    List<CollectionFileVO> listFiles(@Param("request") CollectionFileVO request);

    /**
     * 政治生态画像-获取四种形态列表
     *
     * @param customCode 关区号
     * @param code 关号
     * @param status 状态
     *
     * @return 某种形态信息列表
     */
    List<FourFormVO> getFourFormInfo(@Param("customCode") String customCode, @Param("code") String code, @Param("status") String status);
}
