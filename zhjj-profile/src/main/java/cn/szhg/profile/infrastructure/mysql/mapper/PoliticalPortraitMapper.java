package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CustomInfoVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.ResumeVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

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
     * 政治生态画像-会议材料
     *
     * @param customCode 部门名称
     * @param yearList 年份列表
     * @return 会议材料文件列表
     */
    List<CollectionFileVO> countFiles(String customCode, List<String> yearList);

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
     * 政治生态画像-工作总结
     * 获取文件路径
     *
     * @param id 文件id
     * @return 文件路径
     */
    @Select("select file_path from collection_file where id = #{id}")
    String getFilePathById(String id);
}
