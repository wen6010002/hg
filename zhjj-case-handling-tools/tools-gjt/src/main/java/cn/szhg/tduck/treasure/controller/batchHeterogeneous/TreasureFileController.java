package cn.szhg.tduck.treasure.controller.batchHeterogeneous;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.storage.struct.UploadResultStruct;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.vo.PageVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


/**
 * 数据宝典文件
 *
 * @author tduck
 * @since 2023-10-17 10:56:24
 */
@Tag(name = "关纪通-文件管理模块")
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/treasure/file")
public class TreasureFileController {

    private final TreasureFileService treasureFileService;

    /**
     * 移除
     *
     * @param struct 文件
     * @return 是否成功移除batch/add
     */
    @Operation(summary = "移除")
    @PostMapping("/remove")
    public Result<?> commonDelete(@RequestBody UploadResultStruct struct) {
        if (ObjectUtil.isNotNull(struct) && StrUtil.isNotBlank(struct.getUrl())) {
            /*System.out.println(struct);
            System.out.println("删除文件：ystem.out.println"+ struct.getUrl());
            System.out.println(struct.getUrl());*/
            OssStorageFactory.getStorageService().delete(struct.getUrl());
            return Result.success(true);
        }
        return Result.failed("移除文件异常，请联系管理员");
    }


    /**
     * 查询数据宝典文件列表  (需要caseId)
     */
    @Operation(summary = "查询数据宝典文件列表  (需要caseId)")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureFileEntity> page,TreasureFileEntity treasureFile) {
        return Result.success(treasureFileService.pageTreasureFileEntity(page, treasureFile));
    }


    /**
     * 统计文件的已上传数量，已提取数量，已转换完成数量 (需要caseId)
     */
    @Operation(summary = "统计文件的已上传数量，已提取数量，已转换完成数量  (需要caseId)")
    @GetMapping("/statistics/{caseId}")
    public Result<?> statistics(@PathVariable("caseId") String caseId) {
        return Result.success(treasureFileService.countFile(caseId));
    }



    /**
     * 删除文件数据
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典文件")
    @GetMapping("/delete")
    public Result<Boolean> delete(@RequestParam("ids") List<String> ids,@RequestParam("caseId") String caseId) {
        return Result.success(treasureFileService.deleteFileByFileIds(ids,caseId));
    }


    /**
     * 【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)
     */
    @Operation(summary = "【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)")
    @GetMapping("/clear/delete/{caseId}")
    public Result<?> clearDelete(@PathVariable("caseId") String caseId) {
        return Result.success(treasureFileService.clearByCaseId(caseId));
    }



    /**
     * 查询文件提取进度
     */
    @Operation(summary = "查询文件提取进度")
    @GetMapping("/progress/{caseId}")
    public Result<?> progress(@PathVariable("caseId") String caseId) {
        Map<String,TreasureFileEntity> progressMap = treasureFileService.queryFileProgress(caseId);
        return Result.success(progressMap);
    }


    /**
     * 上传文件
     *
     * @param file 文件
     * @return url
     */
    @Operation(summary = "上传文件")
    @PostMapping("/upload")
    public Result<?> commonUpload(@RequestParam("file") MultipartFile file,@RequestParam("caseId") String caseId) throws IOException {
        if (!file.isEmpty()) {
            //上传整个文件实体类
            return Result.success(treasureFileService.getUploadTreasureInfo(file,caseId));
        }
        return Result.failed("上传文件异常，请联系管理员");
    }


    /**
     * 在确定功能上实现一键上传，数据提取和治理
     *
     * @param fileList 文件列表
     * @return url
     */
    @Operation(summary = "数据批量上传")
    @PostMapping("/batch/add")
    public Result<?> batchAdd(@Validated(AddGroup.class) @RequestBody List<TreasureFileEntity> fileList)  {
        if( !(!fileList.isEmpty() && StrUtil.isNotBlank(fileList.getFirst().getCaseId()))) {
            return Result.failed("需要携带专案id");
        }
        return Result.success(treasureFileService.batchAdd(fileList));
    }



    /**
     * 获取数据重复文件
     */
    @Operation(summary = "获取数据重复文件")
    @GetMapping("/getRepeat")
    public Result<?> getRepeat(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
        return Result.success(treasureFileService.getRepeat(page,treasureFile));
    }





    /**
     * 获取数据重复
     */
    @Operation(summary = "获取数据重复")
    @GetMapping("/contrast")
    public Result<?> duplicate(@RequestParam("fileId") String fileId,
                               @RequestParam("caseId") String caseId,
                               @RequestParam("size") Integer size,
                               @RequestParam("current") Integer current,
                               TreasureTransactionEntity treasureTransaction) {
        PageVo<DuplicateDto> pageVo = treasureFileService.getContrastData(fileId, caseId,size,current, treasureTransaction);
        return Result.success(pageVo);
    }



    /**
     *
     * 选中合并
     */
    @Operation(summary = "选中合并")
    @GetMapping("/merge")
    public Result<?> merge(@RequestParam("caseId") String caseId,
                           @RequestParam("fileId")String fileId,
                           @RequestParam("ids") List<String> ids,
                           @RequestParam("hashCodeStr") List<String> hashCodeStr) {
        return Result.success(treasureFileService.merge(caseId,ids,fileId,hashCodeStr));
    }



    /**
     *
     * 保留第一条
     */
    @Operation(summary = "保留第一条")
    @GetMapping("/allMerge")
    public Result<?> allMerge( String fileId,String caseId) {
        return Result.success(treasureFileService.allMerge(fileId,caseId));
    }





    /**
     *
     * 全部保留
     */
    @Operation(summary = "全部保留")
    @GetMapping("/allKeepNew")
    public Result<?> allKeepNew( String fileId,String caseId) {
        return Result.success(treasureFileService.allKeepNew(fileId,caseId));
    }



    //

    /**
     * 匹配度
     */
    @Operation(summary = "查询匹配度")
    @GetMapping("/match/{fileId}")
    public Result<?> match(@PathVariable("fileId") String fileId) {
        return Result.success(treasureFileService.match(fileId));

    }













    /*----------------------------------------------------------数据字典--------------------------------------------------------------------*/










    /**
     * 获取数据宝典文件详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取数据宝典文件详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureFileEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureFileService.getById(id));
    }

    /**
     * 新增数据宝典文件
     */
    @Operation(summary = "新增数据宝典文件")
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureFileEntity treasureFile) {
        treasureFile.setFileName(treasureFile.getName()).setFilePath(treasureFile.getUrl()).setUploadTime(LocalDateTime.now())
                .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
        return Result.success(treasureFileService.save(treasureFile));
    }

    /**
     * 修改数据宝典文件
     */
    @Operation(summary = "修改数据宝典文件")
    @PostMapping("/update")

    public Result<Boolean> update(@RequestBody TreasureFileEntity treasureFile) {
        return Result.success(treasureFileService.updateById(treasureFile));
    }














}
