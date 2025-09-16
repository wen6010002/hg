package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.PageUtils;

import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.handle.BankStreamHandle;
import cn.szhg.tduck.handle.RepeatListener;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.vo.PageVo;
import cn.szhg.tduck.util.FilePathUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2003L;
import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2007U;


/**
 * 数据宝典文件Service业务层处理
 *
 * @author tduck
 * &#064;date  2023-10-17 10:56:24
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureFileServiceImpl extends ServiceImpl<TreasureFileMapper, TreasureFileEntity> implements TreasureFileService {

    private final CaffeineUtils caffeineUtils;

    private final RepeatListener repeatListener;

    private final BankStreamHandle bankStreamHandle;

    private final TreasureAccountService treasureAccountService;

    private final TreasureTransactionService transactionInfoService;

    private final SnowflakeGenerator snowflakeGenerator;

    private final TreasureRuleTransformService treasureRuleTransformService;


    @Resource(name="asyncExecutor")
    private Executor executor;



    @Override
    public Page<TreasureFileEntity> pageTreasureFileEntity(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
        // 1. 设置分页与排序
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());

//        // 2. 设置创建人信息
//        treasureFile.setCreateBy(SecurityUtils.getUserId());

//        // 3. 状态转换：如果 status == "5"，表示重复文件，需转换为新的状态码
//        if (ObjectUtil.equals(5, treasureFile.getStatus())) {
//            treasureFile.setStatus(null);
//            treasureFile.setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
//        }

       /* System.out.println(QueryWrapperUtils.toSimpleQuery(treasureFile));
*/
        LambdaQueryWrapper<TreasureFileEntity> treasureFileEntityLambdaQueryWrapper = new LambdaQueryWrapper<>();
        treasureFileEntityLambdaQueryWrapper
                .eq(TreasureFileEntity::getCaseId, treasureFile.getCaseId())
                .eq(ObjectUtil.isNotNull(treasureFile.getFileStatus()), TreasureFileEntity::getFileStatus, treasureFile.getFileStatus())
                .like(ObjectUtil.isNotNull(treasureFile.getFileName()), TreasureFileEntity::getFileName, treasureFile.getFileName());
        Page<TreasureFileEntity> fileEntityPage = this.page(page, treasureFileEntityLambdaQueryWrapper);

        // 4. 执行分页查询
/*        Page<TreasureFileEntity> fileEntityPage = this.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile));*/
        // 5. 数据聚合处理：按 fileId 合并 sheet 数据
        List<TreasureFileEntity> newRecords = groupFileEntities(fileEntityPage.getRecords());
        // 6. 更新分页记录
        fileEntityPage.setRecords(newRecords);
        // 7. 设置总条数（保持不变）
        LambdaQueryWrapper<TreasureFileEntity> select = new LambdaQueryWrapper<TreasureFileEntity>()
                .eq(TreasureFileEntity::getCaseId, treasureFile.getCaseId())
                .select(TreasureFileEntity::getFileId);
        long count = this.list(select).stream().map(TreasureFileEntity::getFileId).distinct().count();
        // todo 为什么要重新设置
        fileEntityPage.setTotal(count);
        return fileEntityPage;
    }
    private List<TreasureFileEntity> groupFileEntities(List<TreasureFileEntity> records) {
        if (CollectionUtil.isEmpty(records)) {
            return Collections.emptyList();
        }

        Map<String, List<TreasureFileEntity>> grouped = records.stream()
                .collect(Collectors.groupingBy(TreasureFileEntity::getFileId));

        List<TreasureFileEntity> newRecords = new ArrayList<>();

        for (Map.Entry<String, List<TreasureFileEntity>> entry : grouped.entrySet()) {
            List<TreasureFileEntity> entities = entry.getValue();

            if (entities.size() == 1) {
                newRecords.add(entities.getFirst());
            } else {
                TreasureFileEntity parent = new TreasureFileEntity();
                BeanUtil.copyProperties(entities.getFirst(), parent);
                parent.setId(entry.getKey());

                List<TreasureFileEntity> children = entities.stream()
                        .peek(e -> e.setFileName(e.getSheetName()))
                        .toList();

                parent.setChildren(children);
                newRecords.add(parent);
            }
        }

        // 按创建时间倒序排列
        newRecords.sort(Comparator.comparing(TreasureFileEntity::getCreateTime).reversed());
        return newRecords;
    }





    @Override
    public Boolean deleteFileByFileIds(List<String> fileIds,String caseId) {
        LambdaQueryWrapper<TreasureFileEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(TreasureFileEntity::getId, fileIds);
        List<TreasureFileEntity> treasureFileEntities = this.list(wrapper);
        if (!treasureFileEntities.isEmpty()){
            // 1.先删除当前文件数据和文件实体
            treasureFileEntities.forEach(treasureFileEntity -> {
                // 删除文件
                OssStorageFactory.getStorageService().delete(treasureFileEntity.getFilePath());
                // 删除文件表数据
                baseMapper.deleteBatchIds(fileIds);
                // 删除流水数据
                LambdaQueryWrapper<TreasureTransactionEntity> treasureTransactionEntityWrapper = new LambdaQueryWrapper<>();
                treasureTransactionEntityWrapper.in(TreasureTransactionEntity::getSourceId, fileIds);
                transactionInfoService.remove(treasureTransactionEntityWrapper);
            });

        }
        String cacheKey = CacheConstants.JOINT_TRANSACTION_CACHE_KEY + caseId;
        caffeineUtils.delete(cacheKey);
        // 2.check文件重复
        try{
            checkAllFileStatus(caseId,null);
        }catch (Exception e){
            log.error("检查文件数据重复异常",e);
        }
        return Boolean.TRUE;
    }

    @Override
    public Map<String, Long> countFile(String caseId) {
        // 已提取成功状态码
        Integer extractionSuccess = TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode();
        // 文件重复状态码
        String duplicateFileStatus = TreasureFileStatus1Enum.FILE_DUPLICATE.getCode();
        Integer duplicateStatus = TreasureFileStatusEnum.FILE_DUPLICATE.getCode();

        // 1. 查询上传文件数量：case_id == caseId 的所有不同 fileId 数量
        LambdaQueryWrapper<TreasureFileEntity> uploadWrapper = new LambdaQueryWrapper<>();
        uploadWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .isNotNull(TreasureFileEntity::getCaseId)
                .ne(TreasureFileEntity::getCaseId, "")
                .select(TreasureFileEntity::getFileId);

        long uploadNum = this.baseMapper.selectList(uploadWrapper).stream().distinct().count();

        // 2. 查询重复文件数量：fileStatus 或 status 是重复状态
        LambdaQueryWrapper<TreasureFileEntity> repeatWrapper = new LambdaQueryWrapper<>();
        repeatWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .and(wrapper -> wrapper
                        .eq(TreasureFileEntity::getFileStatus, duplicateFileStatus)
                        .or()
                        .eq(TreasureFileEntity::getStatus, duplicateStatus))
                .select(TreasureFileEntity::getFileId);

        long repeatNum = this.baseMapper.selectList(repeatWrapper).stream().distinct().count();

        // 3. 查询每个 fileId 分组，用于判断是否全部 sheet 都提取成功
        LambdaQueryWrapper<TreasureFileEntity> extractGroupWrapper = new LambdaQueryWrapper<>();
        extractGroupWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .ne(TreasureFileEntity::getFileStatus, duplicateFileStatus)
                .groupBy(TreasureFileEntity::getId)
                .select(TreasureFileEntity::getId);

        List<TreasureFileEntity> groupedFiles = this.baseMapper.selectList(extractGroupWrapper);

        long extractNum = 0;
        for (TreasureFileEntity file : groupedFiles) {
            String fileId = file.getId();

            LambdaQueryWrapper<TreasureFileEntity> sheetWrapper = new LambdaQueryWrapper<>();
            sheetWrapper.eq(TreasureFileEntity::getId, fileId)
                    .eq(TreasureFileEntity::getCaseId, caseId);

            List<TreasureFileEntity> sheets = this.baseMapper.selectList(sheetWrapper);

            boolean allExtracted = sheets.stream().allMatch(sheet ->
                    extractionSuccess.equals(sheet.getStatus()) &&
                            !duplicateFileStatus.equals(sheet.getFileStatus())
            );

            if (allExtracted) {
                extractNum++;
            }
        }

        // 4. 返回结果
        Map<String, Long> resultMap = new HashMap<>(8);
        resultMap.put("uploadNum", uploadNum);
        resultMap.put("extractNum", extractNum);
        resultMap.put("repeatNum", repeatNum);
        return resultMap;
    }


    /**
     * 统一更新 TreasureFileEntity 的状态和备注信息
     *
     * @param treasureFile 文件实体
     * @param statusEnum   目标状态枚举
     * @param remark       备注信息
     */
    @Override
    public void updateTreasureFileStatus(TreasureFileEntity treasureFile,
                                          TreasureFileStatusEnum statusEnum,
                                          String remark) {
        treasureFile.setStatus(statusEnum.getCode());
        treasureFile.setRemarks(remark);
        baseMapper.updateById(treasureFile);
        log.info("文件状态更新成功: fileId={}, status={}, remark={}",
                treasureFile.getId(), statusEnum.getLabel(), remark);
    }



    /**
     * @param caseId 专案id
     */
    private void checkAllFileStatus(String caseId,String currentFileId) throws InterruptedException, ExecutionException {
        // 1.直接查询现在所有的数据重复文件对象
        LambdaQueryWrapper<TreasureFileEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TreasureFileEntity::getCaseId, caseId);
        wrapper.eq(TreasureFileEntity::getDelFlag, 0);
        wrapper.eq(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode());
        List<TreasureFileEntity> treasureFileEntities = list(wrapper);

        // 2.判断每个文件是否有数据重复
        List<CompletableFuture<Void>> futures = treasureFileEntities.stream()
                .map(entry -> CompletableFuture.runAsync(() -> {
                    // 执行你的业务逻辑
                    String fileId = entry.getId();
                    if (transactionInfoService.queryDuplicateCount(caseId, fileId) < 1) {
                        // 3.没有数据重复的文件，则更新文件数据状态
                        TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                        treasureFileEntity.setId(fileId);
                        LambdaQueryWrapper<TreasureTransactionEntity> wrapper1 = new LambdaQueryWrapper<>();
                        wrapper1.eq(TreasureTransactionEntity::getSourceId,fileId);
                        wrapper1.eq(TreasureTransactionEntity::getDelFlag,0);
                        long successCount = transactionInfoService.count(wrapper1);
                        updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"数据插入成功，共 " + successCount + " 条");
                    }
                }, executor))
                .toList();

        // 等待所有任务完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get();

        // 重新判断一下自己的状态
        if (StrUtil.isNotBlank(currentFileId) && transactionInfoService.queryDuplicateCount(caseId, currentFileId) < 1){
            TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
            treasureFileEntity.setId(currentFileId);
            LambdaQueryWrapper<TreasureTransactionEntity> wrapper1 = new LambdaQueryWrapper<>();
            wrapper1.eq(TreasureTransactionEntity::getSourceId,currentFileId);
            wrapper1.eq(TreasureTransactionEntity::getDelFlag,0);
            long successCount = transactionInfoService.count(wrapper1);
            updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"数据插入成功，共 " + successCount + " 条");
        }

    }


    /**
     * 选中合并
     * @param caseId 专案id
     * @param ids 没有选中 的同组数据id
     * @param fileId 文件id
     * @param hashCodeStr 同组全选的hashCodeStr
     */
    @Override
    public Boolean merge(String caseId,List<String> ids,String fileId,List<String> hashCodeStr) {
        // 1.删除ids对应的数据
        if (CollectionUtil.isNotEmpty(ids)){
            System.out.println(ids);
            LambdaQueryWrapper<TreasureTransactionEntity> transactionEntityLambdaQueryWrapper = new LambdaQueryWrapper<TreasureTransactionEntity>()
                    .eq(TreasureTransactionEntity::getCaseId, caseId)
                    .in(TreasureTransactionEntity::getId, ids);

            TreasureFileEntity treasureFile = getById(fileId);
            transactionInfoService.remove(transactionEntityLambdaQueryWrapper);
            LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(TreasureTransactionEntity::getSourceId,treasureFile.getId());
            wrapper.eq(TreasureTransactionEntity::getDelFlag,0);
            long successCount = transactionInfoService.count(wrapper);
            treasureFile.setRemarks("数据插入成功，共 " + successCount + " 条");
            updateById(treasureFile);
        }
        // 2. 这里比较复杂，需要修改全部保留的数据的codeStr来解除文件重复。
        // 2.1 查询所有hashCodeStr对应的 ID 然后按照hashCodeStr进行分组
        if (CollectionUtil.isNotEmpty(hashCodeStr)){
            LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.select(TreasureTransactionEntity::getCodeStr, TreasureTransactionEntity::getId)
                    .eq(TreasureTransactionEntity::getCaseId, caseId)
                    .in(TreasureTransactionEntity::getCodeStr, hashCodeStr);
            List<TreasureTransactionEntity> list = transactionInfoService.list(wrapper);
            Map<String, List<TreasureTransactionEntity>> collect = list.stream().collect(Collectors.groupingBy(TreasureTransactionEntity::getCodeStr));
            // 2.2 对每个分组的codeStr后面拼接一个_自增数
            collect.forEach((codeStr, entities) -> {
                for (int i = 0; i < entities.size(); i++) {
                    entities.get(i).setCodeStr(codeStr + "_" + i);
                    transactionInfoService.updateById(entities.get(i));
                }
            });
        }
        // 3.检验其他文件的数据重复是否存在，不存在则修改文件状态
        try{
            checkAllFileStatus(caseId,fileId);
        }catch (Exception e){
            log.error("检查文件数据重复异常",e);
        }
        return Boolean.TRUE;
    }



    /**
     * 全部保留
     * @param fileId 文件id
     */
    @Override
    public Boolean allKeepNew(String fileId,String caseId) {
        // 1.修改本文件的文件重复状态
        TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
        treasureFileEntity.setId(fileId);
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper1 = new LambdaQueryWrapper<>();
        wrapper1.eq(TreasureTransactionEntity::getSourceId,fileId);
        wrapper1.eq(TreasureTransactionEntity::getDelFlag,0);
        long successCount = transactionInfoService.count(wrapper1);
        updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"数据插入成功，共 " + successCount + " 条");
        // 2.检验其他文件的数据重复是否存在，不存在则修改文件状态
        try{
            checkAllFileStatus(caseId,fileId);
        }catch (Exception e){
            log.error("检查文件数据重复异常",e);
        }
        return Boolean.TRUE;

    }

    /**
     * 保留第一个条
     * @param fileId 文件id
     */
    @Override
    public Boolean allMerge(String fileId, String caseId) {
        // 1.修改本文件的文件重复状态
        TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
        treasureFileEntity.setId(fileId);


        // 2.获取本文件中的所有重复数据
        TreasureTransactionEntity treasureTransactionEntity = new TreasureTransactionEntity();
        treasureTransactionEntity.setSourceId(fileId);
        List<DuplicateDto> repeatVoList = repeatListener.duplicateWithSql(caseId, treasureTransactionEntity);
        List<TreasureTransactionEntity> collect = repeatVoList.parallelStream()
                .flatMap(dto -> dto.getTransactionEntities().stream().skip(1))
                .toList();
        // 3.筛选出每个组的非第一个条id,根据ids删除重复数据
        List<String> idsToDelete = collect.stream().map(TreasureTransactionEntity::getId).distinct().toList();
        LambdaQueryWrapper<TreasureTransactionEntity> in = new LambdaQueryWrapper<TreasureTransactionEntity>().in(TreasureTransactionEntity::getId, idsToDelete);
        transactionInfoService.remove(in);

        LambdaQueryWrapper<TreasureTransactionEntity> wrapper1 = new LambdaQueryWrapper<>();
        wrapper1.eq(TreasureTransactionEntity::getSourceId,fileId);
        wrapper1.eq(TreasureTransactionEntity::getDelFlag,0);
        long successCount = transactionInfoService.count(wrapper1);
        updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"数据插入成功，共 " + successCount + " 条");
        // 4.检验其他文件的数据重复是否存在，不存在则修改文件状态
        try{
            checkAllFileStatus(caseId,fileId);
        }catch (Exception e){
            log.error("检查文件数据重复异常",e);
        }
        return Boolean.TRUE;

    }



    /**
     * 获取与当前表头匹配度最高的规则
     * @param excelHead 表头
     * @return 匹配度最高的规则id
     */
    public String getMatch(List<String> excelHead) {
        double match=0.0;
        String templateId="";
        List<TreasureRuleTransformEntity> list = treasureRuleTransformService.queryAllRuleList();
        for (TreasureRuleTransformEntity treasureRuleTransformEntity : list) {
            Map<String, String> ruleMaps = treasureRuleTransformEntity.getRuleDict();
             List<String> ruleMap = ruleMaps.values().stream().toList();
                int count=0;
                int count1=0;
                //规则表头
                for (String value : ruleMap) {
                    if (value.contains(";")){
                        String[] values = value.split(";");
                        for (String v : values) {
                            if (excelHead.contains(v)){
                                count++;
                            }
                            count1++;
                        }
                    }else{
                        if (excelHead.contains(value)){
                            count++;
                        }
                        count1++;
                    }
                }
                double temp= (double) count/count1;
                if (temp>match){
                    match=temp;
                    templateId=treasureRuleTransformEntity.getId();
                }

        }
        return templateId;

    }

    private synchronized void getUpload2003L(InputStream inputStream,TreasureFileEntity treasureFile,List<TreasureFileEntity> treasureFileEntities){
        try(Workbook workbook=new HSSFWorkbook(inputStream)){
            int numberOfSheets = workbook.getNumberOfSheets();
            //利用雪花算法生成file_id
            String fileId = snowflakeGenerator.next().toString();
            for (int i = 0; i < numberOfSheets; i++) {
                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
                treasureFileEntity.setSheetNum(i);
                treasureFileEntity.setFileId(fileId);
                treasureFileEntity.setSheetName(workbook.getSheetName(i));
                save(treasureFileEntity);
                treasureFileEntities.add(treasureFileEntity);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private synchronized void getUpload2007L(InputStream inputStream,TreasureFileEntity treasureFile,List<TreasureFileEntity> treasureFileEntities){
        try(ReadableWorkbook workbook=new ReadableWorkbook(inputStream)){
            int numberOfSheets = workbook.getSheets().toList().size();
            //利用雪花算法生成file_id
            String fileId = snowflakeGenerator.next().toString();
            for (int i = 0; i < numberOfSheets; i++) {
                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
                treasureFileEntity.setSheetNum(i);
                treasureFileEntity.setFileId(fileId);
                treasureFileEntity.setSheetName(workbook.getSheets().toList().get(i).getName());
                save(treasureFileEntity);
                treasureFileEntities.add(treasureFileEntity);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }





    @Override
    public synchronized List<TreasureFileEntity> getUploadTreasureInfo(MultipartFile file,String caseId) throws IOException {
        String filePath=caseId+ File.separator+FilePathUtil.generatePath(file.getOriginalFilename());
        String url = OssStorageFactory.getStorageService().upload(file.getInputStream(), filePath);
        TreasureFileEntity treasureFile = new TreasureFileEntity();
        treasureFile
                .setFileName(file.getOriginalFilename())
                .setFilePath(url)
                .setUploadTime(LocalDateTime.now())
                .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
        //获取文件的信息:
        InputStream inputStream = null;
        List<TreasureFileEntity> treasureFileEntities = new ArrayList<>();
        try{
            inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
            //获取其有几个sheet
            String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
            if(EXCEL_2003L.equals(fileType)){
                getUpload2003L(inputStream, treasureFile, treasureFileEntities);
            }else if(EXCEL_2007U.equals(fileType)){
                getUpload2007L(inputStream, treasureFile, treasureFileEntities);
            }

        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
        return treasureFileEntities;
    }



    @Override
    public Map<String, Object> batchAdd(List<TreasureFileEntity> fileList) {
        // 使用 CountDownLatch 等待Excel数据保存完成
        CountDownLatch latch = new CountDownLatch(1);

        bankStreamHandle.saveAllExcelData(fileList)
                .thenAccept(result -> {
                    System.out.println("最终结果: " + result);
                    latch.countDown(); // 释放锁
                });

        try {
            latch.await(); // 等待Excel数据保存完成
            System.out.println("Excel数据保存完成");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("等待Excel数据保存时被中断", e);
        }

        String caseId = fileList.getFirst().getCaseId();

        // 创建串行任务
        transactionInfoService.addStatementAttributesForCash(caseId);
        transactionInfoService.addStatementAttributesForBank(caseId);
        transactionInfoService.addStatementAttributesForLargeCosummary(caseId);
        return new HashMap<>();
    }




    @Override
    public Map<String, TreasureFileEntity> queryFileProgress(String caseId) {
        if (StrUtil.isBlank(caseId)){
            return new HashMap<>();
        }
        // 1.查询当前 case 的文件列表
        List<TreasureFileEntity> list = this.list(
                new LambdaQueryWrapper<TreasureFileEntity>()
                        .eq(TreasureFileEntity::getCaseId, caseId)
                        .select(TreasureFileEntity::getId, TreasureFileEntity::getStatus, TreasureFileEntity::getFileStatus, TreasureFileEntity::getRemarks)
        );
        // 转化为map
        return list.stream().collect(Collectors.toMap(TreasureFileEntity::getId,
                i -> i.setProgress(
                        ObjectUtil.isNull(caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS))? ProgressConstants.HUNDRED: (Integer) caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS)
                ))
        );
    }

    @Override
    public Boolean clearByCaseId(String caseId) {
        LambdaQueryWrapper<TreasureFileEntity>  wrappers = new LambdaQueryWrapper<TreasureFileEntity>()
                .eq(TreasureFileEntity::getCaseId,caseId);
        // 查询所有的 文件路径
        OssStorageFactory.getStorageService().delete(caseId);
        remove(wrappers);
        // 清空 账号信息 treasure_account
        treasureAccountService.truncateTable();
        String cacheKey = CacheConstants.JOINT_TRANSACTION_CACHE_KEY + caseId;
        caffeineUtils.delete(cacheKey);
        /*caffeineUtils.clear();*/
        return transactionInfoService.deleteTransactionByCaseId(caseId);
    }

    @Override
    public PageVo<DuplicateDto> getContrastData(String fileId, String caseId, Integer size, Integer current, TreasureTransactionEntity treasureTransaction) {
        // 1.直接查询数据库中的数据重复
        treasureTransaction.setSourceId(fileId);
        return paginate(repeatListener.duplicateWithSql(caseId, treasureTransaction), size, current);
    }

    @Override
    public PageVo<TreasureFileEntity> getRepeat(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
        // 设置分页排序参数
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());
        treasureFile.setCreateBy(SecurityUtils.getUserId());

        // 构建查询条件
        LambdaQueryWrapper<TreasureFileEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StrUtil.isNotBlank(treasureFile.getFileName()), TreasureFileEntity::getFileName, treasureFile.getFileName())
                .eq(StrUtil.isNotBlank(treasureFile.getFileStatus()), TreasureFileEntity::getFileStatus, treasureFile.getFileStatus())
                .and(wrapper -> wrapper
                        .eq(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                        .or()
                        .eq(TreasureFileEntity::getFileStatus, TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())
                );

        // 数据库分页查询
        Page<TreasureFileEntity> filePage = page(page, queryWrapper);

        // 按 fileId 分组（假设相同文件用 fileId 标识，而不是 id）
        Map<String, List<TreasureFileEntity>> groupedMap = filePage.getRecords().stream()
                .collect(Collectors.groupingBy(TreasureFileEntity::getId));

        // 聚合为父子结构
        List<TreasureFileEntity> newRecords = groupedMap.values().stream()
                .filter(entities -> !entities.isEmpty())
                .map(entities -> {
                    TreasureFileEntity parent = new TreasureFileEntity();
                    BeanUtil.copyProperties(entities.getFirst(), parent);
                    parent.setId(entities.getFirst().getId()+1); // 可选：parent ID 设置为 fileId

                    List<TreasureFileEntity> children = entities.stream()
                            .peek(e -> e.setFileName(e.getSheetName()))
                            .toList();

                    parent.setChildren(children);
                    return parent;
                })
                .toList();

        // 返回结果
        return new PageVo<>((int) filePage.getTotal(), newRecords);
    }

    @Override
    @SuppressWarnings("unchecked")
    public String match(String fileId) {
        // 直接从本地缓存中获取当前表头信息
        Map<String, Integer>excelHead1= (Map<String, Integer>) caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
        List<String> excelHead = new ArrayList<>();
        if (ObjectUtil.isNotNull(excelHead)){
            excelHead = new ArrayList<>(excelHead1.keySet());
        }
        //获取全部的规则模板
        return getMatch(excelHead);
    }


    private PageVo<DuplicateDto> paginate(List<DuplicateDto> list, int size, int current) {
        if (current <= 0) current = 1;

        int total = list.size();
        int startIndex = (current - 1) * size;

        if (startIndex >= total) {
            return new PageVo<>(total, Collections.emptyList());
        }

        List<DuplicateDto> paginatedList = list.stream()
                .skip(startIndex)
                .limit(size)
                .toList();

        return new PageVo<>(total, paginatedList);
    }





}
