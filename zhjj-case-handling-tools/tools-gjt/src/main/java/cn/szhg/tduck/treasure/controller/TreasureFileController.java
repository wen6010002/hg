package cn.szhg.tduck.treasure.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.*;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.entity.TreasureTransactionEntity;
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
import java.util.concurrent.Callable;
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
@RequiredArgsConstructor
@RestController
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
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());
        // todo 为什么要加入使用人过滤
        treasureFile.setCreateBy(SecurityUtils.getUserId());



        //当源文件数据重复时status，进行status的转换
        if (StrUtil.equals(treasureFile.getStatus(),"5")){
             treasureFile= treasureFile.setStatus(null).
                    setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
        }
        // todo  simpleQuery 对性能要求高考虑不要用
//        return Result.success(treasureFileService.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile)));
        Page<TreasureFileEntity> fileEntityPage = treasureFileService.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile));
        List<TreasureFileEntity> records = fileEntityPage.getRecords();
        Set<String> fileIds = records.stream().map(i -> i.getFileId()).collect(Collectors.toSet());
        List<TreasureFileEntity> newRecords = new ArrayList<>();
        for (String fileId : fileIds) {
            List<TreasureFileEntity> fileEntities = records.stream().filter(i -> i.getFileId().equals(fileId)).collect(Collectors.toList());
            if (fileEntities.size()==1){
                // 一个sheet
                newRecords.add(fileEntities.get(0));
            }else{
                TreasureFileEntity entity = new TreasureFileEntity();
                BeanUtil.copyProperties(fileEntities.get(0),entity);
                entity.setId(fileId);
                Integer flag = 0;
                //children
                List<TreasureFileEntity> children = new ArrayList<>();
                for (TreasureFileEntity fileEntity : fileEntities) {

                    fileEntity.setFileName(fileEntity.getSheetName());
                    children.add(fileEntity);
                }
                entity.setChildren(children);
                newRecords.add(entity);
            }
        }
        // 对newRecords按createTime倒序
//        newRecords.sort(Comparator.comparing(TreasureFileEntity::getCreateTime).reversed());
        fileEntityPage.setRecords(newRecords);
        //设置total
        fileEntityPage.setTotal(page.getTotal());
        return Result.success(fileEntityPage);
    }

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

    /**
     * 删除数据宝典文件
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        for (String id : ids) {
            List<TreasureFileEntity> fileLists = treasureFileService.list().stream().filter(item -> item.getFileId().equals(id)).distinct().collect(Collectors.toList());
            List<String> filePaths= treasureFileService.list().stream().filter(item -> item.getFileId().equals(id)).map(TreasureFileEntity::getFilePath).distinct().collect(Collectors.toList());
            if (fileLists.size()==0){
                TreasureFileEntity treasureFileEntity = treasureFileService.getById(id);
                //根据文件id删除对应的交易记录
                transactionInfoService.deleteByFileId(id);
                //逻辑删除文件
                treasureFileService.removeById(id);
                //删除文件
                OssStorageFactory.getStorageService().delete(treasureFileEntity.getFilePath());
                treasureFileService.deleteFile(id, null, null);
            }else{
                for (TreasureFileEntity fileList : fileLists) {
                    //根据文件id删除对应的交易记录
                    transactionInfoService.deleteByFileId(fileList.getId());
                    //逻辑删除文件
                    treasureFileService.removeById(fileList.getId());
                }
                //删除文件
                OssStorageFactory.getStorageService().delete(filePaths.get(0));
                treasureFileService.deleteFile(id, null, null);
            }


        }

        return Result.success(true);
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
            //构建文件路径
            String path = IdUtil.simpleUUID() +
                    CharUtil.DOT +
                    FileUtil.extName(file.getOriginalFilename());

            String url = null;

            try {
                url = OssStorageFactory.getStorageService().upload(file.getInputStream(), path);
            } catch (IOException e) {
                log.debug("上传文件异常:{}",url);
                throw new RuntimeException(e);
            }
//            上传后把文件逻辑删除，在确定上传后文件逻辑恢复，没有恢复的物理删除
            TreasureFileEntity treasureFile = new TreasureFileEntity();
            treasureFile.setFileName(file.getOriginalFilename()).setFilePath(url).setUploadTime(LocalDateTime.now())
                    .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                    .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
            List<TreasureFileEntity>  treasureFileEntities = treasureFileService.getInfo(treasureFile);
            //上传整个文件实体类
            return Result.success(treasureFileEntities);
        }
        return Result.failed("上传文件异常，请联系管理员");
    }


    public class  printer implements Callable<String>{
        @Override
        public String call() throws Exception {
            return "";
        }
    }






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

    //在确定功能上实现一键上传，数据提取和治理

    @Operation(summary = "【数据上传】批量新增数据宝典文件  (需要caseId)")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch/add")
    public Result<?> batchAdd(@Validated(AddGroup.class) @RequestBody List<TreasureFileEntity> fileList) throws IOException, InterruptedException {
        String caseId;
        if (!fileList.isEmpty()) {
            caseId = fileList.get(0).getCaseId();
        } else {
            caseId = null;
        }
        if (StrUtil.isBlank(caseId)) {
            return Result.failed("需要携带专案id");
        }
        for (TreasureFileEntity treasureFile : fileList) {
            // 恢复文件为正常状态 todo 有啥用？
            treasureFileService.restoreFile(treasureFile.getCaseId(), treasureFile.getUrl());
        }


        // 2. 清楚已经删除的文件
        List<TreasureFileEntity> deletedFileList = treasureFileService.selectDeletedFileList(null, SecurityUtils.getUserId());
        //        物理删除文件
        for (TreasureFileEntity deletedFile : deletedFileList) {
            OssStorageFactory.getStorageService().delete(deletedFile.getFilePath());
        }
        treasureFileService.deleteFile(null, null, SecurityUtils.getUserId());



        // 3.文件数据入库
        //批量获取fileList的id
        List<String> ids = fileList.stream().map(TreasureFileEntity::getId).collect(Collectors.toList());
        //数据治理
        if (CollectionUtil.isEmpty(ids)) {
            return Result.failed("没有数据可提取");
        }
        Map<String, Object> resultMap = new HashMap<>();
        String uuid = IdUtil.simpleUUID();
        List<Long> names = new ArrayList<>();
        List<CompletableFuture<Void>> completableFutures=new ArrayList<>();
        for (String fileId : ids) {
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                try {
                    caffeineUtils.put("now", names);
                    caffeineUtils.put(fileId + "_status", 10);
                    treasureFileService.extractData(fileId, resultMap);

                } catch (IOException e) {
                    e.printStackTrace();
                    throw  new RuntimeException(e);
                }
            }, executor).thenApply((res) -> {
                synchronized (names){
                    names.add(Thread.currentThread().threadId());
                }
                System.out.println("成功");
                // 入库 开多条线程
                return treasureFileService.asyncGovernData(uuid, fileId);
            }).thenAccept((result)->{
                repeatListener.handleEvent(result);
                System.out.println(fileId+"11111111111111111111111111111111");
                caffeineUtils.put(fileId + "_status", 100);
            }).exceptionally(throwable -> {
                log.error("文件数据入库失败", throwable);
                throwable.printStackTrace();
                return null;
            });
            completableFutures.add(future);
        }
        CompletableFuture<Void>[] futureArrays = completableFutures.toArray(new CompletableFuture[0]);
        CompletableFuture.allOf(futureArrays).thenRun(()->{
            Map<String, TimeDto> map = caffeineUtils.get("time", Map.class);
            if (ObjectUtil.isNotNull(map)){
                for (String id :map.keySet()){
                    //根据id获取数据
                    List<TreasureTransactionEntity> infoLists= transactionInfoService.selectByFileId(id);
                    for(TreasureTransactionEntity treasureTransactionEntity:infoLists){
                        System.out.println(treasureTransactionEntity.getName());
                    }
                    repeatListener.duplicateWithSql(caseId,id,infoLists);
                    caffeineUtils.put(id + "_status", 100);

                    TreasureFileEntity file = treasureFileService.getById(id);
                    System.out.println(file.getName()+"=============================");
                    if(StrUtil.equals(file.getFileStatus(),TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())){
                        continue;
                    }
                    file.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
                    String remark="提取成功";
                    if(ObjectUtil.isNotNull(caffeineUtils.get("transform"+id))){
                        Map<String,String> map1 = caffeineUtils.get("transform" + id, Map.class);
                        for (String s : map1.keySet()) {
                            remark=remark+";表中的"+s+"改成"+map1.get(s);
                        }
                    }
                    file.setRemarks(remark);
                    updateById(file);

                }
            }
        });
        List<String> fileid = treasureFileService.list(new LambdaQueryWrapper<>(TreasureFileEntity.class).select(TreasureFileEntity::getId)).stream().map(TreasureFileEntity::getFileId).collect(Collectors.toList());
        for (String id : fileid) {
            caffeineUtils.put(id + "_status", 100);
        }
        System.out.println(resultMap);
        return Result.success(resultMap);

    }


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
     * 统计文件的已上传数量，已提取数量，已转换完成数量 (需要caseId)
     */
    @Operation(summary = "统计文件的已上传数量，已提取数量，已转换完成数量  (需要caseId)")
    @GetMapping("/statistics/{caseId}")
    public Result<?> statistics(@PathVariable("caseId") String caseId) {
        //上传文件数量
        long uploadNum=treasureFileService.list().stream().filter(i->ObjectUtil.isNotNull(i.getCaseId())&&StrUtil.equals(i.getCaseId(),caseId))
                .map(TreasureFileEntity::getFileId).distinct().count();

        //已提取数量
        long extractNum = 0;
        List<String> fileIds = treasureFileService.list().stream().filter(i -> ObjectUtil.isNotNull(i.getCaseId()) && i.getCaseId().equals(caseId)).map(TreasureFileEntity::getFileId).distinct().collect(Collectors.toList());
        for (String fileId : fileIds) {

            List<TreasureFileEntity> files = treasureFileService.list().stream().filter(i->i.getFileId().equals(fileId)).collect(Collectors.toList());
            boolean flag=true;
            for (TreasureFileEntity file : files) {
                if (!file.getStatus().equals(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())||file.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())) {
                    flag=false;
                    break;
                }
            }
            if (flag) {
                extractNum++;
            }
        }
        //上传文件数量
        long repeatNum=treasureFileService.list().stream().filter(i->ObjectUtil.isNotNull(i.getCaseId())&&StrUtil.equals(i.getCaseId(),caseId))
                .filter(i->i.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())||i.getStatus().equals(TreasureFileStatusEnum.FILE_DUPLICATE.getCode()))
                .distinct().count();

        Map<String, Long> resultMap = new HashMap<>(2);
        resultMap.put("uploadNum", uploadNum);
        resultMap.put("extractNum", extractNum);
        resultMap.put("repeatNum",repeatNum);
        return Result.success(resultMap);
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

    /**
     * 【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)
     */
    @Operation(summary = "【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)")
    @GetMapping("/clear/delete/{caseId}")
    public Result<?> clearDelete(@PathVariable("caseId") String caseId) {
        //清空上传文件列表
        List<TreasureFileEntity> treasureFileEntities = treasureFileService.query().eq("case_id", caseId).list();
        for (TreasureFileEntity treasureFileEntity : treasureFileEntities) {
            treasureFileService.removeById(treasureFileEntity.getId());
        }
//        //todo 打断现在在运行的线程
//        List<Long> now = (List<Long>) caffeineUtils.get("now");
//        if (ObjectUtil.isNotNull(now)){
//            for (Long s : now) {
//                Thread toInterrupt = InterruptThreadByName.findThreadById(s);
//                if (toInterrupt != null) {
//                    System.out.println(toInterrupt.getName());
//                    toInterrupt.interrupt();
//                }
//            }
//            caffeineUtils.delete("now");
//        }
        return Result.success(transactionInfoService.deleteTransactionByCaseId(caseId));
    }

    /**
     * 获取数据重复
     */
    @Operation(summary = "获取数据重复")
    @GetMapping("/contrast")
    public Result<?> duplicate(@RequestParam("fileId") String fileId, @RequestParam("size") Integer size, @RequestParam("current") Integer current, TreasureTransactionEntity treasureTransaction) {
        List<RepeatVo> repeatVoList = (List<RepeatVo>) caffeineUtils.get(fileId);
        if (ObjectUtil.isNull(repeatVoList)){
            return Result.failed("重启后数据已被清空！");
        }
        //按照条件过滤
        repeatVoList=repeatVoList.stream().filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getFeedbackUnit())&&ObjectUtil.isNotNull(treasureTransaction.getFeedbackUnit())&&repeatVo.getFeedbackUnit().contains(treasureTransaction.getFeedbackUnit()))||ObjectUtil.isNull(treasureTransaction.getFeedbackUnit()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getName())&&ObjectUtil.isNotNull(treasureTransaction.getName())&&repeatVo.getName().contains(treasureTransaction.getName()))||ObjectUtil.isNull(treasureTransaction.getName()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getAmount())&&ObjectUtil.isNotNull(treasureTransaction.getAmount())&&repeatVo.getAmount().compareTo(treasureTransaction.getAmount())>0)||ObjectUtil.isNull(treasureTransaction.getAmount()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBalance())&&ObjectUtil.isNotNull(treasureTransaction.getBalance())&&repeatVo.getBalance().compareTo(treasureTransaction.getBalance())>0)||ObjectUtil.isNull(treasureTransaction.getBalance()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBorrowFlag())&&ObjectUtil.isNotNull(treasureTransaction.getBorrowFlag())&&repeatVo.getBorrowFlag().equals(treasureTransaction.getBorrowFlag()))||ObjectUtil.isNull(treasureTransaction.getBorrowFlag()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getTradingTime())&&ObjectUtil.isNotNull(treasureTransaction.getTradingTime())&&repeatVo.getTradingTime().toLocalDate().isEqual(treasureTransaction.getTradingTime().toLocalDate()))||ObjectUtil.isNull(treasureTransaction.getTradingTime()))
                .collect(Collectors.toList());
        //防止越界问题
        if (current<=0){
            current=1;
        }
        int total=repeatVoList.size();
        Integer startIndex=(current-1)*size;
        if (startIndex>=total){
            return Result.success(new PageVo<>(total, Collections.emptyList()));
        }
        repeatVoList = repeatVoList.stream().skip(startIndex).limit(size).collect(Collectors.toList());
        PageVo<RepeatVo> pageVo = new PageVo<>(total, repeatVoList);
        return Result.success(pageVo);
    }

    /**
     * 获取源文件数据重复
     */
    @Operation(summary = "获取源文件数据重复")
    @GetMapping("/repeat")
    public Result<?> repeat(@RequestParam("fileId") String fileId,@RequestParam("size") Integer size,@RequestParam("current") Integer current,TreasureTransactionEntity treasureTransaction) {


        List<RepeatVo> repeatVoList = (List<RepeatVo>) caffeineUtils.get("file"+fileId);
        if (ObjectUtil.isNull(repeatVoList)){
            return Result.failed("重启后数据已被清空！");
        }

        //按照条件过滤
        //按照条件过滤
        repeatVoList=repeatVoList.stream().filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getFeedbackUnit())&&ObjectUtil.isNotNull(treasureTransaction.getFeedbackUnit())&&repeatVo.getFeedbackUnit().contains(treasureTransaction.getFeedbackUnit()))||ObjectUtil.isNull(treasureTransaction.getFeedbackUnit()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getName())&&ObjectUtil.isNotNull(treasureTransaction.getName())&&repeatVo.getName().contains(treasureTransaction.getName()))||ObjectUtil.isNull(treasureTransaction.getName()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getAmount())&&ObjectUtil.isNotNull(treasureTransaction.getAmount())&&repeatVo.getAmount().compareTo(treasureTransaction.getAmount())>0)||ObjectUtil.isNull(treasureTransaction.getAmount()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBalance())&&ObjectUtil.isNotNull(treasureTransaction.getBalance())&&repeatVo.getBalance().compareTo(treasureTransaction.getBalance())>0)||ObjectUtil.isNull(treasureTransaction.getBalance()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getBorrowFlag())&&ObjectUtil.isNotNull(treasureTransaction.getBorrowFlag())&&repeatVo.getBorrowFlag().equals(treasureTransaction.getBorrowFlag()))||ObjectUtil.isNull(treasureTransaction.getBorrowFlag()))
                .filter(repeatVo -> (ObjectUtil.isNotNull(repeatVo.getTradingTime())&&ObjectUtil.isNotNull(treasureTransaction.getTradingTime())&&repeatVo.getTradingTime().toLocalDate().isEqual(treasureTransaction.getTradingTime().toLocalDate()))||ObjectUtil.isNull(treasureTransaction.getTradingTime()))
                .collect(Collectors.toList());
        //防止越界问题
        if (current<=0){
            current=1;
        }
        int total=repeatVoList.size();
        Integer startIndex=(current-1)*size;
        if (startIndex>=total){
            return Result.success(new PageVo<>(total, Collections.emptyList()));
        }
        repeatVoList = repeatVoList.stream().skip(startIndex).limit(size).collect(Collectors.toList());
        PageVo<RepeatVo> pageVo = new PageVo<>(total, repeatVoList);
        return Result.success(pageVo);
    }

    //保留新数据--当前file内的数据重复
    @Operation(summary = "保留新数据--当前file内的数据重复")
    @GetMapping("/retain/{ids}")
    public Result<?> retain(@PathVariable("ids") List<String> ids) {
        treasureFileService.retain(ids);
        return Result.success();

    }
    //合并去重--当前file内的数据重复
    @Operation(summary = "并去重--当前file内的数据重复")
    @GetMapping("/contrast/{ids}")
    public Result<?> contrast(@PathVariable("ids") List<String> ids) {
        //去重
        treasureFileService.deleteAndMerge(ids);
        return Result.success();

    }

    //保留新数据--当前file跟数据库之间的数据重复
    @Operation(summary = "保留新数据--当前file跟数据库之间的数据重复")
    @GetMapping("/keepNew")
    public Result<?> keepNew(@RequestParam("fileId") String fileId,@RequestParam("ids") List<String> ids) {
        treasureFileService.keepNew(fileId,ids);
        return Result.success();

    }
    //合并去重--当前file跟数据库之间的数据重复
    @Operation(summary = "合并去重--当前file跟数据库之间的数据重复")
    @GetMapping("/merge")
    public Result<?> merge(@RequestParam("fileId") String fileId,@RequestParam("ids") List<String> ids) {
        treasureFileService.merge(fileId,ids);
        return Result.success();
    }

    //全部合并去重--当前file跟数据库之间的数据重复
    @Operation(summary = "合并去重--当前file跟数据库之间的数据重复")
    @GetMapping("/allMerge/{fileid}")
    public Result<?> allMerge(@PathVariable("fileid") String fileId) {
        treasureFileService.allMerge(fileId);
        return Result.success();
    }


    //全部保留新数据--当前file内的数据重复
    @Operation(summary = "保留新数据--当前file内的数据重复")
    @GetMapping("/allRetain/{fileid}")
    public Result<?> allRetain(@PathVariable("fileid") String fileId) {
        treasureFileService.allRetain(fileId);
        return Result.success();

    }
    //全部合并去重--当前file内的数据重复
    @Operation(summary = "并去重--当前file内的数据重复")
    @GetMapping("/allContrast/{fileid}")
    public Result<?> allContrast(@PathVariable("fileid") String fileId) {
        //去重
        treasureFileService.allDeleteAndMerge(fileId);
        return Result.success();

    }

    //全部保留新数据--当前file跟数据库之间的数据重复
    @Operation(summary = "保留新数据--当前file跟数据库之间的数据重复")
    @GetMapping("/allKeepNew/{fileid}")
    public Result<?> allKeepNew(@PathVariable("fileid") String fileId) {
        treasureFileService.allKeepNew(fileId);
        return Result.success();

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

    //匹配度
    @Operation(summary = "查询匹配度")
    @GetMapping("/match/{fileId}")
    public Result<?> match(@PathVariable("fileId") String fileId) {
        // 直接从本地缓存中获取当前表头信息
        Set<String> excelHead1= (Set<String>) caffeineUtils.get("head" + fileId);
        List<String> excelHead=new ArrayList<>();
        if (ObjectUtil.isNotNull(excelHead1)){
            excelHead = excelHead1.stream().collect(Collectors.toList());
        }
        //获取全部的规则模板
        return Result.success(treasureFileService.getMatch(excelHead));
    }



    //查询文件提取进度
    @Operation(summary = "查询文件提取进度")
    @GetMapping("/progress/{caseId}")
    public Result<?> progress(@PathVariable("caseId") String caseId) {
        List<TreasureFileEntity> list = treasureFileService.list(new LambdaQueryWrapper<TreasureFileEntity>()
                .eq(StrUtil.isNotBlank(caseId), TreasureFileEntity::getCaseId, caseId)
                .select(TreasureFileEntity::getId, TreasureFileEntity::getStatus, TreasureFileEntity::getFileStatus,TreasureFileEntity::getRemarks));
        List<String> ids = list.stream().map(i -> i.getId()).collect(Collectors.toList());
        List<String> fileIds = treasureFileService.list().stream().map(i -> i.getFileId()).distinct().filter(i->!ids.contains(i)).collect(Collectors.toList());
        Map<Object,Object> map = list.stream().collect(Collectors.toMap(i -> i.getId(), i -> i.setProgress(ObjectUtil.isNull(caffeineUtils.get(i.getId()+"_status"))?100: (Integer) caffeineUtils.get(i.getId()+"_status"))) );
        //将fileIds加入map中,并且fileId中不能为空
        if (ObjectUtil.isNotNull(fileIds)){
            fileIds.forEach(i->map.put(i,new TreasureFileEntity().setProgress(100)));
        }

        return Result.success(map);
    }


    //获取数据重复文件
    @Operation(summary = "获取数据重复文件")
    @GetMapping("/getRepeat")
    public Result<?> getRepeat(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile){


        PageUtils.setPageOrderByParams(page, treasureFile.getParams());

        //当源文件数据重复时status，进行status的转换
        if (StrUtil.equals(treasureFile.getStatus(),"5")) {
            treasureFile = treasureFile.setStatus(null).
                    setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
        }
        // todo 为什么要加入使用人过滤
        treasureFile.setCreateBy(SecurityUtils.getUserId());
        LambdaQueryWrapper<TreasureFileEntity> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.like(StrUtil.isNotBlank(treasureFile.getFileName()), TreasureFileEntity::getFileName, treasureFile.getFileName());
        queryWrapper.eq(StrUtil.isNotBlank(treasureFile.getStatus()), TreasureFileEntity::getStatus, treasureFile.getStatus());
        queryWrapper.eq(StrUtil.isNotBlank(treasureFile.getFileStatus()), TreasureFileEntity::getFileStatus, treasureFile.getFileStatus());

        List<TreasureFileEntity> records = treasureFileService.list(queryWrapper).stream()
                .filter(i -> StrUtil.equals(i.getStatus(), TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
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






}
