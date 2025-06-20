package cn.szhg.tduck.treasure.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.BaseEntity;
import cn.szhg.tduck.common.util.*;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.listener.RepeatListener;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.vo.ExcelHeadVo;
import cn.szhg.tduck.treasure.vo.ModelVo;
import cn.szhg.tduck.treasure.vo.PageVo;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import static com.baomidou.mybatisplus.extension.toolkit.Db.updateById;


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

    private final TreasureTransactionService transactionInfoService;

    private final CaffeineUtils caffeineUtils;

    private final TreasureRuleTransformService treasureRuleTransformService;

    @Resource(name="asyncExecutor")
    private Executor executor;

    private final RepeatListener repeatListener;



    /**
     * 查询数据宝典文件列表  (需要caseId)
     */
    @Operation(summary = "查询数据宝典文件列表  (需要caseId)")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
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
     * 删除数据宝典文件
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureFileService.deleteFileByFileIds(ids));
    }


    /**
     * 【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)
     */
    @Operation(summary = "【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)")
    @GetMapping("/clear/delete/{caseId}")
    public Result<?> clearDelete(@PathVariable("caseId") String caseId) {
        //清空上传文件列表
        List<TreasureFileEntity> treasureFileEntities = treasureFileService.lambdaQuery().eq(TreasureFileEntity::getCaseId, caseId).list();
        for (TreasureFileEntity treasureFileEntity : treasureFileEntities) {
            treasureFileService.removeById(treasureFileEntity.getId());
            //treasureFileService.deleteFile(null, caseId, SecurityUtils.getUserId());
        }
        return Result.success(transactionInfoService.deleteTransactionByCaseId(caseId));
    }



    /**
     * 查询文件提取进度
     */
    @Operation(summary = "查询文件提取进度")
    @GetMapping("/progress/{caseId}")
    public Result<?> progress(@PathVariable("caseId") String caseId) {
        List<TreasureFileEntity> list = treasureFileService.list(
                new LambdaQueryWrapper<TreasureFileEntity>()
                        .eq(StrUtil.isNotBlank(caseId), TreasureFileEntity::getCaseId, caseId)
                        .select(TreasureFileEntity::getId, TreasureFileEntity::getStatus, TreasureFileEntity::getFileStatus,TreasureFileEntity::getRemarks));
        List<String> ids = list.stream().map(BaseEntity::getId).toList();
        List<String> fileIds = treasureFileService.list().stream().map(TreasureFileEntity::getFileId).distinct().filter(i->!ids.contains(i)).collect(Collectors.toList());
        Map<Object,Object> map = list.stream().collect(Collectors.toMap(BaseEntity::getId,
                i -> i.setProgress(
                        ObjectUtil.isNull(caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS))?ProgressConstants.HUNDRED: (Integer) caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS)
                )
                )
        );
        //将fileIds加入map中,并且fileId中不能为空
        if (ObjectUtil.isNotNull(fileIds)){
            fileIds.forEach(i->map.put(i,new TreasureFileEntity().setProgress(ProgressConstants.HUNDRED)));
        }
        return Result.success(map);
    }


    /**
     * 上传文件
     *
     * @param file 文件
     * @return url
     */
    @Operation(summary = "上传文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.OTHER)
    @PostMapping("/upload")
    public Result<?> commonUpload(@RequestParam("file") MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            //上传整个文件实体类
            return Result.success(treasureFileService.getUploadTreasureInfo(file));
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
    @SuppressWarnings("unchecked")
    @PostMapping("/batch/add")
    public Result<?> batchAdd(@Validated(AddGroup.class) @RequestBody List<TreasureFileEntity> fileList)  {
        String caseId;
        if (!fileList.isEmpty() && StrUtil.isNotBlank(fileList.getFirst().getCaseId())) {
            caseId = fileList.getFirst().getCaseId();
        } else {
            return Result.failed("需要携带专案id");
        }
        // 1.恢复文件为正常状态 (上传时给文件数据设置了禁用状态（逻辑删除）)
        for (TreasureFileEntity treasureFile : fileList) {
            treasureFileService.restoreFile(treasureFile.getCaseId(), treasureFile.getUrl());
        }


        // 3.文件数据入库
        //批量获取fileList的id
        List<String> ids = fileList.stream().map(TreasureFileEntity::getId).toList();
        //数据治理
        if (CollectionUtil.isEmpty(ids)) {
            return Result.failed("没有数据可提取");
        }
        Map<String, Object> resultMap = new HashMap<>();
        String uuid = IdUtil.simpleUUID();
        // 一个文件开启一个 线程进行 处理
        List<CompletableFuture<Void>> completableFutures = new ArrayList<>();

        for (String fileId : ids) {
            // 入库
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                        try {
                            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.TEN);
                            treasureFileService.extractData(fileId, resultMap);
                        } catch (IOException e) {
                            log.error("提取数据失败，fileId: {}", fileId, e);
                            throw new RuntimeException("文件提取失败: " + fileId, e);
                        }
                    }, executor)
                    .thenApplyAsync(res -> {
                        // 补全数据（异步）
                        return treasureFileService.asyncGovernData(uuid, fileId);
                    }, executor)
                    .thenCompose(repeatListener::handleEvent)
                    .exceptionally(ex -> {
                        log.error("文件处理异常，fileId: {}", fileId, ex);
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, -1); // 标记失败
                        return null;
                    });

            completableFutures.add(future);
        }
        // 等待所有任务完成并执行后续处理
        CompletableFuture.allOf(completableFutures.toArray(new CompletableFuture[0]))
                .thenRunAsync(()->repeatListener.duplicateWithSql2(caseId))
                .thenRunAsync(this::handleAllTasksCompleted, executor)
                .exceptionally(ex -> {
                    log.error("所有任务完成后的处理出现异常", ex);
                    return null;
                });
        return Result.success(resultMap);
    }

    @SuppressWarnings("unchecked")
    private void handleAllTasksCompleted() {
        System.out.println(Thread.currentThread().getName() + "handleAllTasksCompleted");
        log.info("所有文件异步处理已完成，开始执行收尾操作...");
        Map<String, TimeDto> timeMap = caffeineUtils.get(CaffeineConstants.TABLE_TIME, Map.class);
        if (timeMap == null || timeMap.isEmpty()) {
            log.warn("未找到时间统计缓存信息");
            return;
        }
        List<TreasureFileEntity> filesToUpdate = new ArrayList<>();
        for (String fileId : timeMap.keySet()) {
            try {
                // 更新缓存状态
                caffeineUtils.put(fileId + "_status", ProgressConstants.HUNDRED);

                TreasureFileEntity file = treasureFileService.getById(fileId);
                if (file == null) {
                    log.warn("文件不存在，fileId: {}", fileId);
                    continue;
                }

                // 跳过重复文件
                if (StrUtil.equals(file.getFileStatus(), TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())) {
                    continue;
                }

                // 构建备注信息
                String remark = buildRemarkMessage(fileId);

                // 设置文件状态与备注
                file.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
                file.setRemarks(remark);

                filesToUpdate.add(file);

            } catch (Exception e) {
                log.error("处理文件收尾逻辑失败，fileId: {}", fileId, e);
            }
        }        // 将进度设为100
        List<String> fileId = treasureFileService.list(
                        new LambdaQueryWrapper<>(TreasureFileEntity.class)
                                .select(TreasureFileEntity::getId))
                .stream()
                .map(TreasureFileEntity::getFileId).toList();
        for (String id : fileId) {
            caffeineUtils.put(id + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
        }


        // 批量更新文件状态
        if (!filesToUpdate.isEmpty()) {
            treasureFileService.updateBatchById(filesToUpdate);
        }

        log.info("收尾操作执行完毕");
    }

    @SuppressWarnings("unchecked")
    private String buildRemarkMessage(String fileId) {
        StringBuilder remark = new StringBuilder("提取成功");

        Map<String, String> transformMap = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);
        if (transformMap != null && !transformMap.isEmpty()) {
            for (Map.Entry<String, String> entry : transformMap.entrySet()) {
                remark.append(";表中的").append(entry.getKey()).append("改成").append(entry.getValue());
            }
        }

        return remark.toString();
    }


    /**
     * 获取数据重复文件
     */
    @Operation(summary = "获取数据重复文件")
    @GetMapping("/getRepeat")
    public Result<?> getRepeat(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile){


        PageUtils.setPageOrderByParams(page, treasureFile.getParams());

        treasureFile.setCreateBy(SecurityUtils.getUserId());
        LambdaQueryWrapper<TreasureFileEntity> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.like(StrUtil.isNotBlank(treasureFile.getFileName()), TreasureFileEntity::getFileName, treasureFile.getFileName());
        queryWrapper.eq(StrUtil.isNotBlank(treasureFile.getStatus()), TreasureFileEntity::getStatus, treasureFile.getStatus());
        queryWrapper.eq(StrUtil.isNotBlank(treasureFile.getFileStatus()), TreasureFileEntity::getFileStatus, treasureFile.getFileStatus());
        List<TreasureFileEntity> records = treasureFileService.list(queryWrapper).stream()
                .filter(i ->
                        StrUtil.equals(i.getStatus(), TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                                || StrUtil.equals(i.getFileStatus(), TreasureFileStatus1Enum.FILE_DUPLICATE.getCode()))
                .toList();

        Set<String> fileIds = records.stream().map(TreasureFileEntity::getFileId).collect(Collectors.toSet());
        List<TreasureFileEntity> newRecords = new ArrayList<>();
        for (String fileId : fileIds) {
            List<TreasureFileEntity> fileEntities = records.stream().filter(i -> i.getFileId().equals(fileId)).toList();
            TreasureFileEntity entity = new TreasureFileEntity();
            BeanUtil.copyProperties(fileEntities.getFirst(),entity);
            entity.setId(fileId);
            //children
            List<TreasureFileEntity> children = new ArrayList<>();
            for (TreasureFileEntity fileEntity : fileEntities) {
                fileEntity.setFileName(fileEntity.getSheetName());
                children.add(fileEntity);
            }
            entity.setChildren(children);
            newRecords.add(entity);

        }

        //防止越界问题
        if (page.getCurrent()<=0){
            page.setCurrent(1);
        }
        int total=newRecords.size();
        Long startIndex=(page.getCurrent()-1)*page.getTotal();
        if (startIndex>=total){
            return Result.success(new PageVo<>(total, Collections.emptyList()));
        }
        newRecords = newRecords.stream().skip(startIndex).limit(page.getSize()).collect(Collectors.toList());
        PageVo<TreasureFileEntity> pageVo = new PageVo<>(total, newRecords);
        return Result.success(pageVo);

    }

//
//    /**
//     * 获取源文件数据重复
//     */
//    @Operation(summary = "获取源文件数据重复")
//    @GetMapping("/repeat")
//    @SuppressWarnings("unchecked")
//    public Result<?> repeat(
//            @RequestParam("fileId") String fileId,
//            @RequestParam("size") Integer size,
//            @RequestParam("current") Integer current,
//            TreasureTransactionEntity treasureTransaction) {
//        //从缓存中获取重复的文件数据
//        List<RepeatVo> repeatVoList = (List<RepeatVo>) caffeineUtils.get("file"+fileId);
//
//        if (ObjectUtil.isNull(repeatVoList)){
//            return Result.failed("重启后重复数据已被清空！");
//        }
//
//        //按照条件过滤
//        repeatVoList = repeatVoList.stream()
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getFeedbackUnit())&&ObjectUtil.isNotNull(treasureTransaction.getFeedbackUnit())&&repeatVo.getFeedbackUnit().contains(treasureTransaction.getFeedbackUnit()))||ObjectUtil.isNull(treasureTransaction.getFeedbackUnit()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getName())&&ObjectUtil.isNotNull(treasureTransaction.getName())&&repeatVo.getName().contains(treasureTransaction.getName()))||ObjectUtil.isNull(treasureTransaction.getName()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getAmount())&&ObjectUtil.isNotNull(treasureTransaction.getAmount())&&repeatVo.getAmount().compareTo(treasureTransaction.getAmount())>0)||ObjectUtil.isNull(treasureTransaction.getAmount()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBalance())&&ObjectUtil.isNotNull(treasureTransaction.getBalance())&&repeatVo.getBalance().compareTo(treasureTransaction.getBalance())>0)||ObjectUtil.isNull(treasureTransaction.getBalance()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBorrowFlag())&&ObjectUtil.isNotNull(treasureTransaction.getBorrowFlag())&&repeatVo.getBorrowFlag().equals(treasureTransaction.getBorrowFlag()))||ObjectUtil.isNull(treasureTransaction.getBorrowFlag()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getTradingTime())&&ObjectUtil.isNotNull(treasureTransaction.getTradingTime())&&repeatVo.getTradingTime().toLocalDate().isEqual(treasureTransaction.getTradingTime().toLocalDate()))||ObjectUtil.isNull(treasureTransaction.getTradingTime()))
//                .collect(Collectors.toList());
//        //防止越界问题
//        if (current<=0){
//            current=1;
//        }
//        int total=repeatVoList.size();
//        Integer startIndex=(current-1)*size;
//        if (startIndex>=total){
//            return Result.success(new PageVo<>(total, Collections.emptyList()));
//        }
//        repeatVoList = repeatVoList.stream().skip(startIndex).limit(size).collect(Collectors.toList());
//        PageVo<RepeatVo> pageVo = new PageVo<>(total, repeatVoList);
//        return Result.success(pageVo);
//    }



    /**
     * 获取异表数据重复
     */

    @Operation(summary = "获取数据重复")
    @GetMapping("/contrast")
    @SuppressWarnings("unchecked")
    public Result<?> duplicate(@RequestParam("fileId") String fileId,
                               @RequestParam("caseId") String caseId,
                               @RequestParam("size") Integer size,
                               @RequestParam("current") Integer current,
                               TreasureTransactionEntity treasureTransaction) {

        List<DuplicateDto> duplicateDtos = (List<DuplicateDto>) caffeineUtils.get(caseId);
        // 过滤出duplicateDtos中transactionEntities中TreasureTransactionEntity的sourceId包含fileId的transactionEntities，返回 List<DuplicateDto>
        if(ObjectUtil.isEmpty(duplicateDtos)){
            return Result.failed("数据重复已经合并无需再操作");
        }
        List<DuplicateDto> repeatVoList = duplicateDtos.stream()
                .filter(dto -> dto.getTransactionEntities() != null &&
                        dto.getTransactionEntities().stream()
                                .anyMatch(entity -> fileId.equals(entity.getSourceId()))
                )
                .toList();
        if (ObjectUtil.isNull(repeatVoList)){
            treasureFileService.changeTreasureFileEntityStatus(fileId);
            return Result.success(new PageVo<>(0, Collections.emptyList()));
        }

//        repeatVoList = repeatVoList.stream()
//                .map(dto -> {
//                    List<TreasureTransactionEntity> filteredEntities = dto.getTransactionEntities().stream()
//                            .filter(entity -> targetId.equals(entity.getId()))
//                            .toList();
//
//                    // 创建新对象或修改原对象都可以
//                    DuplicateDto newDto = new DuplicateDto();
//                    newDto.setHashCodeStr(dto.getHashCodeStr());
//                    newDto.setTransactionEntities(filteredEntities);
//                    return newDto;
//                })
//                .filter(dto -> !dto.getTransactionEntities().isEmpty()) // 可选：排除空列表
//                .toList();


//                repeatVoList = repeatVoList.stream()
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getFeedbackUnit())&&ObjectUtil.isNotNull(treasureTransaction.getFeedbackUnit())&&repeatVo.getFeedbackUnit().contains(treasureTransaction.getFeedbackUnit()))||ObjectUtil.isNull(treasureTransaction.getFeedbackUnit()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getName())&&ObjectUtil.isNotNull(treasureTransaction.getName())&&repeatVo.getName().contains(treasureTransaction.getName()))||ObjectUtil.isNull(treasureTransaction.getName()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getAmount())&&ObjectUtil.isNotNull(treasureTransaction.getAmount())&&repeatVo.getAmount().compareTo(treasureTransaction.getAmount())>0)||ObjectUtil.isNull(treasureTransaction.getAmount()))
//                .filter(repeatVo -> (
//                        ObjectUtil.isNotNull(repeatVo.getBalance())
//                                &&ObjectUtil.isNotNull(treasureTransaction.getBalance())
//                                &&repeatVo.getBalance().compareTo(treasureTransaction.getBalance()) == 0)
//                        ||
//                        ObjectUtil.isNull(treasureTransaction.getBalance()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBorrowFlag())&&ObjectUtil.isNotNull(treasureTransaction.getBorrowFlag())&&repeatVo.getBorrowFlag().equals(treasureTransaction.getBorrowFlag()))||ObjectUtil.isNull(treasureTransaction.getBorrowFlag()))
//                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getTradingTime())&&ObjectUtil.isNotNull(treasureTransaction.getTradingTime())&&repeatVo.getTradingTime().toLocalDate().isEqual(treasureTransaction.getTradingTime().toLocalDate()))||ObjectUtil.isNull(treasureTransaction.getTradingTime()))
//                .collect(Collectors.toList());

        //防止越界问题
        if (current <= 0){
            current = 1;
        }
        int total = repeatVoList.size();
        int startIndex = (current-1)*size;
        if (startIndex>=total){
            return Result.success(new PageVo<>(total, Collections.emptyList()));
        }
        repeatVoList = repeatVoList.stream().skip(startIndex).limit(size).collect(Collectors.toList());
        PageVo<DuplicateDto> pageVo = new PageVo<>(total, repeatVoList);
        return Result.success(pageVo);
    }


    /**
     *
     * 选中合并
     */
    @Operation(summary = "合并去重--当前file跟数据库之间的数据重复")
    @GetMapping("/merge")
    public Result<?> merge(@RequestParam("caseId") String caseId,
                           @RequestParam("fileId")String fileId,
                           @RequestParam("ids") List<String> ids,
                           @RequestParam("hashCodeStr") List<String> hashCodeStr) {
        return Result.success(treasureFileService.merge(caseId,ids,fileId,hashCodeStr));
    }



    /**
     *
     * 异表重复合并--当前file跟数据库之间的数据重复
     */
    @Operation(summary = "合并去重--当前file跟数据库之间的数据重复")
    @GetMapping("/allMerge")
    public Result<?> allMerge( String fileId,String caseId) {
        return Result.success(treasureFileService.allMerge(fileId,caseId));
    }





    /**
     *
     * 全部保留新数据--当前file跟数据库之间的数据重复
     */
    @Operation(summary = "保留新数据--当前file跟数据库之间的数据重复")
    @GetMapping("/allKeepNew")
    public Result<?> allKeepNew( String fileId,String caseId) {
        return Result.success(treasureFileService.allKeepNew(fileId,caseId));
    }



    //

    /**
     * 匹配度 todo
     */
    @Operation(summary = "查询匹配度")
    @GetMapping("/match/{fileId}")
    public Result<?> match(@PathVariable("fileId") String fileId) {
        // 直接从本地缓存中获取当前表头信息
        Set<String> excelHead1= (Set<String>) caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
        List<String> excelHead=new ArrayList<>();
        if (ObjectUtil.isNotNull(excelHead1)){
            excelHead = excelHead1.stream().collect(Collectors.toList());
        }
        //获取全部的规则模板
        return Result.success(treasureFileService.getMatch(excelHead));
    }






    //
//
//    /**
//     * 保留新数据--当前file内的数据重复 todo
//     */
//    @Operation(summary = "保留新数据--当前file内的数据重复")
//    @GetMapping("/retain/{ids}")
//    public Result<?> retain(@PathVariable("ids") List<String> ids) {
//        treasureFileService.retain(ids);
//        return Result.success();
//
//    }
//    /**
//     * 合并去重--当前file内的数据重复
//     */
//    @Operation(summary = "并去重--当前file内的数据重复")
//    @GetMapping("/contrast/{ids}")
//    public Result<?> contrast(@PathVariable("ids") List<String> ids) {
//        //去重
//        treasureFileService.deleteAndMerge(ids);
//        return Result.success();
//
//    }


//    /**
//     *
//     * 保留新数据--当前file跟数据库之间的数据重复
//     */
//    @Operation(summary = "保留新数据--当前file跟数据库之间的数据重复")
//    @GetMapping("/keepNew")
//    public Result<?> keepNew(@RequestParam("fileId") String fileId,@RequestParam("ids") List<String> ids) {
//        treasureFileService.keepNew(fileId,ids);
//        return Result.success();
//
//    }








//    /**
//     *
//     * 全部保留新数据--当前file内的数据重复 todo
//     */
//    @Operation(summary = "保留新数据--当前file内的数据重复")
//    @GetMapping("/allRetain/{fileId}")
//    public Result<?> allRetain(@PathVariable("fileId") String fileId) {
//        treasureFileService.allRetain(fileId);
//        return Result.success();
//
//    }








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
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.INSERT)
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
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureFileEntity treasureFile) {
        return Result.success(treasureFileService.updateById(treasureFile));
    }



//    public class  printer implements Callable<String>{
//        @Override
//        public String call() throws Exception {
//            return "";
//        }
//    }






//     /**
//     * 【数据提取】识别文件数据是否有匹配的转换规则
//     *
//     * @param ids 主键串
//     */
//    @Operation(summary = "【数据提取】识别文件数据是否有匹配的转换规则")
//    @PostMapping("/extract/{ids}")
//    public Result<?> extractData(@PathVariable(value = "ids") List<String> ids) throws IOException {
//
//        return Result.success(resultMap);
//    }

    /**
     * 【数据上传】批量新增数据宝典文件  (需要caseId)
     */



/*
    */
/**
     * 【数据治理】根据匹配的转换规则把文件数据存储到mysql中
     *
     * @param ids 主键串
     *//*

    @Operation(summary = "【数据治理】根据匹配的转换规则把文件数据存储到mysql中")
    @PostMapping("/govern/{ids}")
    public Result<?> governData(@PathVariable List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Result.failed("没有数据可治理");
        }
        String uuid = IdUtil.simpleUUID();
        treasureFileService.asyncGovernData(uuid, ids);
        return Result.success(uuid);
    }
*/

    /**
     * 【重置】把文件状态恢复成 status=0;transformStatus=0
     *
     * @param ids 主键串
     */
    @Operation(summary = "【重置】把文件状态恢复成 status=0;transformStatus=0")
    @PostMapping("/reset/{ids}")
    public Result<?> resetData(@PathVariable("ids") List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Result.failed("没有数据可重置");
        }
        boolean result = treasureFileService.update(new TreasureFileEntity() {{
            setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode());
            setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
            setRemarks("无");
        }}, Wrappers.<TreasureFileEntity>lambdaQuery().in(TreasureFileEntity::getId, ids));
        return Result.success(result);
    }


    /**
     * 【重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)
     */
    @Operation(summary = "【重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)")
    @GetMapping("/clear/soft/{caseId}")
    public Result<?> clearSoft(@PathVariable("caseId") String caseId) {
        return Result.success(transactionInfoService.remove(Wrappers.<TreasureTransactionEntity>lambdaQuery()
                .eq(ObjectUtil.isNotNull(caseId), TreasureTransactionEntity::getCaseId, caseId)
        ));
    }







    @Operation(summary = "获取所有模板信息")
    @GetMapping("/model")
    public Result<?> getModel() {
        // id 和 名称
        LambdaQueryWrapper<TreasureRuleTransformEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(TreasureRuleTransformEntity::getId, TreasureRuleTransformEntity::getName);
        List<TreasureRuleTransformEntity> list = treasureRuleTransformService.list(wrapper);
        List<ModelVo> modelVos = list.stream().map(i -> {
            ModelVo modelVo = new ModelVo();
            modelVo.setValue(i.getName());
            modelVo.setId(i.getId());
            return modelVo;
        }).collect(Collectors.toList());
        return Result.success(modelVos);
    }



    @Operation(summary = "获取模板表头信息")
    @GetMapping("/model/head")
    public Result<?> getModelHead(@RequestParam("fileId") String fileId,@RequestParam("templateId") String templateId) {
        // 获取模板表头
        LambdaQueryWrapper<TreasureRuleTransformEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(TreasureRuleTransformEntity::getRule).eq(TreasureRuleTransformEntity::getId, templateId);
        TreasureRuleTransformEntity treasureRuleTransformEntity = treasureRuleTransformService.getOne(wrapper);
        Map<String, String> ruleDict = treasureRuleTransformEntity.getRuleDict();
        List<String> modelHead=new ArrayList<>();
        //规则表头
        for (String value : ruleDict.values()) {
            if (value.contains(";")){
                String[] values = value.split(";");
                modelHead.addAll(Arrays.asList(values));
            }else {
                modelHead.add(value);
            }
        }
        // 直接从本地缓存中获取当前表头信息
        Set<String> excelHead1= (Set<String>) caffeineUtils.get("head"+fileId);
        List<String> excelHead=new ArrayList<>();
        if (ObjectUtil.isNotNull(excelHead1)){
            excelHead = excelHead1.stream().collect(Collectors.toList());
        }
        ExcelHeadVo excelHeadVo = new ExcelHeadVo();
        excelHeadVo.setExcelHead(excelHead);
        excelHeadVo.setModelHead(modelHead);
        return Result.success(excelHeadVo);
    }











}
