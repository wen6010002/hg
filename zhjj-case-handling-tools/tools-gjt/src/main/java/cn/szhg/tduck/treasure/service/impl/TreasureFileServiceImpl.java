package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.adapter.bankStream.FilterManager;
import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.*;
import cn.szhg.tduck.filter.DynamicKeywordMatcher;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.dto.TreasureTransactionDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.listener.RepeatListener;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.util.AsyncRunProcessUtils;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import cn.szhg.tduck.treasure.vo.PageVo;
import cn.szhg.tduck.util.FilePathUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;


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

    private final TreasureTransactionService transactionInfoService;

    private final TreasureRuleTransformService treasureRuleTransformService;

    private final CaffeineUtils caffeineUtils;

    private final FilterManager filterManager;

    private final SnowflakeGenerator snowflakeGenerator;

    private final TreasureAccountService treasureAccountService;

    private final DynamicKeywordMatcher dynamicKeywordMatcher;

    private final RepeatListener repeatListener;


    @Resource(name="asyncExecutor")
    private Executor executor;



    @Override
    public Page<TreasureFileEntity> pageTreasureFileEntity(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
        // 1. 设置分页与排序
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());

        // 2. 设置创建人信息
        treasureFile.setCreateBy(SecurityUtils.getUserId());

        // 3. 状态转换：如果 status == "5"，表示重复文件，需转换为新的状态码
        if (ObjectUtil.equals(5, treasureFile.getStatus())) {
            treasureFile.setStatus(null);
            treasureFile.setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
        }

        // 4. 执行分页查询
        Page<TreasureFileEntity> fileEntityPage = this.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile));

        // 5. 数据聚合处理：按 fileId 合并 sheet 数据
        List<TreasureFileEntity> newRecords = groupFileEntities(fileEntityPage.getRecords());

        // 6. 更新分页记录
        fileEntityPage.setRecords(newRecords);

        // 7. 设置总条数（保持不变）
        fileEntityPage.setTotal(page.getTotal());

        return fileEntityPage;
    }
    private List<TreasureFileEntity> groupFileEntities(List<TreasureFileEntity> records) {
        if (CollectionUtil.isEmpty(records)) {
            return Collections.emptyList();
        }

        Map<String, List<TreasureFileEntity>> grouped = records.stream()
                .collect(Collectors.groupingBy(TreasureFileEntity::getId));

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





//
//    /**
//     * 根据路径逻辑恢复文件*
//     *
//     * @param caseId   专案id
//     * @param filePath 路径
//     */
//    @Override
//    public void restoreFile(@Param("caseId") String caseId, String filePath) {
//        baseMapper.restoreFile(caseId, filePath);
//    }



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
        // 2.check文件重复todo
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
                .select(TreasureFileEntity::getId);

        long uploadNum = this.baseMapper.selectCount(uploadWrapper);

        // 2. 查询重复文件数量：fileStatus 或 status 是重复状态
        LambdaQueryWrapper<TreasureFileEntity> repeatWrapper = new LambdaQueryWrapper<>();
        repeatWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .and(wrapper -> wrapper
                        .eq(TreasureFileEntity::getFileStatus, duplicateFileStatus)
                        .or()
                        .eq(TreasureFileEntity::getStatus, duplicateStatus))
                .select(TreasureFileEntity::getId);

        long repeatNum = this.baseMapper.selectCount(repeatWrapper);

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
     * 异步提取数据*
     *
     * @param processKey processKey
     * @param treasureFile 文件对象
     */
    @Override
    public RepeatDto asyncGovernData(String processKey, TreasureFileEntity treasureFile) {
        String fileId = treasureFile.getId();
         // 获取数据
        TreasureTransactionDto treasureTransactionDto = getDataList(processKey, treasureFile);
         // 获取文件对象
         if (!ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode())
                 &&!ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())){
             caffeineUtils.put(fileId+CaffeineConstants.FILE_STATUS, 60);
         }
         if (ObjectUtil.isNotNull(treasureTransactionDto)){
             return new RepeatDto(treasureTransactionDto.getCaseId(),treasureTransactionDto.getFileId(),treasureTransactionDto.getInfoList());
         }
         return new RepeatDto();
    }




    /**
     * 同表数据重复判断
     * @param processKey 唯一键
     * @param treasureFile 文件id
     */
    @SneakyThrows
    @SuppressWarnings("unchecked")
    private TreasureTransactionDto getDataList(String processKey, TreasureFileEntity treasureFile){
        String fileId = treasureFile.getId();
        LocalDateTime localDateTime = FilePathUtil.getUniqueLocalDateTime();
        // 计时器
        TimeInterval timer = DateUtil.timer();

        TreasureTransactionDto treasureTransactionDto = new TreasureTransactionDto();
        // 表头
        Map<String, Integer> excelHeadMap;
        // 规则
        Map<String, String> ruleMap;
        // 映射
        Map<String, List<Integer>> reflectMap;
        //1.将表头的中文信息转化为 数据库中的字段信息 excelHeadMap
        try {
            if (ObjectUtil.isNotNull(treasureFile)
                    && ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                    && ObjectUtil.notEqual(treasureFile.getTransformStatus(), TreasureFileTransformStatusEnum.FILE_TRANSITION_FAILED.getCode())
            ) {
                // 获取文件输入流
                //InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());

                excelHeadMap = (Map<String, Integer>)caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
                //当执行了自动匹配规则时将excelHeadMap更改
                Map<String,String> transformMap = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);

                if (transformMap != null && !transformMap.isEmpty() && excelHeadMap != null) {
                    List<String> keysToUpdate = new ArrayList<>();
                    for (String key : excelHeadMap.keySet()) {
                        if (transformMap.containsKey(key)) {
                            keysToUpdate.add(key);
                        }
                    }

                    for (String oldKey : keysToUpdate) {
                        Integer index = excelHeadMap.remove(oldKey);
                        String newKey = transformMap.get(oldKey);
                        if (newKey != null) {
                            excelHeadMap.put(newKey, index);
                        }
                    }
                }
                //2.读取数据
                // 获取转化规则
                TreasureRuleTransformEntity treasureTransform = treasureRuleTransformService.getById(treasureFile.getTransformId());
                if (ObjectUtil.isNotNull(treasureTransform) && StrUtil.isNotBlank(treasureTransform.getRule())) {
                      ruleMap = treasureTransform.getRuleDict();
                    if (CollUtil.isNotEmpty(ruleMap)) {
                        //AsyncRunProcessUtils.setProcess(processKey, TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + TreasureTransformRuleConstants.PROCESS_START) / fileLen, "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】进行数据读取");
                        // 获取一一对应的映射关系
                        reflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadMap);
                        //  需要重新获取文件流，不然会报错
                        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                        try {
                            //                                获取该文件所属专案id
                            String caseId = treasureFile.getCaseId();
                            treasureTransactionDto.setCaseId(caseId);
                            treasureTransactionDto.setFileId(fileId);
                            // 获取数据集
                            List<TreasureTransactionEntity> transactionEntities = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple(inputStream, treasureFile, reflectMap, excelHeadMap);

                            // 补全字段
                            transactionEntities.forEach(item -> {
                                item.setSourceId(fileId);
                                item.setCaseId(caseId);
                                //item.setStatementAttributes(treasureRuleFilterService.getStatementAttributes(item, attributeRuleList));
                            });
                            // 补全名称无效数据
                            transactionEntities = treasureAccountService.handleCompleteInvalidNameDataByZzh(null, transactionEntities);
                            // 处理数据，把其中的流水属性【其它】根据条件转为【工资】
                            //transactionEntities = transactionInfoService.handleOtherDataToSalaryDataByZzh(treasureFile.getCaseId(), transactionEntities);

                            if (ObjectUtil.isNull(transactionEntities)){
                                treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
                                treasureFile.setRemarks("文件内容为空");
                                baseMapper.updateById(treasureFile);
                            }

                            //利用雪花算法生成id并将创建时间创建出来
                            transactionEntities.forEach(treasureTransactionEntity ->{
                                        treasureTransactionEntity.setCreateTime1(localDateTime).setId(snowflakeGenerator.next().toString());
                                        treasureTransactionEntity.setCodeStr(treasureTransactionEntity.getHashHf()+"_"+treasureTransactionEntity.getHashMix());
                                        // 填充姓名组 A  蔡陪凯 李翀 B  李翀 蔡陪凯  A.a = B.a or A.A = B.A or A.A = B.a or  A.a = B.A
                                        treasureTransactionEntity.buildGroupName();
                                        // ⚠️新增 添加ac自动机对数据进行匹配 todo
                                        if(dynamicKeywordMatcher.containsAnyKeyword(treasureTransactionEntity.getTradingCounterpartyName())){
                                            // 如果规则多了要判断可以改成在set方法中先获取这个值在修改这个值
                                            treasureTransactionEntity.setRuleCodeStr("1");
                                        }else{
                                            treasureTransactionEntity.setRuleCodeStr("0");
                                        }

                                    }
                            );
                            //将每个表格的时间插入到 caffeine 中
                            repeatListener.setFileTime(fileId,localDateTime);
                            // 将每一个表格的银行流水数据放在一起
                            treasureTransactionDto.setInfoList(transactionEntities);

                        } catch (Exception e) {
                            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                            treasureFile.setRemarks("数据格式出现异常，请检查该文件是否正确！");
                            System.out.printf("文件%s，数据提取失败，异常信息%s%n", treasureFile, e.getMessage());
                            //AsyncRunProcessUtils.setProcess(processKey, (TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + 1) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】提取失败");
                            baseMapper.updateById(treasureFile);
                        }
                    }
                }
            }


            //getObject(processKey, timer, successNum, dataSumNum, dataInsertNum, fileLen, caseId);
        } catch (Exception e) {
            long sumCostTime = timer.interval();
            AsyncRunProcessUtils.setProcess(processKey, e.getMessage(), 1, sumCostTime);
            // 使用 printf
            e.printStackTrace();
            System.out.printf("数据提取异常", e.getMessage());
        }
        return treasureTransactionDto;
    }




    @Override
    public void extractData(TreasureFileEntity treasureFile) {
        if (treasureFile == null || !TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode().equals(treasureFile.getStatus())) {
            log.warn("文件状态不合法，跳过提取: {}", treasureFile);
            return;
        }

        String fileId = treasureFile.getId();
        String filePath = treasureFile.getFilePath();

        if (StrUtil.isBlank(filePath)) {
            log.warn("文件路径为空，无法提取数据: {}", fileId);
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 1. 读取 Excel 表头
        Map<String, Integer> excelHeadMap = readExcelHeadMap(treasureFile);
        if (excelHeadMap == null) {
            log.error("读取表头失败，文件ID: {}", fileId);
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 2. 获取转换规则列表
        List<TreasureRuleTransformEntity> transformList = getTransformRules();
        if (CollUtil.isEmpty(transformList)) {
            log.warn("未找到可用转换规则");
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "未找到可用转换规则");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 3. 匹配固定转换规则
        TreasureRuleTransformEntity matchedRule = matchTransformRule(excelHeadMap, transformList);
        if (matchedRule != null) {
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_ING, "提取中");
            treasureFile.setTransformId(matchedRule.getId());
            updateById(treasureFile);
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
            return;
        }

        // 4. 执行动态规则过滤器
        boolean success = executeDynamicFilters(treasureFile);
        if (success) {
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "表头匹配失败，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 5. 自动匹配模式
        autoMatchTransformRule(treasureFile, excelHeadMap, transformList);
    }

    /**
     * 读取Excel文件表头并建立字段映射
     *
     * @param treasureFile 文件实体对象，包含文件路径和状态信息
     * @return Map<String, Integer> 返回表头字段与列索引的映射关系，如果读取失败返回null
     * <p>
     * 该方法从OSS存储下载Excel文件，读取其表头信息并建立字段映射
     * 成功时将表头信息和文件状态存入缓存，并返回字段映射关系
     * 失败时记录错误日志，更新文件状态并返回null
     */
    private Map<String, Integer> readExcelHeadMap(TreasureFileEntity treasureFile) {
        try (InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())) {
            Map<String, Integer> headMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
            if (headMap != null) {
                // 成功读取表头后，将表头信息和文件状态存入缓存
                caffeineUtils.put(CaffeineConstants.TABLE_HEAD + treasureFile.getId(), headMap);
                caffeineUtils.put(treasureFile.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.FIFTEEN);
            }
            return headMap;
        } catch (Exception e) {
            // 读取表头失败，记录错误日志并更新文件状态
            log.error("读取Excel表头失败，文件ID: {}", treasureFile.getId(), e);
            caffeineUtils.put(treasureFile.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
            treasureFile.setRemarks("提取失败1");
            baseMapper.updateById(treasureFile);
            return null;
        }
    }

    /**
     * 统一更新 TreasureFileEntity 的状态和备注信息
     *
     * @param treasureFile 文件实体
     * @param statusEnum   目标状态枚举
     * @param remark       备注信息
     */
    public void updateTreasureFileStatus(TreasureFileEntity treasureFile,
                                          TreasureFileStatusEnum statusEnum,
                                          String remark) {
        treasureFile.setStatus(statusEnum.getCode());
        treasureFile.setRemarks(remark);
        baseMapper.updateById(treasureFile);
        log.info("文件状态更新成功: fileId={}, status={}, remark={}",
                treasureFile.getId(), statusEnum.getLabel(), remark);
    }

    private List<TreasureRuleTransformEntity> getTransformRules() {
        return treasureRuleTransformService.list(Wrappers.<TreasureRuleTransformEntity>lambdaQuery()
                .eq(TreasureRuleTransformEntity::getDelFlag, CommonConstants.FLAG_NO)
                .orderByAsc(TreasureRuleTransformEntity::getSort));
    }

    /**
     * 匹配适用的转换规则
     *
     * @param excelHeadMap      Excel表头字段与列索引的映射关系
     * @param transformList     可用的转换规则列表
     * @return TreasureRuleTransformEntity 返回匹配到的转换规则实体，如果没有匹配的规则返回null
     * <p>
     * 该方法遍历转换规则列表，检查每个规则的字段是否全部存在于Excel表头中
     * 如果所有字段都存在，则认为该规则匹配，返回这个规则
     */
    private TreasureRuleTransformEntity matchTransformRule(Map<String, Integer> excelHeadMap,
                                                           List<TreasureRuleTransformEntity> transformList) {
        for (TreasureRuleTransformEntity rule : transformList) {
            Map<String, String> ruleDict = rule.getRuleDict();
            if (CollUtil.isEmpty(ruleDict)) continue;

            // 检查规则中的所有字段是否都存在于Excel表头中
            boolean isMatch = ruleDict.values().stream()
                    .flatMap(value -> Arrays.stream(value.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR)))
                    .allMatch(excelHeadMap::containsKey);

            if (isMatch) {
                return rule;
            }
        }
        return null;
    }


    /**
     * 执行动态过滤器处理
     *
     * @param treasureFile 文件实体对象，包含需要处理的文件信息
     * @return boolean 返回过滤器执行结果，如果执行出错返回true表示需要继续处理
     * <p>
     * 该方法通过filterManager执行动态过滤器链，对文件进行处理
     * 如果执行过程中出现异常，会记录错误日志并返回true
     */
    private boolean executeDynamicFilters(TreasureFileEntity treasureFile) {
        try {
            return filterManager.executeFilters(treasureFile);
        } catch (Exception e) {
            log.error("执行动态过滤器出错", e);
            return true;
        }
    }

    /**
     * 自动匹配转换规则并建立字段映射关系
     *
     * @param treasureFile      文件实体对象，包含文件基本信息和转换状态
     * @param excelHeadMap      Excel表头字段与列索引的映射关系
     * @param transformList     可用的转换规则列表
     * <p>
     * 该方法通过分析Excel表头字段与转换规则的匹配关系，建立字段映射关系
     * 并将匹配结果存储到缓存中，同时更新文件的转换状态
     */
    private void autoMatchTransformRule(TreasureFileEntity treasureFile,
                                        Map<String, Integer> excelHeadMap,
                                        List<TreasureRuleTransformEntity> transformList) {
        String fileId = treasureFile.getId();
        String tryTransformId = getMatch(new ArrayList<>(excelHeadMap.keySet()));
        TreasureRuleTransformEntity transformEntity = treasureRuleTransformService.getById(tryTransformId);

        if (transformEntity == null) {
            log.warn("未找到自动匹配的规则");
            return;
        }

        Map<String, String> ruleDict = transformEntity.getRuleDict();
        Map<String, String> matchMap = new HashMap<>();
        int count = 2;

        if (CollUtil.isNotEmpty(ruleDict)) {
            // 遍历规则字典，建立字段匹配关系
            for (String dictKey : ruleDict.keySet()) {
                String dictValue = ruleDict.get(dictKey);
                String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);

                // 尝试匹配Excel表头字段
                for (String dictTmp : dictList) {
                    if (!excelHeadMap.containsKey(dictTmp)) {
                        List<String> keys = transformList.stream()
                                .map(TreasureRuleTransformEntity::getRuleDict)
                                .map(map -> map.get(dictKey))
                                .filter(Objects::nonNull)
                                .distinct()
                                .toList();

                        // 找到匹配的字段并建立映射
                        for (String key : keys) {
                            if (excelHeadMap.containsKey(key)) {
                                matchMap.put(key, dictTmp);
                                count--;
                                break;
                            }
                        }
                    }
                    if (count <= 0) break;
                }
            }

            // 如果匹配成功，更新文件转换状态和缓存信息
            if (count >= 0) {
                treasureFile.setTransformId(tryTransformId);
                caffeineUtils.put(CaffeineConstants.TRANSFORM + fileId, matchMap);
                caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
                updateById(treasureFile);
            }
        }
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
                        updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"提取成功");
                    }
                }, executor))
                .toList();

        // 等待所有任务完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get();


//        treasureFileEntities.parallelStream().forEach(entry -> {
//            String fileId = entry.getId();
//            if (transactionInfoService.queryDuplicateCount(caseId, fileId) < 1) {
//                // 3.没有数据重复的文件，则更新文件数据状态
//                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
//                treasureFileEntity.setId(fileId);
//                updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"提取成功");
//            }
//        });
        // 重新判断一下自己的状态
        if (StrUtil.isNotBlank(currentFileId) && transactionInfoService.queryDuplicateCount(caseId, currentFileId) < 1){
            TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
            treasureFileEntity.setId(currentFileId);
            updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"提取成功");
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
            transactionInfoService.remove(transactionEntityLambdaQueryWrapper);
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
        updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"提取成功");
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
        updateTreasureFileStatus(treasureFileEntity,TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,"提取成功");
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
    @Override
    public String getMatch(List<String> excelHead) {
        double match=0.0;
        String templateId="";
        List<TreasureRuleTransformEntity> list = treasureRuleTransformService.list();
        for (TreasureRuleTransformEntity treasureRuleTransformEntity : list) {
            Map<String, String> ruleMaps = treasureRuleTransformEntity.getRuleDict();
             List<String> ruleMap = ruleMaps.values().stream().collect(Collectors.toList());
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





    @Override
    public synchronized List<TreasureFileEntity> getUploadTreasureInfo(MultipartFile file) throws IOException {
        String url = OssStorageFactory.getStorageService().upload(file.getInputStream(), FilePathUtil.generatePath(file.getOriginalFilename()));
        TreasureFileEntity treasureFile = new TreasureFileEntity();
        treasureFile
                .setFileName(file.getOriginalFilename())
                .setFilePath(url)
                .setUploadTime(LocalDateTime.now())
                .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
        //获取文件的信息:
        Workbook workbook = null;
        InputStream inputStream = null;
        List<TreasureFileEntity> treasureFileEntities = new ArrayList<>();
        try{
            inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
            IOUtils.setByteArrayMaxOverride(271676592);
            workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
            //获取其有几个sheet
            int numberOfSheets = workbook.getNumberOfSheets();
            //利用雪花算法生成file_id
            for (int i = 0; i < numberOfSheets; i++) {
                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
                treasureFileEntity.setSheetNum(i);
                treasureFileEntity.setSheetName(workbook.getSheetName(i));
                save(treasureFileEntity);
                treasureFileEntities.add(treasureFileEntity);
            }

        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if(ObjectUtil.isNotNull(workbook)){
                workbook.close();
            }
        }
        return treasureFileEntities;
    }



    @Override
    public Map<String, Object> batchAdd(List<TreasureFileEntity> fileList) {
        String caseId = fileList.getFirst().getCaseId();
        // 1.恢复文件为正常状态 (上传时给文件数据设置了禁用状态（逻辑删除）)
        //fileList.forEach(treasureFile-> this.restoreFile(treasureFile.getCaseId(),treasureFile.getUrl()) );
        // 2.文件数据入库
        String uuid = IdUtil.simpleUUID();
        // 一个文件开启一个 线程进行 处理
        List<CompletableFuture<Void>> completableFutures = new ArrayList<>();

        for (TreasureFileEntity treasureFileEntity : fileList) {
            String fileId = treasureFileEntity.getId();
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                        // todo 提取成固定方法（TreasureFileEntity）
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.TEN);
                        this.extractData(treasureFileEntity);
                    }, executor)
                    .thenApplyAsync(res -> {
                        // 补 全数据（异步）
                        return this.asyncGovernData(uuid, treasureFileEntity);
                    }, executor)
                    .thenCompose(repeatListener::handleEvent)
                    .exceptionally(ex -> {
                        ex.printStackTrace();
                        System.out.println(Thread.currentThread().getName());
                        System.out.println(ex.getMessage());
                        log.error("文件处理异常，fileId: {}", fileId, ex);
                        // 修改文件状态为提取失败
                        LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
                                .in(TreasureFileEntity::getId, fileId)
                                .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                                .set(TreasureFileEntity::getRemarks, "提取失败3");
                        this.update(updateWrapper);
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED); // 标记失败
                        return null;
                    });
            completableFutures.add(future);
        }
//        }
        // 等待所有任务完成并执行后续处理
        CompletableFuture.allOf(completableFutures.toArray(new CompletableFuture[0]))
                .thenRunAsync(()->repeatListener.duplicateWithSql(caseId,null))
                .thenRunAsync(()->repeatListener.postProcessing(caseId))
                .exceptionally(ex -> {
                    log.error("所有任务完成后的处理出现异常", ex);
                    return null;
                });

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
        List<String> filePaths = this.list(wrappers).stream().map(TreasureFileEntity::getUrl).toList();
        filePaths.forEach(filePath -> {
            OssStorageFactory.getStorageService().delete(filePath);
        });
        remove(wrappers);
        // 清空 账号信息 treasure_account
        LambdaQueryWrapper<TreasureAccountEntity> treasureAccountEntityLambdaQueryWrapper = new LambdaQueryWrapper<>();
        treasureAccountService.remove(treasureAccountEntityLambdaQueryWrapper);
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
        PageVo<TreasureFileEntity> pageVo = new PageVo<>((int) filePage.getTotal(), newRecords);
        return pageVo;
    }

    @Override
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
