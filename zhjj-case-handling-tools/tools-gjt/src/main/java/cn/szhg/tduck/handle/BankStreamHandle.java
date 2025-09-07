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
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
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

    // 添加数据缓存，用于预加载数据以减少数据库查询
    private final Map<String, Map<String, String>> dataCache = new ConcurrentHashMap<>();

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
                //.thenRunAsync(()->treasureAccountService.saveTreasureAccount(null),asyncExecutor)
                .thenRunAsync(()->performDataCompletion(caseId),asyncExecutor)
                .thenRunAsync(() -> repeatListener.duplicateWithSql(caseId, null), asyncExecutor)
                .thenComposeAsync(unused -> {
                    CompletableFuture<Void> task1=CompletableFuture.runAsync(() -> this.postProcessing(caseId), asyncExecutor);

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

//    private Map<String, TreasureAccountEntity> generateDictMap(String caseId, String type){
//        // 查询 数据 todo 分账号和卡号进行查询
//        List<TreasureAccountEntity> dictList = treasureAccountService.selectAllValidBlankBankAccount(caseId, null);
//        Map<String, TreasureAccountEntity> cardMap = new HashMap<>();
//        Map<String, TreasureAccountEntity> accountMap = new HashMap<>();
//        for (TreasureAccountEntity entry : dictList) {
//            cardMap.put(entry.getCardNumber(), entry);
//            accountMap.put(entry.getAccountNumber(), entry);
//        }
//
//
//        return accountMap;
//
//    }

    /**
     * 填充本方信息
     */
    private void fillOurInfo(TreasureTransactionEntity tx,
                             Map<String, TreasureAccountEntity> accountMap,
                             Map<String, TreasureAccountEntity> cardMap) {
        // 如果本方账号不为空且未填充
        if (StrUtil.isNotBlank(tx.getCurrentCount()) &&
                (StrUtil.isBlank(tx.getName()) ||
                        StrUtil.isBlank(tx.getCurrentCard()))) {
            TreasureAccountEntity account = accountMap.get(tx.getCurrentCount());
            if (account != null) {
                tx.setName(account.getName());
                tx.setCurrentCard(account.getCardNumber());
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
                (StrUtil.isBlank(tx.getTradingCounterpartyName()) ||
                        StrUtil.isBlank(tx.getTradingCounterpartyCard()))) {
            TreasureAccountEntity account = accountMap.get(tx.getTradingCounterpartyCount());
            if (account != null) {
                tx.setTradingCounterpartyName(account.getName());
                tx.setTradingCounterpartyCard(account.getCardNumber());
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

//    private CompletableFuture<Void> performDataCompletion(String caseId) {
//        return CompletableFuture.runAsync(() -> {
//            long startTime = System.currentTimeMillis();
//            try {
//
//                } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }, asyncExecutor);
//    }

    private void performDataCompletion(String caseId){
        long startTime = System.currentTimeMillis();

        // 构建查询条件
        LambdaQueryWrapper<TreasureTransactionEntity> countWrapper = new LambdaQueryWrapper<>();
        countWrapper.eq(TreasureTransactionEntity::getCaseId, caseId).isNotNull(TreasureTransactionEntity::getTradingCounterpartyCount);


        // 查询总记录数
        long totalRecords = transactionInfoService.count(countWrapper);
        int expectedCountSize = (int) (totalRecords / 0.75f) + 1;

        LambdaQueryWrapper<TreasureTransactionEntity> carWrapper = new LambdaQueryWrapper<>();
        carWrapper.eq(TreasureTransactionEntity::getCaseId, caseId).isNotNull(TreasureTransactionEntity::getTradingCounterpartyCount);


        // 查询总记录数
        long totalCarRecords = transactionInfoService.count(carWrapper);
        int expectedCardSize = (int) (totalCarRecords / 0.75f) + 1;

        // 1. 构建补全字典
        List<TreasureAccountEntity> dictList = treasureAccountService.selectAllValidBlankBankAccount(caseId, null);

        // 使用账号和卡号构建双射映射关系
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

        // 2. 分页处理流水数据
        // 每批次处理5000条数据，共4个批次
        int batchSize = 5000;
        int totalBatches = 4;
        for (int currentPage = 1; currentPage <= totalBatches; currentPage++) {
            // 1. 分页查询未补全的流水数据
            Page<TreasureTransactionEntity> page = new Page<>(currentPage, batchSize);
            LambdaQueryWrapper<TreasureTransactionEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(TreasureTransactionEntity::getCaseId, caseId);

            IPage<TreasureTransactionEntity> resultPage = transactionInfoService.page(page, queryWrapper);
            List<TreasureTransactionEntity> txList = resultPage.getRecords();

            if (txList.isEmpty()) break;

            // 2. 并行处理当前批次的数据
            List<CompletableFuture<Void>> futures = new ArrayList<>();

            // 每个批次的数据作为一个整体，提交到线程池中处理
            futures.add(CompletableFuture.runAsync(() -> {
                txList.forEach(tx -> {
                    // 补全本方信息
                    fillOurInfo(tx, accountMap, cardMap);
                    // 补全对方信息
                    fillTheirInfo(tx, accountMap, cardMap);
                });
            }, asyncExecutor));

            // 3. 等待当前批次的所有任务完成
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

            // 4. 批量更新数据库
            transactionInfoService.updateBatchById(txList);
        }

        long endTime = System.currentTimeMillis();
        System.out.println("数据补全处理完成，caseId:" + caseId + "，总耗时:" + (endTime - startTime) / 1000 + "s");

    }



   /* private CompletableFuture<Void> performDataCompletion(String caseId) {
        return CompletableFuture.runAsync(() -> {
            long startTime = System.currentTimeMillis();
            try {
                log.info("开始执行数据补全处理，caseId:{}", caseId);

                // 预先加载所有可能需要的数据到内存
                preloadDataCache(caseId);

                // 查询本方姓名为空但有账号信息的记录
                List<TreasureTransactionEntity> selfEmptyNameList = querySelfEmptyNameWithAccountInfo(caseId);
                // 查询交易对手方姓名为空但有账号信息的记录
                List<TreasureTransactionEntity> counterpartyEmptyNameList = queryCounterpartyEmptyNameWithAccountInfo(caseId);

                log.info("数据查询完成，本方空名记录:{}条，对手方空名记录:{}条，耗时:{}ms",
                        selfEmptyNameList.size(), counterpartyEmptyNameList.size(),
                        System.currentTimeMillis() - startTime);

                // 本方字段处理并行化
                CompletableFuture<Void> selfFutures = CompletableFuture.allOf(
                        CompletableFuture.runAsync(() -> processCurrentCountField(selfEmptyNameList, caseId), asyncExecutor),
                        CompletableFuture.runAsync(() -> processCurrentCardField(selfEmptyNameList, caseId), asyncExecutor),
                        CompletableFuture.runAsync(() -> processQueryCardNumberField(selfEmptyNameList, caseId), asyncExecutor)
                );

                // 交易对手方字段处理并行化
                CompletableFuture<Void> counterpartyFutures = CompletableFuture.allOf(
                        CompletableFuture.runAsync(() -> processTradingCounterpartyCountField(counterpartyEmptyNameList, caseId), asyncExecutor),
                        CompletableFuture.runAsync(() -> processTradingCounterpartyCardField(counterpartyEmptyNameList, caseId), asyncExecutor)
                );

                // 等待所有任务完成
                CompletableFuture.allOf(selfFutures, counterpartyFutures).join();
                selfEmptyNameList.removeIf(entity->!StrUtil.isBlank(entity.getName()));
                counterpartyEmptyNameList.removeIf(entity->!StrUtil.isBlank(entity.getName()));
                // 对处理后仍然为空的姓名进行匿名化处理
                processRemainingEmptyNames(caseId, selfEmptyNameList, counterpartyEmptyNameList);
                long endTime = System.currentTimeMillis();
                log.info("数据补全处理完成，caseId:{}，总耗时:{}ms", caseId, (endTime - startTime));
            } finally {
                // 清理缓存
                dataCache.clear();
                log.info("数据补全缓存已清理");
            }
        }, asyncExecutor);
    }*/

    /**
     * 处理剩余的空姓名记录，进行匿名化处理
     */
    private void processRemainingEmptyNames(String caseId,
                                           List<TreasureTransactionEntity> selfEmptyNameList,
                                           List<TreasureTransactionEntity> counterpartyEmptyNameList) {
        long startTime = System.currentTimeMillis();
        log.info("开始处理剩余空姓名记录的匿名化，caseId:{}", caseId);

        // 创建统一的账号映射（确保相同账号获得相同匿名名）
        Map<String, String> unifiedAccountMap = createUnifiedAccountMapping(selfEmptyNameList, counterpartyEmptyNameList);

        // 更新本方记录
        List<TreasureTransactionEntity> selfToUpdate = updateSelfNames(selfEmptyNameList, unifiedAccountMap);

        // 更新交易对手方记录
        List<TreasureTransactionEntity> counterpartyToUpdate = updateCounterpartyNames(counterpartyEmptyNameList, unifiedAccountMap);

        // 合并并批量更新
        List<TreasureTransactionEntity> allToUpdate = new ArrayList<>();
        allToUpdate.addAll(selfToUpdate);
        allToUpdate.addAll(counterpartyToUpdate);

        if (!allToUpdate.isEmpty()) {
            batchUpdateEntities(allToUpdate);
            log.info("匿名化处理完成，caseId:{}，共更新 {} 条记录", caseId, allToUpdate.size());
        }

        log.info("剩余空姓名记录匿名化处理完成，caseId:{}，耗时:{}ms", caseId, System.currentTimeMillis() - startTime);
    }

    /**
     * 创建统一的账号映射（确保相同账号获得相同匿名名）
     */
    private Map<String, String> createUnifiedAccountMapping(List<TreasureTransactionEntity> selfEmptyList,
                                                            List<TreasureTransactionEntity> counterpartyEmptyList) {
        // 使用LinkedHashMap保持插入顺序
        Map<String, String> accountMap = new LinkedHashMap<>();

        // 按优先级分类收集账号信息
        List<String> accountKeys = new ArrayList<>();      // 账号 (优先级最高)
        List<String> cardKeys = new ArrayList<>();         // 卡号 (优先级中等)
        List<String> queryCardKeys = new ArrayList<>();    // 查询卡号 (优先级最低)

        // 收集本方记录中的账号信息
        for (TreasureTransactionEntity entity : selfEmptyList) {
            if (StrUtil.isBlank(entity.getName())) {
                collectAccountIdentifiersByPriority(entity, true, accountKeys, cardKeys, queryCardKeys);
            }
        }

        // 收集交易对手方记录中的账号信息
        for (TreasureTransactionEntity entity : counterpartyEmptyList) {
            if (StrUtil.isBlank(entity.getTradingCounterpartyName())) {
                collectAccountIdentifiersByPriority(entity, false, accountKeys, cardKeys, queryCardKeys);
            }
        }

        // 去重并保持顺序
        accountKeys = accountKeys.stream().distinct().collect(Collectors.toList());
        cardKeys = cardKeys.stream().distinct().collect(Collectors.toList());
        queryCardKeys = queryCardKeys.stream().distinct().collect(Collectors.toList());

        // 获取当前最大匿名用户编号
        long maxAnonymousNumber = getCurrentMaxAnonymousNumber();
        long currentNumber = maxAnonymousNumber + 1;

        // 创建一个映射来跟踪已经分配的完整账号键到匿名用户名的映射
        Map<String, String> keyToAnonymousNameMap = new HashMap<>();

        // 按照优先级顺序分配匿名用户名
        // 1. 账号优先分配
        for (String accountKey : accountKeys) {
            if (keyToAnonymousNameMap.containsKey(accountKey)) {
                // 如果已经分配过，直接使用已分配的匿名用户名
                accountMap.put(accountKey, keyToAnonymousNameMap.get(accountKey));
            } else {
                // 如果没有分配过，分配新的匿名用户名
                String anonymousName = "匿名用户" + currentNumber;
                accountMap.put(accountKey, anonymousName);
                keyToAnonymousNameMap.put(accountKey, anonymousName);
                currentNumber++;
            }
        }

        // 2. 卡号其次分配
        for (String cardKey : cardKeys) {
            if (keyToAnonymousNameMap.containsKey(cardKey)) {
                // 如果已经分配过，直接使用已分配的匿名用户名
                accountMap.put(cardKey, keyToAnonymousNameMap.get(cardKey));
            } else {
                // 如果没有分配过，分配新的匿名用户名
                String anonymousName = "匿名用户" + currentNumber;
                accountMap.put(cardKey, anonymousName);
                keyToAnonymousNameMap.put(cardKey, anonymousName);
                currentNumber++;
            }
        }

        // 3. 查询卡号最后分配
        for (String queryCardKey : queryCardKeys) {
            if (keyToAnonymousNameMap.containsKey(queryCardKey)) {
                // 如果已经分配过，直接使用已分配的匿名用户名
                accountMap.put(queryCardKey, keyToAnonymousNameMap.get(queryCardKey));
            } else {
                // 如果没有分配过，分配新的匿名用户名
                String anonymousName = "匿名用户" + currentNumber;
                accountMap.put(queryCardKey, anonymousName);
                keyToAnonymousNameMap.put(queryCardKey, anonymousName);
                currentNumber++;
            }
        }

        return accountMap;
    }

    /**
     * 按优先级收集账号标识符
     */
    private void collectAccountIdentifiersByPriority(TreasureTransactionEntity entity, boolean isSelf,
                                                     List<String> accountKeys, List<String> cardKeys, List<String> queryCardKeys) {
        if (isSelf) {
            // 本方账号，按优先级收集
            if (StrUtil.isNotBlank(entity.getCurrentCount()) && !isAllZeros(entity.getCurrentCount())) {
                accountKeys.add("count_" + entity.getCurrentCount());
            } else if (StrUtil.isNotBlank(entity.getCurrentCard()) && !isAllZeros(entity.getCurrentCard())) {
                cardKeys.add("card_" + entity.getCurrentCard());
            } else if (StrUtil.isNotBlank(entity.getQueryCardNumber()) && !isAllZeros(entity.getQueryCardNumber())) {
                queryCardKeys.add("card_" + entity.getQueryCardNumber());
            }
        } else {
            // 对手方账号，按优先级收集（注意：对手方没有查询卡号）
            if (StrUtil.isNotBlank(entity.getTradingCounterpartyCount()) && !isAllZeros(entity.getTradingCounterpartyCount())) {
                accountKeys.add("count_" + entity.getTradingCounterpartyCount());
            } else if (StrUtil.isNotBlank(entity.getTradingCounterpartyCard()) && !isAllZeros(entity.getTradingCounterpartyCard())) {
                cardKeys.add("card_" + entity.getTradingCounterpartyCard());
            }
            // 对手方没有查询卡号字段
        }
    }


//
//    /**
//     * 收集账号标识符
//     */
//    private void collectAccountIdentifiers(TreasureTransactionEntity entity, boolean isSelf, Set<String> accountKeys) {
//        if (isSelf) {
//            // 本方账号
//            if (StrUtil.isNotBlank(entity.getCurrentCount()) && !isAllZeros(entity.getCurrentCount())) {
//                accountKeys.add("count_" + entity.getCurrentCount());
//            }
//            if (StrUtil.isNotBlank(entity.getCurrentCard()) && !isAllZeros(entity.getCurrentCard())) {
//                accountKeys.add("card_" + entity.getCurrentCard());
//            }
//            if (StrUtil.isNotBlank(entity.getQueryCardNumber()) && !isAllZeros(entity.getQueryCardNumber())) {
//                accountKeys.add("card_" + entity.getQueryCardNumber()); // 查询卡号也归类为卡号类型
//            }
//        } else {
//            // 对手方账号
//            if (StrUtil.isNotBlank(entity.getTradingCounterpartyCount()) && !isAllZeros(entity.getTradingCounterpartyCount())) {
//                accountKeys.add("count_" + entity.getTradingCounterpartyCount());
//            }
//            if (StrUtil.isNotBlank(entity.getTradingCounterpartyCard()) && !isAllZeros(entity.getTradingCounterpartyCard())) {
//                accountKeys.add("card_" + entity.getTradingCounterpartyCard());
//            }
//        }
//    }

    /**
     * 统一账号标识（去除类型前缀，只保留账号本身）
     */
    private String unifyAccountKey(String accountKey) {
        if (accountKey.startsWith("count_")) {
            return "count_" + accountKey.substring(6);
        } else if (accountKey.startsWith("card_")) {
            return "card_" + accountKey.substring(5);
        }
        return accountKey;
    }

    /**
     * 获取账号标识符
     */
    private String getAccountIdentifier(TreasureTransactionEntity entity, boolean isSelf) {
        if (isSelf) {
            // 本方账号优先级：currentCount > currentCard > queryCardNumber
            if (StrUtil.isNotBlank(entity.getCurrentCount()) && !isAllZeros(entity.getCurrentCount())) {
                return "count_" + entity.getCurrentCount();
            } else if (StrUtil.isNotBlank(entity.getCurrentCard()) && !isAllZeros(entity.getCurrentCard())) {
                return "card_" + entity.getCurrentCard();
            } else if (StrUtil.isNotBlank(entity.getQueryCardNumber()) && !isAllZeros(entity.getQueryCardNumber())) {
                return "card_" + entity.getQueryCardNumber(); // 查询卡号也归类为卡号类型
            }
        } else {
            // 对手方账号优先级：tradingCounterpartyCount > tradingCounterpartyCard
            if (StrUtil.isNotBlank(entity.getTradingCounterpartyCount()) && !isAllZeros(entity.getTradingCounterpartyCount())) {
                return "count_" + entity.getTradingCounterpartyCount();
            } else if (StrUtil.isNotBlank(entity.getTradingCounterpartyCard()) && !isAllZeros(entity.getTradingCounterpartyCard())) {
                return "card_" + entity.getTradingCounterpartyCard();
            }
        }
        return null;
    }

    /**
     * 更新本方姓名
     */
    private List<TreasureTransactionEntity> updateSelfNames(List<TreasureTransactionEntity> selfList,
                                                           Map<String, String> accountMap) {
        List<TreasureTransactionEntity> toUpdate = new ArrayList<>();

        for (TreasureTransactionEntity entity : selfList) {
            if (StrUtil.isBlank(entity.getName())) {
                String identifier = getAccountIdentifier(entity, true);
                if (identifier != null) {
                    // 使用统一的账号标识获取匿名名
                    String unifiedKey = unifyAccountKey(identifier);
                    if (accountMap.containsKey(unifiedKey)) {
                        entity.setName(accountMap.get(unifiedKey));
                        entity.buildGroupName();
                        toUpdate.add(entity);
                    }
                }
            }
        }

        return toUpdate;
    }

    /**
     * 更新交易对手方姓名
     */
    private List<TreasureTransactionEntity> updateCounterpartyNames(List<TreasureTransactionEntity> counterpartyList,
                                                                  Map<String, String> accountMap) {
        List<TreasureTransactionEntity> toUpdate = new ArrayList<>();

        for (TreasureTransactionEntity entity : counterpartyList) {
            if (StrUtil.isBlank(entity.getTradingCounterpartyName())) {
                String identifier = getAccountIdentifier(entity, false);
                if (identifier != null) {
                    // 使用统一的账号标识获取匿名名
                    String unifiedKey = unifyAccountKey(identifier);
                    if (accountMap.containsKey(unifiedKey)) {
                        entity.setTradingCounterpartyName(accountMap.get(unifiedKey));
                        entity.buildGroupName();
                        toUpdate.add(entity);
                    }
                }
            }
        }

        return toUpdate;
    }

    /**
     * 获取当前数据库中最大的匿名用户编号
     */
    private long getCurrentMaxAnonymousNumber() {
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(condition -> condition.likeRight(TreasureTransactionEntity::getName, "匿名用户")
                        .or()
                        .likeRight(TreasureTransactionEntity::getTradingCounterpartyName, "匿名用户"));

        List<TreasureTransactionEntity> existingAnonymousUsers = transactionInfoService.list(wrapper);
        long maxNumber = 0;

        for (TreasureTransactionEntity user : existingAnonymousUsers) {
            // 检查本方姓名
            if (StrUtil.isNotBlank(user.getName()) && user.getName().startsWith("匿名用户")) {
                try {
                    long number = Long.parseLong(user.getName().substring(4));
                    maxNumber = Math.max(maxNumber, number);
                } catch (NumberFormatException e) {
                    // 忽略解析失败的情况
                    e.printStackTrace();
                }
            }

            // 检查交易对手方姓名
            if (StrUtil.isNotBlank(user.getTradingCounterpartyName()) && user.getTradingCounterpartyName().startsWith("匿名用户")) {
                try {
                    long number = Long.parseLong(user.getTradingCounterpartyName().substring(4));
                    maxNumber = Math.max(maxNumber, number);
                } catch (NumberFormatException e) {
                    // 忽略解析失败的情况
                    e.printStackTrace();
                }
            }
        }

        return maxNumber;
    }

    /**
     * 批量更新实体
     */
    private void batchUpdateEntities(List<TreasureTransactionEntity> entities) {
        if (entities.isEmpty()) {
            return;
        }

        int batchSize = 1000;
        for (int i = 0; i < entities.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, entities.size());
            List<TreasureTransactionEntity> batch = entities.subList(i, endIndex);
            
            // 使用LambdaUpdateWrapper进行精准更新，避免更新整个实体对象
            for (TreasureTransactionEntity entity : batch) {
                LambdaUpdateWrapper<TreasureTransactionEntity> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(TreasureTransactionEntity::getId, entity.getId());
                
                // 只更新非空的字段
                if (StrUtil.isNotBlank(entity.getName())) {
                    updateWrapper.set(TreasureTransactionEntity::getName, entity.getName());
                }
                if (StrUtil.isNotBlank(entity.getTradingCounterpartyName())) {
                    updateWrapper.set(TreasureTransactionEntity::getTradingCounterpartyName, entity.getTradingCounterpartyName());
                }
                
                transactionInfoService.update(updateWrapper);
            }
        }
    }

    /**
     * 查询本方姓名为空但有账号信息的记录
     */
    private List<TreasureTransactionEntity> querySelfEmptyNameWithAccountInfo(String caseId) {
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TreasureTransactionEntity::getCaseId, caseId)
                .and(nameCondition -> nameCondition.isNull(TreasureTransactionEntity::getName)
                        .or()
                        .eq(TreasureTransactionEntity::getName, ""))
                .and(fieldCondition -> fieldCondition.isNotNull(TreasureTransactionEntity::getCurrentCount)
                        .or()
                        .isNotNull(TreasureTransactionEntity::getCurrentCard)
                        .or()
                        .isNotNull(TreasureTransactionEntity::getQueryCardNumber));

        return transactionInfoService.list(wrapper);
    }

    /**
     * 查询交易对手方姓名为空但有账号信息的记录
     */
    private List<TreasureTransactionEntity> queryCounterpartyEmptyNameWithAccountInfo(String caseId) {
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TreasureTransactionEntity::getCaseId, caseId)
                .and(nameCondition -> nameCondition.isNull(TreasureTransactionEntity::getTradingCounterpartyName)
                        .or()
                        .eq(TreasureTransactionEntity::getTradingCounterpartyName, ""))
                .and(fieldCondition -> fieldCondition.isNotNull(TreasureTransactionEntity::getTradingCounterpartyCount)
                        .or()
                        .isNotNull(TreasureTransactionEntity::getTradingCounterpartyCard));

        return transactionInfoService.list(wrapper);
    }

    /**
     * 处理 tradingCounterpartyCount 字段的数据补全（批量更新版本）
     */
    private void processTradingCounterpartyCountField(List<TreasureTransactionEntity> allList, String caseId) {
        long startTime = System.currentTimeMillis();
        log.info("开始处理 tradingCounterpartyCount 字段的数据补全，caseId:{}", caseId);

        // 筛选 tradingCounterpartyCount 非空但交易对手姓名为空的记录
        List<TreasureTransactionEntity> counterpartyCountList = allList.stream()
                .filter(entity -> StrUtil.isNotEmpty(entity.getTradingCounterpartyCount()) &&
                        StrUtil.isBlank(entity.getTradingCounterpartyName())&&!isAllZeros(entity.getTradingCounterpartyCount()))
                .collect(Collectors.toList());

        // 按 tradingCounterpartyCount 分组处理
        Map<String, List<TreasureTransactionEntity>> groupByCounterpartyCount = counterpartyCountList.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getTradingCounterpartyCount));

        // 收集所有需要更新的记录
        List<TreasureTransactionEntity> allToUpdate = new ArrayList<>();

        for (Map.Entry<String, List<TreasureTransactionEntity>> entry : groupByCounterpartyCount.entrySet()) {
            List<TreasureTransactionEntity> groupList = entry.getValue();
            String validName = findValidNameByTradingCounterpartyCount(groupList);
            if (StrUtil.isNotBlank(validName)) {
                fillEmptyCounterpartyNameInGroup(groupList, validName, allToUpdate, "tradingCounterpartyCount");
            }
        }

        // 批量更新数据库
        if (!allToUpdate.isEmpty()) {
            // 分批进行批量更新，避免单次更新数据量过大
            int batchSize = 1000;
            int totalUpdated = 0;

            for (int i = 0; i < allToUpdate.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, allToUpdate.size());
                List<TreasureTransactionEntity> batch = allToUpdate.subList(i, endIndex);

                // 使用批量更新
                boolean success = transactionInfoService.updateBatchById(batch);
                if (success) {
                    totalUpdated += batch.size();
                }
            }

            log.info("tradingCounterpartyCount 字段数据补全完成，caseId:{}，更新 {} 条记录，耗时:{}ms",
                    caseId, totalUpdated, System.currentTimeMillis() - startTime);
        } else {
            log.info("tradingCounterpartyCount 字段数据补全完成，caseId:{}，无需更新记录，耗时:{}ms",
                    caseId, System.currentTimeMillis() - startTime);
        }
    }

    /**
     * 处理 tradingCounterpartyCard 字段的数据补全（批量更新版本）
     */
    private void processTradingCounterpartyCardField(List<TreasureTransactionEntity> allList, String caseId) {
        long startTime = System.currentTimeMillis();
        log.info("开始处理 tradingCounterpartyCard 字段的数据补全，caseId:{}", caseId);

        // 筛选 tradingCounterpartyCard 非空但交易对手姓名为空的记录
        List<TreasureTransactionEntity> counterpartyCardList = allList.stream()
                .filter(entity -> StrUtil.isNotEmpty(entity.getTradingCounterpartyCard()) &&
                        StrUtil.isBlank(entity.getTradingCounterpartyName())&&StrUtil.isBlank(entity.getTradingCounterpartyCount())&&!isAllZeros(entity.getTradingCounterpartyCard()))
                .collect(Collectors.toList());

        // 按 tradingCounterpartyCard 分组处理
        Map<String, List<TreasureTransactionEntity>> groupByCounterpartyCard = counterpartyCardList.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getTradingCounterpartyCard));

        // 收集所有需要更新的记录
        List<TreasureTransactionEntity> allToUpdate = new ArrayList<>();

        for (Map.Entry<String, List<TreasureTransactionEntity>> entry : groupByCounterpartyCard.entrySet()) {
            List<TreasureTransactionEntity> groupList = entry.getValue();
            String validName = findValidNameByTradingCounterpartyCard(groupList);
            if (StrUtil.isNotBlank(validName)) {
                fillEmptyCounterpartyNameInGroup(groupList, validName, allToUpdate, "tradingCounterpartyCard");
            }
        }

        // 批量更新数据库
        if (!allToUpdate.isEmpty()) {
            // 分批进行批量更新，避免单次更新数据量过大
            int batchSize = 1000;
            int totalUpdated = 0;

            for (int i = 0; i < allToUpdate.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, allToUpdate.size());
                List<TreasureTransactionEntity> batch = allToUpdate.subList(i, endIndex);

                // 使用批量更新
                boolean success = transactionInfoService.updateBatchById(batch);
                if (success) {
                    totalUpdated += batch.size();
                }
            }

            log.info("tradingCounterpartyCard 字段数据补全完成，caseId:{}，更新 {} 条记录，耗时:{}ms",
                    caseId, totalUpdated, System.currentTimeMillis() - startTime);
        } else {
            log.info("tradingCounterpartyCard 字段数据补全完成，caseId:{}，无需更新记录，耗时:{}ms",
                    caseId, System.currentTimeMillis() - startTime);
        }
    }


    /**
     * 根据 tradingCounterpartyCount 查找有效姓名（使用缓存）
     */
    private String findValidNameByTradingCounterpartyCount(List<TreasureTransactionEntity> groupList) {
        if (CollectionUtil.isEmpty(groupList)) {
            return null;
        }

        String counterpartyCount = groupList.getFirst().getTradingCounterpartyCount();

        // 优先从缓存中查找
        Map<String, String> counterpartyCache = dataCache.get("counterparty");
        Map<String, String> selfCache = dataCache.get("self");

        if (counterpartyCache != null) {
            String name = counterpartyCache.get("count_" + counterpartyCount);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        if (selfCache != null) {
            String name = selfCache.get("count_" + counterpartyCount);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        return null; // 缓存中未找到
    }

    /**
     * 根据 tradingCounterpartyCard 查找有效姓名（使用缓存）
     */
    private String findValidNameByTradingCounterpartyCard(List<TreasureTransactionEntity> groupList) {
        if (CollectionUtil.isEmpty(groupList)) {
            return null;
        }

        String counterpartyCard = groupList.getFirst().getTradingCounterpartyCard();

        // 优先从缓存中查找
        Map<String, String> counterpartyCache = dataCache.get("counterparty");
        Map<String, String> selfCache = dataCache.get("self");

        if (counterpartyCache != null) {
            String name = counterpartyCache.get("card_" + counterpartyCard);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        if (selfCache != null) {
            String name = selfCache.get("card_" + counterpartyCard);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        return null; // 缓存中未找到
    }

    /**
     * 为分组中的记录填充交易对手姓名
     */
    private void fillEmptyCounterpartyNameInGroup(List<TreasureTransactionEntity> groupList,
                                                  String name,
                                                  List<TreasureTransactionEntity> toUpdateList,
                                                  String fieldName) {
        for (TreasureTransactionEntity entity : groupList) {
            if (StrUtil.isBlank(entity.getTradingCounterpartyName())) {
                entity.setTradingCounterpartyName(name);
                entity.buildGroupName();
                toUpdateList.add(entity);
            }
        }
    }
    /**
     * 处理 currentCount 字段的数据补全（批量更新版本）
     */
    private void processCurrentCountField(List<TreasureTransactionEntity> allList, String caseId) {
        long startTime = System.currentTimeMillis();
        log.info("开始处理 currentCount 字段的数据补全，caseId:{}", caseId);

        // 筛选 currentCount 非空且非全零的记录
        List<TreasureTransactionEntity> currentCountList = allList.stream()
                .filter(entity -> StrUtil.isNotEmpty(entity.getCurrentCount()) &&
                        !isAllZeros(entity.getCurrentCount()))
                .collect(Collectors.toList());

        // 按 currentCount 分组处理
        Map<String, List<TreasureTransactionEntity>> groupByCurrentCount = currentCountList.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getCurrentCount));

        // 收集所有需要更新的记录
        List<TreasureTransactionEntity> allToUpdate = new ArrayList<>();

        for (Map.Entry<String, List<TreasureTransactionEntity>> entry : groupByCurrentCount.entrySet()) {
            List<TreasureTransactionEntity> groupList = entry.getValue();
            String validName = findValidNameByCurrentCount(groupList);
            if (StrUtil.isNotBlank(validName)) {
                fillEmptyNameInGroup(groupList, validName, allToUpdate);
            }
        }

        // 批量更新数据库
        if (!allToUpdate.isEmpty()) {
            // 分批进行批量更新，避免单次更新数据量过大
            int batchSize = 1000;
            int totalUpdated = 0;

            for (int i = 0; i < allToUpdate.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, allToUpdate.size());
                List<TreasureTransactionEntity> batch = allToUpdate.subList(i, endIndex);

                // 使用批量更新
                boolean success = transactionInfoService.updateBatchById(batch);
                if (success) {
                    totalUpdated += batch.size();
                }
            }

            log.info("currentCount 字段数据补全完成，caseId:{}，更新 {} 条记录，耗时:{}ms",
                    caseId, totalUpdated, System.currentTimeMillis() - startTime);
        } else {
            log.info("currentCount 字段数据补全完成，caseId:{}，无需更新记录，耗时:{}ms",
                    caseId, System.currentTimeMillis() - startTime);
        }
    }
    /**
     * 处理 currentCard 字段的数据补全（批量更新版本）
     */
    private void processCurrentCardField(List<TreasureTransactionEntity> allList, String caseId) {
        long startTime = System.currentTimeMillis();
        log.info("开始处理 currentCard 字段的数据补全，caseId:{}", caseId);

        // 筛选 currentCard 非空但姓名为空的记录
        List<TreasureTransactionEntity> currentCardList = allList.stream()
                .filter(entity -> StrUtil.isNotEmpty(entity.getCurrentCard()) &&
                        StrUtil.isBlank(entity.getName())&&StrUtil.isBlank(entity.getCurrentCount())&&!isAllZeros(entity.getCurrentCard()))
                .collect(Collectors.toList());

        // 按 currentCard 分组处理
        Map<String, List<TreasureTransactionEntity>> groupByCurrentCard = currentCardList.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getCurrentCard));

        // 收集所有需要更新的记录
        List<TreasureTransactionEntity> allToUpdate = new ArrayList<>();

        for (Map.Entry<String, List<TreasureTransactionEntity>> entry : groupByCurrentCard.entrySet()) {
            List<TreasureTransactionEntity> groupList = entry.getValue();
            String validName = findValidNameByCurrentCard(groupList);
            if (StrUtil.isNotBlank(validName)) {
                fillEmptyNameInGroup(groupList, validName, allToUpdate);
            }
        }

        // 批量更新数据库
        if (!allToUpdate.isEmpty()) {
            // 分批进行批量更新，避免单次更新数据量过大
            int batchSize = 1000;
            int totalUpdated = 0;

            for (int i = 0; i < allToUpdate.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, allToUpdate.size());
                List<TreasureTransactionEntity> batch = allToUpdate.subList(i, endIndex);

                // 使用批量更新
                boolean success = transactionInfoService.updateBatchById(batch);
                if (success) {
                    totalUpdated += batch.size();
                }
            }

            log.info("currentCard 字段数据补全完成，caseId:{}，更新 {} 条记录，耗时:{}ms",
                    caseId, totalUpdated, System.currentTimeMillis() - startTime);
        } else {
            log.info("currentCard 字段数据补全完成，caseId:{}，无需更新记录，耗时:{}ms",
                    caseId, System.currentTimeMillis() - startTime);
        }
    }


    /**
     * 处理 queryCardNumber 字段的数据补全（批量更新版本）
     */
    private void processQueryCardNumberField(List<TreasureTransactionEntity> allList, String caseId) {
        long startTime = System.currentTimeMillis();
        log.info("开始处理 queryCardNumber 字段的数据补全，caseId:{}", caseId);

        // 筛选 queryCardNumber 非空但姓名为空的记录
        List<TreasureTransactionEntity> queryCardList = allList.stream()
                .filter(entity -> StrUtil.isNotEmpty(entity.getQueryCardNumber()) &&
                        StrUtil.isBlank(entity.getName())&&!isAllZeros(entity.getQueryCardNumber())&&StrUtil.isBlank(entity.getCurrentCount())&&StrUtil.isBlank(entity.getCurrentCard()))
                .collect(Collectors.toList());

        // 按 queryCardNumber 分组处理
        Map<String, List<TreasureTransactionEntity>> groupByQueryCardNumber = queryCardList.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getQueryCardNumber));

        // 收集所有需要更新的记录
        List<TreasureTransactionEntity> allToUpdate = new ArrayList<>();

        for (Map.Entry<String, List<TreasureTransactionEntity>> entry : groupByQueryCardNumber.entrySet()) {
            List<TreasureTransactionEntity> groupList = entry.getValue();
            String validName = findValidNameByQueryCardNumber(groupList);
            if (StrUtil.isNotBlank(validName)) {
                fillEmptyNameInGroup(groupList, validName, allToUpdate);
            }
        }

        // 批量更新数据库
        if (!allToUpdate.isEmpty()) {
            // 分批进行批量更新，避免单次更新数据量过大
            int batchSize = 1000;
            int totalUpdated = 0;

            for (int i = 0; i < allToUpdate.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, allToUpdate.size());
                List<TreasureTransactionEntity> batch = allToUpdate.subList(i, endIndex);

                // 使用批量更新
                boolean success = transactionInfoService.updateBatchById(batch);
                if (success) {
                    totalUpdated += batch.size();
                }
            }

            log.info("queryCardNumber 字段数据补全完成，caseId:{}，更新 {} 条记录，耗时:{}ms",
                    caseId, totalUpdated, System.currentTimeMillis() - startTime);
        } else {
            log.info("queryCardNumber 字段数据补全完成，caseId:{}，无需更新记录，耗时:{}ms",
                    caseId, System.currentTimeMillis() - startTime);
        }
    }


    /**
     * 根据 currentCount 查找有效姓名（使用缓存）
     */
    private String findValidNameByCurrentCount(List<TreasureTransactionEntity> groupList) {
        if (CollectionUtil.isEmpty(groupList)) {
            return null;
        }

        String currentCount = groupList.getFirst().getCurrentCount();

        // 优先从缓存中查找
        Map<String, String> selfCache = dataCache.get("self");
        Map<String, String> counterpartyCache = dataCache.get("counterparty");

        if (selfCache != null) {
            String name = selfCache.get("count_" + currentCount);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        if (counterpartyCache != null) {
            String name = counterpartyCache.get("count_" + currentCount);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        return null; // 缓存中未找到
    }

    /**
     * 根据 currentCard 查找有效姓名（使用缓存）
     */
    private String findValidNameByCurrentCard(List<TreasureTransactionEntity> groupList) {
        if (CollectionUtil.isEmpty(groupList)) {
            return null;
        }

        String currentCard = groupList.getFirst().getCurrentCard();

        // 优先从缓存中查找
        Map<String, String> selfCache = dataCache.get("self");
        Map<String, String> counterpartyCache = dataCache.get("counterparty");

        if (selfCache != null) {
            String name = selfCache.get("card_" + currentCard);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        if (counterpartyCache != null) {
            String name = counterpartyCache.get("card_" + currentCard);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        return null; // 缓存中未找到
    }

    /**
     * 根据 queryCardNumber 查找有效姓名（使用缓存）
     */
    private String findValidNameByQueryCardNumber(List<TreasureTransactionEntity> groupList) {
        if (CollectionUtil.isEmpty(groupList)) {
            return null;
        }

        String queryCardNumber = groupList.getFirst().getQueryCardNumber();

        // 优先从缓存中查找
        Map<String, String> selfCache = dataCache.get("self");
        Map<String, String> counterpartyCache = dataCache.get("counterparty");

        if (selfCache != null) {
            // 首先查找queryCardNumber对应的姓名
            /*String name = selfCache.get("query_" + queryCardNumber);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }*/
            // 如果找不到，查找相同卡号的currentCard对应的姓名
            String name = selfCache.get("card_" + queryCardNumber);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        if (counterpartyCache != null) {
            // 首先查找queryCardNumber对应的姓名
            String name = counterpartyCache.get("card_" + queryCardNumber);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
            // 如果找不到，查找相同卡号的tradingCounterpartyCard对应的姓名
            name = counterpartyCache.get("card_" + queryCardNumber);
            if (StrUtil.isNotBlank(name)) {
                return name;
            }
        }

        return null; // 缓存中未找到
    }

    /**
     * 为分组中的记录填充姓名
     */
    private void fillEmptyNameInGroup(List<TreasureTransactionEntity> groupList,
                                      String name,
                                      List<TreasureTransactionEntity> toUpdateList) {
            for (TreasureTransactionEntity entity : groupList) {
                if (StrUtil.isBlank(entity.getName())) {
                    entity.setName(name);
                    entity.buildGroupName();
                    toUpdateList.add(entity);
                }
            }
    }

    /**
     * 判断字符串是否全为0
     */
    private boolean isAllZeros(String str) {
        if (StrUtil.isBlank(str)) return false;
        return str.matches("^0+$"); // 匹配全0字符串，如 "0", "0000"
    }


//    6227007200380299216




    /**
     * 处理单个批次的文件（并行处理）
     */
    private CompletableFuture<Void> processBatch(List<TreasureFileEntity> batch) {
        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (TreasureFileEntity file : batch) {
            String fileId = file.getId();
            CompletableFuture<Void> future = CompletableFuture
                    .runAsync(() -> queryExcelHeadRule(file), asyncExecutor)
                    .thenApplyAsync(unused -> readExcel(file), asyncExecutor)
                    .thenApplyAsync(this::postProcessAfterDataRead, asyncExecutor)
                    .thenAccept(this::saveBatchExcelData)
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

//        CompletableFuture<Void> allSaveComplete=CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
//
//
//        return allSaveComplete.thenComposeAsync(unused->{
////            LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
//            List<TreasureTransactionEntity> infoLists=transactionInfoService.list();
//            CompletableFuture<Void> completableFuture=CompletableFuture.supplyAsync(()->treasureAccountService.handleCompleteInvalidNameDataByZzh(null,infoLists))
//                    .thenRun(()->{
//                        transactionInfoService.updateBatchById(infoLists);
//                    }).thenRun(()->{
//                        treasureAccountService.saveTreasureAccount(null);
//                    }).exceptionally(ex->{
//                        System.out.println("处理失败"+ex);
//                        return null;
//                    });
//            return CompletableFuture.allOf(completableFuture);
//        },asyncExecutor);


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
//        entities = treasureAccountService.handleCompleteInvalidNameDataByZzh(null, entities);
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


                   /* if(rulename.equals("地方-江苏银行")){
                        excelHeadMap=(Map<String, Integer>)caffeineUtils.get(CaffeineConstants.TABLE_HEAD + treasureTransform.getName());
                    }*/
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
                            List<TreasureTransactionEntity> transactionEntities=new ArrayList<>();
                            // 获取数据集
                            if(caffeineUtils.get(CaffeineConstants.ADAPTER+treasureFile.getId())!=null){
                                transactionEntities=adapterBankStreamHandle.getDataList(treasureFile, treasureTransform);
                            }else{
                                transactionEntities = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple(inputStream, treasureFile, reflectMap, excelHeadMap);
                            }

//                            transactionEntities.removeIf(entity->ObjectUtil.isEmpty(entity.getCurrentCount()));
//                            transactionEntities.removeIf(entity -> ObjectUtil.isEmpty(entity.getBorrowFlag()) ||
//                                    ObjectUtil.isEmpty(entity.getAmount()) ||
//                                    ObjectUtil.isEmpty(entity.getTradingTime()) ||
//                                    ObjectUtil.isEmpty(entity.getTradingCounterpartyCount()));
                            if(caffeineUtils.get("model"+treasureFile.getId())!=null){
                                transactionEntities.clear();
                                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS, "常量");
                            }
                            if(transactionEntities.isEmpty()&&caffeineUtils.get("model"+treasureFile.getId())==null){
                                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS, "可提取条数为0！");
                            }
                            //System.out.println(transactionEntities.size()+"提取数据中");

//                            if (ObjectUtil.isNull(transactionEntities)){
//                                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "文件内容为空");
//                            }

                            //将每个表格的时间插入到 caffeine 中
                            //repeatListener.setFileTime(fileId,localDateTime);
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
            treasureAccountService.saveTreasureAccount(infoList);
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

    /**
     * 预加载数据到缓存中，减少数据库查询次数
     * @param caseId 案件ID
     */
    private void preloadDataCache(String caseId) {
        log.info("开始预加载数据缓存，caseId:{}", caseId);
        long startTime = System.currentTimeMillis();

        // 预加载所有有效的交易对手姓名数据
        CompletableFuture<Void> counterpartyFuture = CompletableFuture.runAsync(() -> {
            LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(TreasureTransactionEntity::getCaseId, caseId)
                    .isNotNull(TreasureTransactionEntity::getTradingCounterpartyName)
                    .ne(TreasureTransactionEntity::getTradingCounterpartyName, "");

            List<TreasureTransactionEntity> list = transactionInfoService.list(wrapper);
            Map<String, String> cache = new ConcurrentHashMap<>();

            list.forEach(entity -> {
                if (StrUtil.isNotBlank(entity.getTradingCounterpartyCount())) {
                    cache.putIfAbsent("count_" + entity.getTradingCounterpartyCount(), entity.getTradingCounterpartyName());
                }
                if (StrUtil.isNotBlank(entity.getTradingCounterpartyCard())) {
                    cache.putIfAbsent("card_" + entity.getTradingCounterpartyCard(), entity.getTradingCounterpartyName());
                }
            });

            dataCache.put("counterparty", cache);
            log.info("交易对手姓名缓存加载完成，共{}条记录", cache.size());
        });

        // 预加载所有有效的本方姓名数据
        CompletableFuture<Void> selfFuture = CompletableFuture.runAsync(() -> {
            LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(TreasureTransactionEntity::getCaseId, caseId)
                    .isNotNull(TreasureTransactionEntity::getName)
                    .ne(TreasureTransactionEntity::getName, "");

            List<TreasureTransactionEntity> list = transactionInfoService.list(wrapper);
            Map<String, String> cache = new ConcurrentHashMap<>();

            list.forEach(entity -> {
                if (StrUtil.isNotBlank(entity.getCurrentCount())) {
                    cache.putIfAbsent("count_" + entity.getCurrentCount(), entity.getName());
                }
                if (StrUtil.isNotBlank(entity.getCurrentCard())) {
                    cache.putIfAbsent("card_" + entity.getCurrentCard(), entity.getName());
                }
                if (StrUtil.isNotBlank(entity.getQueryCardNumber())) {
                    // 同时添加到card_和query_键中，确保查询卡号和卡号可以共享数据
                    cache.putIfAbsent("card_" + entity.getQueryCardNumber(), entity.getName());
                    /*cache.putIfAbsent("query_" + entity.getQueryCardNumber(), entity.getName());*/
                }
            });

            dataCache.put("self", cache);
            log.info("本方姓名缓存加载完成，共{}条记录", cache.size());
        });

        // 等待所有预加载完成
        CompletableFuture.allOf(counterpartyFuture, selfFuture).join();

        log.info("数据缓存预加载完成，总耗时:{}ms", System.currentTimeMillis() - startTime);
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
