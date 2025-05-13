package cn.szhg.tduck.police.controller;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.police.listener.PoliceRepeatListener;
import cn.szhg.tduck.police.service.PoliceFileService;
import cn.szhg.tduck.police.service.PoliceTransactionService;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.collection.spi.PersistentList;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import static com.baomidou.mybatisplus.extension.toolkit.Db.updateById;

@Tag(name = "关纪通-公安部信息管理模块")
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/police/file")
public class PoliceFileController {
    private final TreasureFileService treasureFileService;

    private final PoliceFileService policeFileService;

    private final CaffeineUtils caffeineUtils;

    private final  PoliceRepeatListener policeRepeatListener;

    @Resource(name = "asyncExecutor")
    private Executor executor;


    private final PoliceRepeatListener repeatListener;

    private final PoliceTransactionService policeTransactionService;

    @PostMapping("/upload")
    public Result<?> upload(
            @RequestParam("file") MultipartFile file, // 直接接收文件
            HttpServletRequest request // 其他参数按需保留
    ) throws IOException {
        if(!file.isEmpty()){
            String path=IdUtil.simpleUUID()+
                    CharUtil.DOT+
                    FileUtil.extName(file.getOriginalFilename());
            String url=null;
            try{
                url= OssStorageFactory.getStorageService().upload(file.getInputStream(),path);
            }catch (Exception e){
                log.debug("上传文件异常:{}",url);
                throw new RuntimeException(e);
            }
            TreasureFileEntity fileEntity = new TreasureFileEntity()
                    .setFileName(file.getOriginalFilename())
                    .setFilePath(url)
                    .setUploadTime(LocalDateTime.now())
                    .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                    .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode())
                    .setCaseId("CASE_20250513");
            List<TreasureFileEntity>  filelist= treasureFileService.getInfo(fileEntity);



            String caseId;
            if (!filelist.isEmpty()) {
                caseId = filelist.get(0).getCaseId();
            } else {
                caseId = null;
            }
            if(StrUtil.isBlank(caseId)){
                return Result.failed("需要携带专案id");
            }

            for(TreasureFileEntity treasureFile:filelist){
                //1.根据传入的文件id恢复文件为正常状态,由于upload中把文件逻辑删除了
                treasureFileService.restoreFile(treasureFile.getCaseId(),treasureFile.getUrl());
            }
            //2.对文件中del_flag=1的文件进行永久删除，排除之前留下来的文件
            List<TreasureFileEntity> deletedFileList = treasureFileService.selectDeletedFileList(null, SecurityUtils.getUserId());
            for(TreasureFileEntity deletedFile:deletedFileList){
                OssStorageFactory.getStorageService().delete(deletedFile.getFilePath());
            }
            treasureFileService.deleteFile(null, null, SecurityUtils.getUserId());


            //3.文件数据入库
            //批量获取fileList的id
            List<String> ids=filelist.stream().map(TreasureFileEntity::getId).collect(Collectors.toList());
            if(CollectionUtil.isEmpty(ids)){
                return Result.failed("没有数据可提取");
            }
            Map<String,Object> resultMap=new HashMap<>();
            String uuid=IdUtil.simpleUUID();
            List<Long>names=new PersistentList<>();
            List<CompletableFuture<Void>> completableFutures=new ArrayList<>();
            // 修改后的代码
            for(String fileId:ids){
                CompletableFuture<Void> future=CompletableFuture.runAsync(()->{
                    caffeineUtils.put("now",names);
                    caffeineUtils.put(fileId+"_status",10);
                    policeFileService.extractData(fileId,resultMap);
                },executor).thenApply((res)->{
                    synchronized (names){
                        names.add(Thread.currentThread().threadId());
                    }
                    return policeFileService.asyncGovernData(uuid,fileId);
                }).thenAccept((result)->{
                    repeatListener.handleEvent(result);
                    System.out.println(fileId+"11111111111111111111111111111111");
                    caffeineUtils.put(fileId+"_status",100);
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
                        List<PeopleCensusEntity> infoLists= policeTransactionService.selectByFileId(id);
                        if(infoLists.isEmpty()){
                            System.out.println("该id没有数据");
                        }
                        for(PeopleCensusEntity peopleCensusEntity:infoLists){
                            System.out.println(peopleCensusEntity);
                        }
                        policeRepeatListener.duplicateWithSql(caseId,id,infoLists);
                        caffeineUtils.put(id + "_status", 100);

                        TreasureFileEntity file1 = treasureFileService.getById(id);
                        System.out.println(file1.getName()+"=============================");
                        if(StrUtil.equals(file1.getFileStatus(), TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())){
                            continue;
                        }
                        file1.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
                        String remark="提取成功";
                        if(ObjectUtil.isNotNull(caffeineUtils.get("transform"+id))){
                            Map<String,String> map1 = caffeineUtils.get("transform" + id, Map.class);
                            for (String s : map1.keySet()) {
                                remark=remark+";表中的"+s+"改成"+map1.get(s);
                            }
                        }
                        file1.setRemarks(remark);
                        updateById(file1);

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
        return Result.failed("上传文件异常，请联系管理员");
    }

    @PostMapping("/batch/add")
    public Result<?> ExtractAdd(@Validated(AddGroup.class) @RequestBody List<TreasureFileEntity> filelist){
        log.info("文件上传开始");
        String caseId;
        if (!filelist.isEmpty()) {
            caseId = filelist.get(0).getCaseId();
        } else {
            caseId = null;
        }
        if(StrUtil.isBlank(caseId)){
            return Result.failed("需要携带专案id");
        }
        for(TreasureFileEntity treasureFile:filelist){
            //1.根据传入的文件id恢复文件为正常状态,由于upload中把文件逻辑删除了
            treasureFileService.restoreFile(treasureFile.getCaseId(),treasureFile.getUrl());
        }
        //2.对文件中del_flag=1的文件进行永久删除，排除之前留下来的文件
        List<TreasureFileEntity> deletedFileList = treasureFileService.selectDeletedFileList(null, SecurityUtils.getUserId());
        for(TreasureFileEntity deletedFile:deletedFileList){
            OssStorageFactory.getStorageService().delete(deletedFile.getFilePath());
        }
        treasureFileService.deleteFile(null, null, SecurityUtils.getUserId());


        //3.文件数据入库
        //批量获取fileList的id
        List<String> ids=filelist.stream().map(TreasureFileEntity::getId).collect(Collectors.toList());
        if(CollectionUtil.isEmpty(ids)){
            return Result.failed("没有数据可提取");
        }
        Map<String,Object> resultMap=new HashMap<>();
        String uuid=IdUtil.simpleUUID();
        List<Long>names=new PersistentList<>();
        List<CompletableFuture<Void>> completableFutures=new ArrayList<>();
        for(String fileId:ids){
            CompletableFuture<Void> future=CompletableFuture.runAsync(()->{
                caffeineUtils.put("now",names);
                caffeineUtils.put(fileId+"_status",10);
                policeFileService.extractData(fileId,resultMap);
            },executor).thenApply((res)->{
                synchronized (names){
                    names.add(Thread.currentThread().threadId());
                }
                return policeFileService.asyncGovernData(uuid,fileId);
            }).thenAccept((result)->{
                repeatListener.handleEvent(result);
                System.out.println(fileId+"11111111111111111111111111111111");
                caffeineUtils.put(fileId+"_status",100);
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
                    List<PeopleCensusEntity> infoLists= policeTransactionService.selectByFileId(id);
                   policeRepeatListener.duplicateWithSql(caseId,id,infoLists);
                    caffeineUtils.put(id + "_status", 100);

                    TreasureFileEntity file = treasureFileService.getById(id);
                    System.out.println(file.getName()+"=============================");
                    if(StrUtil.equals(file.getFileStatus(), TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())){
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

        return Result.success(resultMap);

    }






}
