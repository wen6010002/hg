package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.vo.PageVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 数据宝典文件Service接口
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
public interface TreasureFileService extends IService<TreasureFileEntity> {



    void updateTreasureFileStatus(TreasureFileEntity treasureFile,
                                         TreasureFileStatusEnum statusEnum,
                                         String remark);


    /**
     *
     * @param caseId 专案id
     * @param ids 文件id
     */
    Boolean merge(String caseId,List<String> ids,String fileId,List<String> hashCodeStr);




    /**
     *
     * @param fileId 文件id
     * @param caseId 专案id
     */
    Boolean allKeepNew(String fileId,String caseId);

    /**
     *
     * @param fileId 文件id
     * @param caseId 专案id
     * @return Boolean
     */
    Boolean allMerge(String fileId,String caseId);





     // ******************************新添加的接口*************************************



    /**
     * @param page page对象
     * @param treasureFile TreasureFileEntity对象
     * 分页查询文件列表
     */

    Page<TreasureFileEntity> pageTreasureFileEntity(Page<TreasureFileEntity> page,TreasureFileEntity treasureFile);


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
    List<TreasureFileEntity> getUploadTreasureInfo(MultipartFile file,String caseId) throws IOException;




//    /**
//     * 提取数据方法，用于处理文件数据提取逻辑
//     *
//     * @param treasureFileEntity 文件对象
//     */
//    void extractData(TreasureFileEntity treasureFileEntity) throws IOException;
//



//    /**
//     * 异步治理数据*
//     *
//     * @param processKey processKey
//     * @param treasureFile        文件id
//     */
//    RepeatDto asyncGovernData(String processKey, TreasureFileEntity treasureFile);
//





    /**
     * 批量进行数据处理
     *
     * @param fileList 文件列表
     */
    Map<String, Object> batchAdd(List<TreasureFileEntity> fileList);


    /**
     * 查询文件处理进度
     *
     * @param caseId 专案id
     */
    Map<String, TreasureFileEntity> queryFileProgress(String caseId);


    /**
     * 清除专案下所有数据
     *
     * @param caseId 专案id
     */
    Boolean clearByCaseId(String caseId);

    /**
     * 获取重复数据文件列表
     *
     * @param caseId 专案id
     */
    PageVo<DuplicateDto> getContrastData(String fileId, String caseId, Integer size, Integer current, TreasureTransactionEntity treasureTransaction);

    /**
     * 获取重复数据
     *
     * @param page 分页对象
     * @param treasureFile  过滤对象
     */
    PageVo<TreasureFileEntity> getRepeat(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile);

    /**
     * 查询文件匹配度
     *
     * @param fileId 文件id
     */
    String match(String fileId);
}
