package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;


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
     * 根据路径逻辑恢复文件*
     *
     * @param caseId   专案id
     * @param filePath 路径
     * @return 恢复结果
     */
    boolean restoreFile(String caseId, String filePath);


//
//    /**
//     * 查询缓存中的重复数据
//     * @param fileId
//     * @return
//     */
//
//    List<RepeatVo> selectDuplicateData(String fileId);


//    /**
//     *
//     * @param fileId
//     * @param ids
//     */
//    void keepNew(String fileId,List<String> ids);

    /**
     *
     * @param caseId
     * @param ids
     */
    Boolean merge(String caseId,List<String> ids,String fileId,List<String> hashCodeStr);

//    /**
//     *
//     * @param ids traninfo的ids
//     */
//
//    void deleteAndMerge(List<String> ids);
//
//
//    /**
//     *
//     * @param ids
//     */
//
//    void retain(List<String> ids);


    /**
     *
     * @param fileId
     * @param caseId
     */
    Boolean allKeepNew(String fileId,String caseId);

    /**
     *
     * @param fileId
     * @param caseId
     * @return Boolean
     */
    Boolean allMerge(String fileId,String caseId);

//    /**
//     *
//     * @param  fileId
//     */
//
//    Boolean allDeleteAndMerge(String fileId);


//    /**
//     *
//     * @param fileId
//     */
//
//    void allRetain(String fileId);

    /**
     * 获取与当前表头匹配度最高的规则
     * @param excelHead
     * @return
     */

    String getMatch(List<String> excelHead);



     // ******************************新添加的接口*************************************



    /**
     * @param page page对象
     * @param treasureFile TreasureFileEntity对象
     * 分页查询文件列表
     */

    Page<TreasureFileEntity> pageTreasureFileEntity(Page<TreasureFileEntity> page,TreasureFileEntity treasureFile);



    /**
     * 根据专案id物理删除数据*
     *
     * @param id       id
     * @param caseId   专案id
     * @param createBy createBy
     */
    void deleteFile(String id, String caseId, String createBy);


    /**
     * @param ids 专案id
     * 按照id进行文件删除和数据删除（直接删除而不是逻辑删除）
     */
    Boolean deleteFileByFileIds(List<String> ids,String caseId);


    /**
     * @param caseId 专案id
     * 统计文件的已上传数量，已提取数量，已转换完成数量 (需要caseId)
     */
    Map<String, Long> countFile(String caseId);


    /**
     * @param file
     * 获取所有的文件上传的列表
     */
    List<TreasureFileEntity> getUploadTreasureInfo(MultipartFile file) throws IOException;




    /**
     * 提取数据方法，用于处理文件数据提取逻辑
     *
     * @param fileId 文件ID，用于标识和获取文件对象
     * @param resultMap 结果映射，用于存储处理结果（未使用）
     * @return CompletableFuture<Void> 异步处理完成的Future对象
     */
    void extractData(String fileId, Map<String, Object> resultMap) throws IOException;




    /**
     * 异步治理数据*
     *
     * @param processKey processKey
     * @param fileId        文件id
     */
    RepeatDto asyncGovernData(String processKey, String fileId);


    Boolean changeTreasureFileEntityStatus(String fileId);

    Boolean changeTreasureFileEntityStatusByCaseId(String fileId);


    Map<String, Object> batchAdd(List<TreasureFileEntity> fileList);
}
