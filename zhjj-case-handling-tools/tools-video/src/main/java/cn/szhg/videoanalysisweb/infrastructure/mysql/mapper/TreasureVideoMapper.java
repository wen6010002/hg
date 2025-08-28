package cn.szhg.videoanalysisweb.infrastructure.mysql.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 视频浓缩系统文件Mapper接口
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
@Mapper
public interface TreasureVideoMapper extends BaseMapper<TreasureVideoEntity> {

//    /**
//     * 根据专案列表id获取其视频id
//     *
//     * @param caseIdList 专案列表id
//     * @return 视频列表id
//     */
//    List<String> selectVideoIdListByCaseIdList(@Param("caseIdList") List<String> caseIdList);
//
//    /**
//     * 获取上一轮状态为【1：推理中】的视频列表
//     *
//     * @return 上一轮状态为【1：推理中】的视频列表
//     */
//    List<TreasureVideoEntity> selectLastHandlingVideoList();
//
//    /**
//     * 获取本轮状态为【0：未处理】的视频
//     *
//     * @return 本轮状态为【0：未处理】的视频列表
//     */
//    List<TreasureVideoEntity> selectCurrentNotHandlingVideoList();
//
//    /**
//     * 通过专案id获取该专案的已删除文件列表
//     *
//     * @param caseId   专案id
//     * @param createBy createBy
//     * @return 已删除文件列表
//     */
//    List<TreasureVideoEntity> selectDeletedVideoList(@Param("caseId") String caseId, @Param("createBy") String createBy);
//
//    /**
//     * 根据路径逻辑恢复文件
//     *
//     * @param caseId   专案id
//     * @param filePath 路径
//     * @return 恢复结果
//     */
//    int restoreVideo(@Param("caseId") String caseId, @Param("filePath") String filePath);
//
//    /**
//     * 根据专案id物理删除数据*
//     *
//     * @param id       id
//     * @param caseId   专案id
//     * @param createBy createBy
//     * @return 删除结果
//     */
//    int deleteVideo(@Param("id") String id, @Param("caseId") String caseId, @Param("createBy") String createBy);


}
