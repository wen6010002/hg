package cn.szhg.tduck.handle;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.adapter.bankStream.FilterManager;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.filter.DynamicKeywordMatcher;
import cn.szhg.tduck.processor.ExcelStreamProcessor;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.TreasureTransactionDto;
import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.service.*;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import cn.szhg.tduck.util.FilePathUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BankStreamHandle implements ExcelStreamHandle, ExcelStreamProcessor {

    private final Executor asyncExecutor;

    private final CaffeineUtils caffeineUtils;

    private final FilterManager filterManager;

    private final RepeatListener repeatListener;

    private final KeyDatesService keyDatesService;

    @Lazy
    @Autowired
    private TreasureFileService treasureFileService;

    private final SnowflakeGenerator snowflakeGenerator;

    private final DynamicKeywordMatcher dynamicKeywordMatcher;

    private final TreasureAccountService treasureAccountService;

    private final TreasureTransactionService transactionInfoService;

    private final TreasureRuleTransformService treasureRuleTransformService;

    private final AdapterBankStreamHandle adapterBankStreamHandle;

    @Override
    public CompletableFuture<Map<String, Object>> saveAllExcelData(List<TreasureFileEntity> fileList) {
        if (fileList == null || fileList.isEmpty()) {
            return CompletableFuture.completedFuture(new HashMap<>());
        }

        String caseId = fileList.getFirst().getCaseId();
        int batchSize = 150; // 每批最多处理 150 个文件
        List<List<TreasureFileEntity>> batches = new ArrayList<>();
        // 分批
        for (int i = 0; i < fileList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, fileList.size());
            batches.add(fileList.subList(i, endIndex));
        }
        // 使用递归或流式串行执行所有批次
        CompletableFuture<Void> chain = CompletableFuture.completedFuture(null);
        long startTime = System.currentTimeMillis();
        for (List<TreasureFileEntity> batch : batches) {
            // 每个批次基于前一个批次完成后再开始
            chain = chain.thenComposeAsync(unused -> processBatch(batch), asyncExecutor);
        }

        // 所有批次完成后，执行最终的 postProcessing 和 duplicateWithSql
        return chain
                .thenRunAsync(treasureAccountService::saveTreasureAccountToDb,asyncExecutor)
                .thenRunAsync(treasureAccountService::fillAnonymousNames,asyncExecutor)
                .thenRunAsync(() -> performDataCompletion(caseId),asyncExecutor)
                .thenRunAsync(() -> repeatListener.duplicateWithSql(caseId, null), asyncExecutor)
                .thenComposeAsync(unused -> {
                    CompletableFuture<Void> task1 = CompletableFuture.runAsync(() -> this.postProcessing(caseId), asyncExecutor);
                    return CompletableFuture.allOf(task1);
                },asyncExecutor)
                .thenApply(unused -> {
                    long endTime = System.currentTimeMillis();
                    long duration = endTime - startTime;
                    long durationInSeconds = duration / 1000; // 转换为秒
                    System.out.println("文件处理完成，caseId:" + caseId + ", 耗时:" + duration + "ms (" + durationInSeconds + "秒)");
                    Map<String, Object> result = new HashMap<>();
                    result.put("caseId", caseId);
                    result.put("status", "success");
                    result.put("message", "所有文件分批处理完成");
                    result.put("totalFiles", fileList.size());
                    result.put("batchCount", batches.size());
                    return result;
                })
                .exceptionally(ex -> {
                    long endTime = System.currentTimeMillis();
                    long duration = endTime - startTime;
                    long durationInSeconds = duration / 1000; // 转换为秒
                    System.out.println("文件处理完成出现异常，caseId:" + caseId + ", 耗时:" + duration + "ms (" + durationInSeconds + "秒)");
                    log.error("分批处理过程中发生异常", ex);
                    System.out.println(ex.getMessage());
                    Map<String, Object> result = new HashMap<>();
                    result.put("caseId", caseId);
                    result.put("status", "failed");
                    result.put("message", "处理失败: " + ex.getMessage());
                    return result;
                });

    }



    /**
     * 填充本方信息
     */
    private void fillOurInfo(TreasureTransactionEntity tx,
                             Map<String, TreasureAccountEntity> accountMap,
                             Map<String, TreasureAccountEntity> cardMap) {
        // 如果本方账号不为空且未填充
        if (StrUtil.isNotBlank(tx.getCurrentCount()) && (StrUtil.isBlank(tx.getName()) || StrUtil.isBlank(tx.getCurrentCard()))
        ) {
            TreasureAccountEntity account = accountMap.get(tx.getCurrentCount());
            if (account != null) {
                tx.setName(account.getName());
                tx.setCurrentCard(account.getCardNumber());
                return;
            }
        }

        // 如果本方卡号不为空且未填充
        if (StrUtil.isNotBlank(tx.getCurrentCard()) &&
                (StrUtil.isBlank(tx.getName()) ||
                        StrUtil.isBlank(tx.getCurrentCount()))) {
            TreasureAccountEntity card = cardMap.get(tx.getCurrentCard());
            if (card != null) {
                tx.setName(card.getName());
                tx.setCurrentCount(card.getAccountNumber());
            }
        }
    }

    /**
     * 填充对方信息
     */
    private void fillTheirInfo(TreasureTransactionEntity tx,
                               Map<String, TreasureAccountEntity> accountMap,
                               Map<String, TreasureAccountEntity> cardMap) {
        // 如果对方账号不为空且未填充
        if (StrUtil.isNotBlank(tx.getTradingCounterpartyCount()) &&
                (StrUtil.isBlank(tx.getTradingCounterpartyName()) || StrUtil.isBlank(tx.getTradingCounterpartyCard()))) {
            TreasureAccountEntity account = accountMap.get(tx.getTradingCounterpartyCount());
            if (account != null) {
                tx.setTradingCounterpartyName(account.getName());
                tx.setTradingCounterpartyCard(account.getCardNumber());
                return;
            }
        }

        // 如果对方卡号不为空且未填充
        if (StrUtil.isNotBlank(tx.getTradingCounterpartyCard()) &&
                (StrUtil.isBlank(tx.getTradingCounterpartyName()) ||
                        StrUtil.isBlank(tx.getTradingCounterpartyCount()))) {
            TreasureAccountEntity card = cardMap.get(tx.getTradingCounterpartyCard());
            if (card != null) {
                tx.setTradingCounterpartyName(card.getName());
                tx.setTradingCounterpartyCount(card.getAccountNumber());
            }
        }
    }



    private void performDataCompletion(String caseId) {
        long startTime = System.currentTimeMillis();

        // 构建查询条件
        LambdaQueryWrapper<TreasureAccountEntity> countWrapper = new LambdaQueryWrapper<>();
        countWrapper.isNotNull(TreasureAccountEntity::getAccountNumber).ne(TreasureAccountEntity::getAccountNumber, "");

        // 查询总记录数
        long totalRecords = treasureAccountService.count(countWrapper);
        int expectedCountSize = (int) (totalRecords / 0.75f) + 1;
        LambdaQueryWrapper<TreasureAccountEntity> cardWrapper = new LambdaQueryWrapper<>();
        cardWrapper.isNotNull(TreasureAccountEntity::getCardNumber).ne(TreasureAccountEntity::getCardNumber, "");

        long totalCarRecords = treasureAccountService.count(cardWrapper);
        int expectedCardSize = (int) (totalCarRecords / 0.75f) + 1;

        // 构建补全字典
        List<TreasureAccountEntity> dictList = treasureAccountService.list();
        Map<String, TreasureAccountEntity> accountMap = new HashMap<>(expectedCountSize);
        Map<String, TreasureAccountEntity> cardMap = new HashMap<>(expectedCardSize);

        for (TreasureAccountEntity entry : dictList) {
            if (StrUtil.isNotBlank(entry.getAccountNumber())) {
                accountMap.put(entry.getAccountNumber(), entry);
            }
            if (StrUtil.isNotBlank(entry.getCardNumber())) {
                cardMap.put(entry.getCardNumber(), entry);
            }
        }

        // 分页处理流水数据
        int batchSize = 10000;

        LambdaQueryWrapper<TreasureTransactionEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(TreasureTransactionEntity::getCaseId, caseId);


        long total = transactionInfoService.count(queryWrapper);
        queryWrapper.select(TreasureTransactionEntity::getId,
                TreasureTransactionEntity::getName,
                TreasureTransactionEntity::getCurrentCount,
                TreasureTransactionEntity::getCurrentCard,
                TreasureTransactionEntity::getTradingCounterpartyName,
                TreasureTransactionEntity::getTradingCounterpartyCard,
                TreasureTransactionEntity::getTradingCounterpartyCount);
        int totalPages = (int) ((total + batchSize - 1) / batchSize);

        for (int currentPage = 1; currentPage <= totalPages; currentPage++) {
            Page<TreasureTransactionEntity> page = new Page<>(currentPage, batchSize);
            IPage<TreasureTransactionEntity> resultPage = transactionInfoService.page(page, queryWrapper);
            List<TreasureTransactionEntity> txList = resultPage.getRecords();

            if (txList.isEmpty()) {
                continue;
            }

            // 并行处理当前批次的数据
            List<CompletableFuture<Void>> futures = new ArrayList<>();

            futures.add(CompletableFuture.runAsync(() -> {
                List<TreasureTransactionEntity> modifiedTxs = new ArrayList<>();

                txList.forEach(tx -> {
                    // 保存原始字段值
                    String originalName = tx.getName();
                    String originalCurrentCard = tx.getCurrentCard();
                    String originalCurrentCount = tx.getCurrentCount();
                    String originalTradingCounterpartyName = tx.getTradingCounterpartyName();
                    String originalTradingCounterpartyCard = tx.getTradingCounterpartyCard();
                    String originalTradingCounterpartyCount = tx.getTradingCounterpartyCount();

                    // 填充本方信息
                    fillOurInfo(tx, accountMap, cardMap);
                    // 填充对方信息
                    fillTheirInfo(tx, accountMap, cardMap);

                    // 判断是否被修改
                    boolean isModified = !Objects.equals(originalName, tx.getName()) ||
                            !Objects.equals(originalCurrentCard, tx.getCurrentCard()) ||
                            !Objects.equals(originalCurrentCount, tx.getCurrentCount()) ||
                            !Objects.equals(originalTradingCounterpartyName, tx.getTradingCounterpartyName()) ||
                            !Objects.equals(originalTradingCounterpartyCard, tx.getTradingCounterpartyCard()) ||
                            !Objects.equals(originalTradingCounterpartyCount, tx.getTradingCounterpartyCount());

                    if (isModified) {
                        modifiedTxs.add(tx);
                    }
                });

                // 只更新被修改的记录
                if (!modifiedTxs.isEmpty()) {
                    System.out.println("修改了：" + modifiedTxs.size() + " 条");
                    transactionInfoService.updateBatchById(modifiedTxs);
                }

            }, asyncExecutor));

            // 等待当前批次任务完成
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("数据补全处理完成，caseId:" + caseId + "，总耗时:" + (endTime - startTime) / 1000 + "s");
    }



    /**
     * 判断字符串是否全为0
     */
    private boolean isAllZeros(String str) {
        if (StrUtil.isBlank(str)) return false;
        return str.matches("^0+$"); // 匹配全0字符串，如 "0", "0000"
    }



    /**
     * 处理单个批次的文件（并行处理）
     */
    private CompletableFuture<Void> processBatch(List<TreasureFileEntity> batch) {
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        // 每个批次一个标志，确保“开始事件”只触发一次
        AtomicBoolean firstSave = new AtomicBoolean(true);

        // 定义要触发的“首次事件”
        Runnable onFirstSave = treasureAccountService::loadDbAccount;
        for (TreasureFileEntity file : batch) {
            String fileId = file.getId();
            CompletableFuture<Void> future = CompletableFuture
                    .runAsync(() -> queryExcelHeadRule(file), asyncExecutor)
                    .thenApplyAsync(unused -> readExcel(file), asyncExecutor)
                    .thenApplyAsync(this::postProcessAfterDataRead, asyncExecutor)
                    .thenAccept(result -> {
                        // 确保只在第一次调用时触发事件
                        if (firstSave.getAndSet(false)) {
                            onFirstSave.run(); // 触发一次
                        }
                        saveBatchExcelData(result); // 正常保存
                    })
                    .exceptionally(ex -> {
                        log.error("单个文件处理失败，fileId: {}", fileId, ex);
                        LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
                                .in(TreasureFileEntity::getId, fileId)
                                .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                                .set(TreasureFileEntity::getRemarks, "提取失败");
                        treasureFileService.update(updateWrapper);
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
                        return null;
                    });
            futures.add(future);
        }


        // 返回一个 CompletableFuture，等该批次所有任务完成
        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
    }




    @Override
    public void queryExcelHeadRule(TreasureFileEntity treasureFile) {
        caffeineUtils.put(treasureFile.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.TEN);
        if (!TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode().equals(treasureFile.getStatus())) {
            log.warn("文件状态不合法，跳过提取: {}", treasureFile);
            return ;
        }

        String fileId = treasureFile.getId();
        String filePath = treasureFile.getFilePath();

        if (StrUtil.isBlank(filePath)) {
            log.warn("文件路径为空，无法提取数据: {}", fileId);
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return ;
        }

        // 1. 读取 Excel 表头
        Map<String, Integer> excelHeadMap = readExcelHeadMap(treasureFile);
        if (excelHeadMap == null) {
            log.error("读取表头失败，文件ID: {}", fileId);
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return ;
        }

        // 2. 获取转换规则列表
        List<TreasureRuleTransformEntity> transformList = treasureRuleTransformService.queryAllRuleList();
        if (CollUtil.isEmpty(transformList)) {
            log.warn("未找到可用转换规则");
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "未找到可用转换规则");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return ;
        }


        // 3. 匹配固定转换规则
        TreasureRuleTransformEntity matchedRule = matchTransformRule(excelHeadMap, transformList);
        if (matchedRule != null) {
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_ING, "提取中");
            treasureFile.setTransformId(matchedRule.getId());
            treasureFileService.updateById(treasureFile);
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
            return ;
        }




        // 4. 执行动态规则过滤器z
        boolean success = executeDynamicFilters(treasureFile);
        if (success) {
            System.out.println("匹配失败");
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "表头匹配失败，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return ;
        }

        // 5. 自动匹配模式-特殊规则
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
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "读取表头失败");
            caffeineUtils.put(treasureFile.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return null;
        }
    }



    /**
     * 在数据初始化之后，为每条交易记录标注重要日期（如节日）
     */
    @Override
    public TreasureTransactionDto postProcessAfterDataRead(TreasureTransactionDto repeatDto) {

        if (ObjectUtil.isEmpty(repeatDto) || CollectionUtil.isEmpty(repeatDto.getInfoList())) {
            return null;
        }
        String fileId = repeatDto.getFileId();
        String caseId = repeatDto.getCaseId();
        LocalDateTime localDateTime = FilePathUtil.getUniqueLocalDateTime();
        List<TreasureTransactionEntity> entities = repeatDto.getInfoList();
        // 获取节假日配置（线程安全，自动加载）
        List<KeyDatesEntity> keyDates = loadKeyDatesFromCache();
        // 为每条记录设置重要日期
        for (TreasureTransactionEntity treasureTransactionEntity : entities) {
            try {
                treasureTransactionEntity.setSourceId(fileId);
                treasureTransactionEntity.setCaseId(caseId);
                treasureTransactionEntity.setCreateTime1(localDateTime).setId(snowflakeGenerator.next().toString());
                treasureTransactionEntity.setCodeStr(treasureTransactionEntity.getHashHf()+"_"+treasureTransactionEntity.getHashMix());
                // 填充姓名组 A  蔡陪凯 李翀 B  李翀 蔡陪凯  A.a = B.a or A.A = B.A or A.A = B.a or  A.a = B.A
                treasureTransactionEntity.buildGroupName();
                // ⚠️新增 添加ac自动机对数据进行匹配
                int size = treasureTransactionEntity.getTradingCounterpartyCount().trim().length();
                if(dynamicKeywordMatcher.containsAnyKeyword(treasureTransactionEntity.getTradingCounterpartyName()) || size == 9 || size == 10){
                    // 如果规则多了要判断可以改成在set方法中先获取这个值在修改这个值
                    treasureTransactionEntity.setRuleCodeStr("1");
                }else{
                    treasureTransactionEntity.setRuleCodeStr("0");
                }
                //  02 11
                annotateImportantDate(treasureTransactionEntity, keyDates);
            } catch (Exception e) {
                log.warn("标注重要日期时发生异常，交易ID: {}, 时间: {}",
                        treasureTransactionEntity.getId(), treasureTransactionEntity.getTradingTime(), e);
                // 失败不中断整体流程
            }
        }
        // 补全名称无效数据
        repeatDto.setInfoList(entities);

        return repeatDto;
    }

    /**
     * 安全地从缓存加载节假日数据，若不存在则从数据库加载并放入缓存
     */
    private List<KeyDatesEntity> loadKeyDatesFromCache() {
        String key = CaffeineConstants.VACATION;

        // 1. 先尝试从缓存获取：期望拿到的是 CompletableFuture<List>
        Object cached = caffeineUtils.get(key);
        if (cached instanceof CompletableFuture) {
            @SuppressWarnings("unchecked")
            CompletableFuture<List<KeyDatesEntity>> future = (CompletableFuture<List<KeyDatesEntity>>) cached;
            try {
                List<KeyDatesEntity> result = future.get(); // 等待加载完成
                return CollectionUtil.isNotEmpty(result) ? result : List.of();
            } catch (InterruptedException | ExecutionException e) {
                log.warn("等待节假日数据加载时出错", e);
                // 可以选择 fallback 到空列表或重试
                return List.of();
            }
        }

        // 2. 缓存中没有，则创建一个异步任务去加载
        CompletableFuture<List<KeyDatesEntity>> loadingTask = CompletableFuture.supplyAsync(() -> {
            log.info("正在从数据库加载节假日数据...");
            List<KeyDatesEntity> list = keyDatesService.list();
            return CollectionUtil.isNotEmpty(list)
                    ? new CopyOnWriteArrayList<>(list)  // 线程安全集合
                    : List.of();
        });

        // 3. 尝试将这个任务放入缓存（原子操作）
        boolean success = caffeineUtils.putIfAbsent(key, loadingTask);

        if (success) {
            log.debug("当前线程成功提交加载任务");
        } else {
            log.debug("已有其他线程提交了加载任务，本线程将复用其结果");
        }

        // 4. 无论是否自己创建的任务，都等待结果
        try {
            return loadingTask.get();
        } catch (InterruptedException | ExecutionException e) {
            log.error("加载节假日数据失败", e);
            return List.of(); // 失败返回空列表
        }
    }

    /**
     * 为单个交易记录标注重要日期
     */
    private void annotateImportantDate(TreasureTransactionEntity entity, List<KeyDatesEntity> keyDates) {
        if (entity.getTradingTime() == null) {
            entity.setImportantDate(null);
            return;
        }
        LocalDate tradeDate = entity.getTradingTime().toLocalDate();
        String importantDates = keyDates.stream()
                .filter(item -> item.getStartDate() != null && item.getEndDate() != null)
                .filter(item -> !tradeDate.isBefore(item.getStartDate()) && !tradeDate.isAfter(item.getEndDate()))
                .map(KeyDatesEntity::getFestivalName)
                .filter(name -> name != null && !name.trim().isEmpty())
                .collect(Collectors.joining(","));
        entity.setImportantDate(importantDates.isEmpty() ? null : importantDates.trim());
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
                //caffeineUtils.put(CaffeineConstants.TRANSFORM + fileId, matchMap);

                //当执行了自动匹配规则时将excelHeadMap更改
                //Map<String,String> transformMap = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);
                if (!matchMap.isEmpty()) {
                    List<String> keysToUpdate = new ArrayList<>();
                    for (String key : excelHeadMap.keySet()) {
                        if (matchMap.containsKey(key)) {
                            keysToUpdate.add(key);
                        }
                    }
                    for (String oldKey : keysToUpdate) {
                        Integer index = excelHeadMap.remove(oldKey);
                        String newKey = matchMap.get(oldKey);
                        if (newKey != null) {
                            excelHeadMap.put(newKey, index);
                        }
                    }
                }
             /*   caffeineUtils.put(CaffeineConstants.TABLE_HEAD + treasureFile.getId(), excelHeadMap);*/
                caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
                treasureFileService.updateById(treasureFile);
            }
        }
    }





    /**
     * 获取与当前表头匹配度最高的规则
     * @param excelHead 表头
     * @return 匹配度最高的规则id
     */
    public String getMatch(List<String> excelHead) {
        double match = 0.0;
        String templateId = "";
        List<TreasureRuleTransformEntity> list = treasureRuleTransformService.queryAllRuleList();
        for (TreasureRuleTransformEntity treasureRuleTransformEntity : list) {
            Map<String, String> ruleMaps = treasureRuleTransformEntity.getRuleDict();
            List<String> ruleMap = ruleMaps.values().stream().toList();
            int count = 0;
            int count1 = 0;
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







    @Override
    public TreasureTransactionDto readExcel(TreasureFileEntity treasureFile) {
        String fileId = treasureFile.getId();
        // 获取数据
        TreasureTransactionDto treasureTransactionDto = getDataList(treasureFile);
        // 获取文件对象
        if (!ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode())
                &&!ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())){
            caffeineUtils.put(fileId+CaffeineConstants.FILE_STATUS, ProgressConstants.SIXTY);
        }
        if (ObjectUtil.isNotNull(treasureTransactionDto)){
            return treasureTransactionDto;
        }
        return new TreasureTransactionDto();
    }




    /**
     * 同表数据重复判断
     * @param treasureFile 文件id
     */
    @SneakyThrows
    @SuppressWarnings("unchecked")
    private TreasureTransactionDto getDataList(TreasureFileEntity treasureFile){
        String fileId = treasureFile.getId();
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
                excelHeadMap = (Map<String, Integer>)caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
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
                            List<TreasureTransactionEntity> transactionEntities = new ArrayList<>();
                            // 获取数据集
                            if(caffeineUtils.get(CaffeineConstants.ADAPTER+treasureFile.getId())!=null){
                                transactionEntities = adapterBankStreamHandle.getDataList(treasureFile, treasureTransform);
                            }else{
                                transactionEntities = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple(inputStream, treasureFile, reflectMap, excelHeadMap);
                            }
                            if(caffeineUtils.get("model"+treasureFile.getId())!=null){
                                transactionEntities.clear();
                                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS, "常量");
                            }
                            if(transactionEntities.isEmpty()&&caffeineUtils.get("model"+treasureFile.getId())==null){
                                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS, "可提取条数为0！");
                            }

                            // 将每一个表格的银行流水数据放在一起
                            treasureTransactionDto.setInfoList(transactionEntities);

                        } catch (Exception e) {
                            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "数据格式出现异常，请检查该文件是否正确！");
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.printf("数据提取异常", e.getMessage());
        }
        return treasureTransactionDto;
    }

    @Override
    public void saveBatchExcelData(TreasureTransactionDto repeatDto) {
        if (ObjectUtil.isNull(repeatDto)) {
            return ;
        }
        String fileId = repeatDto.getFileId();
        TreasureFileEntity treasureFile = treasureFileService.getById(fileId);
        List<TreasureTransactionEntity> infoList = repeatDto.getInfoList();
        try{
            saveData(treasureFile, infoList);
            // 存入账户信息
            treasureAccountService.saveTreasureAccountToMap(infoList);
        }catch (Exception e){
            e.printStackTrace();
        }
        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.SEVENTY);
        log.info("【{}】开始执行数据重复处理", fileId);
        updateFileStatus(treasureFile);
        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.EIGHTY_FIVE);
    }

    /**
     * 补全并保存数据
     * @param treasureFile 文件对象
     * @param infoList 数据集
     */
    private void saveData(TreasureFileEntity treasureFile, List<TreasureTransactionEntity> infoList) {
        if(ObjectUtil.isEmpty(treasureFile) ){
            return ;
        }
        if (CollUtil.isNotEmpty(infoList)) {
            //补全重点日期
            //setFestivalDate(infoList);
            int total = infoList.size();
            int batchSize = TreasureTransformRuleConstants.BATCH_INSERT_NUM;
            int successCount = 0;
            for (int i = 0; i < total; i += batchSize) {
                int end = Math.min(i + batchSize, total);
                List<TreasureTransactionEntity> subList = new ArrayList<>(infoList.subList(i, end));
                boolean result=false;
                try{
                     result = transactionInfoService.saveBatch(subList);
                }catch (Exception e){
                    e.printStackTrace();
                }

                if (result) {
                    successCount += subList.size();
                } else {
                    log.warn("批量插入返回 false，fileId: {}, batch: [{}-{})", treasureFile.getId(), i, end);
                    // 可选：记录失败
                }
            }
            // 所有批次成功
            treasureFileService.updateTreasureFileStatus(
                    treasureFile,
                    TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS,
                    "数据插入成功，共 " + successCount + " 条"
            );
        } else {
            treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS, "可提取的数据条数为0！");
        }

    }


    public void postProcessing(String caseId) {
        caffeineUtils.delete(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + caseId);
        // 删除文件进度缓存
        LambdaQueryWrapper<TreasureFileEntity> select = new LambdaQueryWrapper<TreasureFileEntity>()
                .eq(TreasureFileEntity::getCaseId, caseId)
                .select(TreasureFileEntity::getId).select(TreasureFileEntity::getStatus);
        List<TreasureFileEntity> fileEntities = treasureFileService.list(select);
        fileEntities.forEach(fileEntity -> {
            String id = fileEntity.getId();
            caffeineUtils.delete(id + CaffeineConstants.FILE_STATUS);
            if (!TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode().equals(fileEntity.getStatus())){
                caffeineUtils.delete(CaffeineConstants.TABLE_HEAD + id );
            }
            caffeineUtils.delete(CaffeineConstants.TRANSFORM+ id);
        });

    }

    private void updateFileStatus(TreasureFileEntity treasureFile) {
        if (treasureFile == null) return;

        if (TreasureFileStatusEnum.FILE_DUPLICATE.getCode().equals(treasureFile.getStatus())
                || TreasureFileStatus1Enum.FILE_DUPLICATE.getCode().equals(treasureFile.getFileStatus())) {
            return; // 跳过重复文件
        }
        treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS, null);
    }
}
