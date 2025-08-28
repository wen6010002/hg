package cn.szhg.tduck.treasure.mapper;


import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Delete;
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
     * 根据路径逻辑恢复文件*
     *
     * @param caseId   专案id
     * @param filePath 路径
     * @return 恢复结果
     */
    int restoreFile(@Param("caseId") String caseId, @Param("filePath") String filePath);

//    /**
//     * 根据专案id物理删除数据*
//     *
//     * @param ids   文件ids
//     * @return 删除结果
//     */
//    @Delete("<script>DELETE FROM treasure_file WHERE id IN " +
//            "<foreach item='id' collection='ids' open='(' separator=',' close=')'>" +
//            "#{id}" +
//            "</foreach>" +
//            "</script>")
//    void deleteBatchPhysicalByIds(@Param("id") List<String> ids);
//

}
