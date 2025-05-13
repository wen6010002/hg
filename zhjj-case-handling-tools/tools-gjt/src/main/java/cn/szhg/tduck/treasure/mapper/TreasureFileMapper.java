package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据宝典文件Mapper接口
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
@Mapper
public interface TreasureFileMapper extends BaseMapper<TreasureFileEntity> {

    /**
     * 通过专案id获取该专案的已删除文件列表*
     *
     * @param caseId   专案id
     * @param createBy createBy
     * @return 已删除文件列表
     */
    List<TreasureFileEntity> selectDeletedFileList(@Param("caseId") String caseId, @Param("createBy") String createBy);

    /**
     * 根据路径逻辑恢复文件*
     *
     * @param caseId   专案id
     * @param filePath 路径
     * @return 恢复结果
     */
    int restoreFile(@Param("caseId") String caseId, @Param("filePath") String filePath);

    /**
     * 根据专案id物理删除数据*
     *
     * @param id       id
     * @param caseId   专案id
     * @param createBy createBy
     * @return 删除结果
     */
    int deleteFile(@Param("id") String id, @Param("caseId") String caseId, @Param("createBy") String createBy);


}
