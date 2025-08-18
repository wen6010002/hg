package cn.szhg.profile.politicalportrait.infrastructure.mysql.mapper;

import cn.szhg.profile.politicalportrait.domain.entity.politicalportrait.CollectionFile;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.CustomInfoVO;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.ResumeVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PoliticalPortraitMapper {

    /**
     * 政治生态画像-执纪审查情况
     *
     * @param unitName 单位名称
     */
    ResumeVO selectZjscCount(String unitName, String years);

    /**
     * 政治生态画像-会议材料
     *
     * @param customName 部门名称
     * @param yearList 年份列表
     */
    List<CollectionFile> countFiles(String customName, List<String> yearList);

    /**
     * 获取所有海关 单位
     */

    List<CustomInfoVO> getAllCustomToGroup();

    /**
     * 政治生态画像-工作总结
     * 查询文件列表
     */
    List<CollectionFile> listFiles(@Param("request") CollectionFile request);

    /**
     * 政治生态画像-工作总结
     * 获取文件路径
     * @param id 文件id
     */
    @Select("select file_path from collection_file where id = #{id}")
    String getFilePathById(String id);
}
