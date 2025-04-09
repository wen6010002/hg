package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import com.baomidou.mybatisplus.extension.service.IService;


import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * 数据宝典文件Service接口
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
public interface TreasureFileService extends IService<TreasureFileEntity> {

    /**
     * 通过专案id获取该专案的已删除文件列表*
     *
     * @param caseId   专案id
     * @param createBy createBy
     * @return 已删除文件列表
     */
    List<TreasureFileEntity> selectDeletedFileList(String caseId, String createBy);

    /**
     * 根据路径逻辑恢复文件*
     *
     * @param caseId   专案id
     * @param filePath 路径
     * @return 恢复结果
     */
    boolean restoreFile(String caseId, String filePath);

    /**
     * 根据专案id物理删除数据*
     *
     * @param id       id
     * @param caseId   专案id
     * @param createBy createBy
     * @return 删除结果
     */
    boolean deleteFile(String id, String caseId, String createBy);

    /**
     * 异步治理数据*
     *
     * @param processKey processKey
     * @param fileId        文件id
     */
    RepeatDto asyncGovernData(String processKey, String fileId);


    /**
     * 提取数据
     * @param fileId
     * @param resultMap
     * @throws IOException
     * @return
     */
    CompletableFuture<Void> extractData(String fileId, Map<String, Object> resultMap) throws IOException;


    /**
     * 查询缓存中的重复数据
     * @param fileId
     * @return
     */

    List<RepeatVo> selectDuplicateData(String fileId);


    /**
     *
     * @param fileId
     * @param ids
     */
    void keepNew(String fileId,List<String> ids);

    /**
     *
     * @param fileId
     * @param ids
     */
    void merge(String fileId,List<String> ids);

    /**
     *
     * @param ids traninfo的ids
     */

    void deleteAndMerge(List<String> ids);


    /**
     *
     * @param ids
     */

    void retain(List<String> ids);


    /**
     *
     * @param fileId
     */
    void allKeepNew(String fileId);

    /**
     *
     * @param fileId
     * @return
     */
    void allMerge(String fileId);

    /**
     *
     * @param  fileId
     */

    void allDeleteAndMerge(String fileId);


    /**
     *
     * @param fileId
     */

    void allRetain(String fileId);

    /**
     * 获取与当前表头匹配度最高的规则
     * @param excelHead
     * @return
     */

    String getMatch(List<String> excelHead);

     List<TreasureFileEntity> getInfo(TreasureFileEntity treasureFile) throws IOException;
}
