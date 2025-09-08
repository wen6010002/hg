package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.constants.enums.TreasureAccountEnum;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.mapper.TreasureAccountMapper;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 关纪通-银行账号管理Service业务层处理
 *
 * @author tduck
 * @date 2024-03-25 14:05:53
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureAccountServiceImpl extends ServiceImpl<TreasureAccountMapper, TreasureAccountEntity> implements TreasureAccountService {

//    private final TreasureTransactionService treasureTransactionService;

//    private final CaffeineUtils caffeineUtils;

//    private Map<String, String> accountCard;
//
//    @PostConstruct
//    private void init() {
//        //先将无交易名称的账号卡号做映射
//        accountCard = new ConcurrentHashMap<>();
//    }

    /**
     * 获取所有有效的银行账号信息数据列表*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户名称
     * @return 有效数据列表
     */
    @Override
    public List<TreasureAccountEntity> selectAllValidBlankBankAccount(String caseId, String anonymousName) {
        return baseMapper.selectAllValidBlankBankAccount(caseId, anonymousName);
    }

//
//    private boolean isAllZeros(String str) {
//        if (StrUtil.isBlank(str)) return false;
//        return str.matches("^0+$"); // 匹配全0字符串，如 "0", "0000"
//    }

//    /**
//     * 数据补全名称无效数据,用来对名称和交易对方名称缺失的数据进行补全
//     *
//     * @param caseId 专案id
//     * @return 是否处理成功
//     */
//    @Override
//    public List<TreasureTransactionEntity> handleCompleteInvalidNameDataByZzh(
//            String caseId,
//            List<TreasureTransactionEntity> infoLists
//    ) {
//        if (infoLists == null || infoLists.isEmpty()) {
//            return infoLists;
//        }
//
//        // 用于存储账号/卡号 -> 姓名的映射
//        Map<String, String> accountNameMap = new HashMap<>();
//        Map<String, String> cardNameMap = new HashMap<>();
//
//        // 用于卡号 -> 账号的映射（辅助匿名命名）
//        Map<String, String> accountCardMap = new HashMap<>();
//
//        // 存储需要新增的有效账户
//        Set<TreasureAccountEntity> validAndDistinctAccountSet = new HashSet<>();
//
//        try {
//            // Step 1: 加载已有账户信息，构建姓名映射
//            loadAccountNameMappings(accountNameMap, cardNameMap);
//
//            // Step 2: 加载案件相关的有效银行账户，扩展映射并收集新账户
//            List<TreasureAccountEntity> validBankAccounts = selectAllValidBlankBankAccount(caseId, TreasureConstants.ANONYMOUS_USER_NAME);
//            updateMappingsAndCollectNewAccounts(validBankAccounts, accountNameMap, cardNameMap, validAndDistinctAccountSet);
//
//            // Step 3: 处理本方姓名（name）
//            List<TreasureTransactionEntity> processedList = new ArrayList<>(infoLists.size());
//            processNameField(infoLists, accountNameMap, cardNameMap, accountCardMap, "ANONYMOUS_NAME_MAP", processedList);
//
//            // Step 4: 处理交易对手姓名（tradingCounterpartyName）
//            List<TreasureTransactionEntity> finalList = new ArrayList<>(processedList.size());
//            processCounterpartyNameField(processedList, accountNameMap, cardNameMap, accountCardMap, "ANONYMOUS_COUNTERPARTY_MAP", finalList);
//
//
//            // Step 5: 更新原列表并保存新账户
//            infoLists.clear();
//            infoLists.addAll(finalList);
//
//            if (!validAndDistinctAccountSet.isEmpty()) {
//                saveBatch(validAndDistinctAccountSet);
//            }
//            return infoLists;
//
//        } catch (Exception e) {
//            log.error("处理交易数据补全姓名失败，caseId: {}", caseId, e);
//            throw new RuntimeException("处理交易数据失败", e);
//        }
//    }
//    private void loadAccountNameMappings(Map<String, String> accountNameMap, Map<String, String> cardNameMap) {
//        List<TreasureAccountEntity> accountList = list();
//        for (TreasureAccountEntity account : accountList) {
//            String accountNum = account.getAccountNumber();
//            String cardNum = account.getCardNumber();
//            String name = account.getName();
//
//            if (StrUtil.isNotBlank(accountNum)) {
//                accountNameMap.put(accountNum, name);
//            }
//            if (StrUtil.isNotBlank(cardNum)) {
//                cardNameMap.put(cardNum, name);
//            }
//        }
//    }
//    private void updateMappingsAndCollectNewAccounts(
//            List<TreasureAccountEntity> accounts,
//            Map<String, String> accountNameMap,
//            Map<String, String> cardNameMap,
//            Set<TreasureAccountEntity> newAccountSet
//    ) {
//        for (TreasureAccountEntity account : accounts) {
//            String accountNum = account.getAccountNumber();
//            String cardNum = account.getCardNumber();
//            String name = account.getName();
//
//            boolean isNew = false;
//
//            if (StrUtil.isNotBlank(accountNum)) {
//                if (!accountNameMap.containsKey(accountNum)) {
//                    isNew = true;
//                }
//                accountNameMap.put(accountNum, name);
//            }
//
//            if (StrUtil.isNotBlank(cardNum)) {
//                if (!cardNameMap.containsKey(cardNum)) {
//                    isNew = true;
//                }
//                cardNameMap.put(cardNum, name);
//            }
//
//            if (isNew) {
//                newAccountSet.add(account);
//            }
//        }
//    }

//    private void processNameField(
//            List<TreasureTransactionEntity> transactions,
//            Map<String, String> accountNameMap,
//            Map<String, String> cardNameMap,
//            Map<String, String> accountCardMap,
//            String cacheKey,
//            List<TreasureTransactionEntity> output
//    ) {
//        // 先构建 accountCard 映射
//        buildAccountCardMapping(transactions, accountCardMap);
//
//        List<TreasureTransactionEntity> invalidList = transactions.stream()
//                .filter(t -> StrUtil.isBlank(t.getName()))
//                .toList();
//
//        List<TreasureTransactionEntity> validList = transactions.stream()
//                .filter(t -> !StrUtil.isBlank(t.getName()))
//                .toList();
//
//        for (TreasureTransactionEntity t : invalidList) {
//            String name = resolveName(
//                    t.getCurrentCount(),
//                    t.getCurrentCard(),
//                    accountNameMap,
//                    cardNameMap,
//                    accountCardMap,
//                    cacheKey
//            );
//            if (name != null) {
//                t.setName(name);
//                output.add(t);
//            }
//        }
//        output.addAll(validList);
//    }

//    private void processCounterpartyNameField(
//            List<TreasureTransactionEntity> transactions,
//            Map<String, String> accountNameMap,
//            Map<String, String> cardNameMap,
//            Map<String, String> accountCardMap,
//            String cacheKey,
//            List<TreasureTransactionEntity> output
//    ) {
//        // 重建 accountCard 映射（基于交易对手信息）
//        buildAccountCardMappingForCounterparty(transactions, accountCardMap);
//
//        List<TreasureTransactionEntity> invalidList = transactions.stream()
//                .filter(t -> StrUtil.isBlank(t.getTradingCounterpartyName()))
//                .toList();
//
//        List<TreasureTransactionEntity> validList = transactions.stream()
//                .filter(t -> !StrUtil.isBlank(t.getTradingCounterpartyName()))
//                .toList();
//
//        for (TreasureTransactionEntity t : invalidList) {
//            String name = resolveName(
//                    t.getTradingCounterpartyCount(),//交易对方账号
//                    t.getTradingCounterpartyCard(),//交易对方卡号
//                    accountNameMap,// 用于存储账号 -> 姓名的映射
//                    cardNameMap,//用于存储卡号 -> 姓名的映射
//                    accountCardMap,// 用于卡号 -> 账号的映射（辅助匿名命名）
//                    cacheKey
//            );
//            if (name != null) {
//                t.setTradingCounterpartyName(name);
//                output.add(t);
//            }
//        }
//        output.addAll(validList);
//    }

//    private void buildAccountCardMapping(List<TreasureTransactionEntity> transactions, Map<String, String> accountCardMap) {
//        for (TreasureTransactionEntity t : transactions) {
//            if (StrUtil.isNotBlank(t.getCurrentCount()) && StrUtil.isNotBlank(t.getCurrentCard())) {
//                accountCardMap.putIfAbsent(t.getCurrentCard(), t.getCurrentCount());
//            }
//        }
//    }

//    private void buildAccountCardMappingForCounterparty(List<TreasureTransactionEntity> transactions, Map<String, String> accountCardMap) {
//        accountCardMap.clear(); // 避免污染
//        for (TreasureTransactionEntity t : transactions) {
//            if (StrUtil.isNotBlank(t.getTradingCounterpartyCount()) && StrUtil.isNotBlank(t.getTradingCounterpartyCard())) {
//                accountCardMap.putIfAbsent(t.getTradingCounterpartyCard(), t.getTradingCounterpartyCount());
//            }
//        }
//    }

//
//    private String resolveName(
//            String accountNum,//账户
//            String cardNum,//卡号
//            Map<String, String> accountNameMap,//账户->姓名的映射
//            Map<String, String> cardNameMap,//卡号->姓名的映射
//            Map<String, String> accountCardMap,//账户->卡号的银蛇
//            String cacheKey
//    ) {
//        // 条件1：空账号/卡号 -> 直接可更新（标记为已处理）
//        if (StrUtil.isBlank(accountNum) && StrUtil.isBlank(cardNum)) {
//            return ""; // 保留空，但标记为已处理
//        }
//
//        // 条件2：匹配已有姓名
//        if (StrUtil.isNotBlank(accountNum) && accountNameMap.containsKey(accountNum)) {
//            return accountNameMap.get(accountNum);
//        }
//        if (StrUtil.isNotBlank(cardNum) && cardNameMap.containsKey(cardNum)) {
//            return cardNameMap.get(cardNum);
//        }
//
//        // 条件3：全0或空账号，不生成匿名名
//        if ((StrUtil.isBlank(accountNum) || isAllZeros(accountNum)) && StrUtil.isBlank(cardNum)) {
//            return null; // 跳过
//        }
//
//        // 构造 key
//        String key;
//        if (StrUtil.isNotBlank(accountNum)) {
//            key = accountNum;
//        } else if (StrUtil.isNotBlank(cardNum) && accountCardMap.containsKey(cardNum)) {
//            key = accountCardMap.get(cardNum);
//        } else {
//            key = cardNum;
//        }
//
//        if (StrUtil.isBlank(key)) {
//            return null;
//        }
//
//        // 从缓存获取编号映射
//        @SuppressWarnings("unchecked")
//        Map<String, Integer> map = (Map<String, Integer>) caffeineUtils.get(cacheKey, Map.class);
//        Map<String, Integer> newMap = new ConcurrentHashMap<>();
//        if (map != null) {
//            newMap.putAll(map);
//        }
//
//        Integer number = newMap.computeIfAbsent(key, k -> newMap.size() + 1);
//
//        caffeineUtils.put(cacheKey, newMap);
//        return TreasureConstants.ANONYMOUS_USER_NAME + number;
//    }




    public List<TreasureAccountEntity> buildDictionary(List<TreasureTransactionEntity> transactions) {
        // 1. 从数据库加载已有的账户和卡信息
        List<TreasureAccountEntity> existingAccounts = this.list();
        Map<String, TreasureAccountEntity> accountMap = new HashMap<>();
        Map<String, TreasureAccountEntity> cardMap = new HashMap<>();
        for (TreasureAccountEntity account : existingAccounts) {
            if (account.getAccountNumber() != null){
                // 假设 accountName 是 accountMap 的键
                accountMap.put(account.getAccountNumber(), account);
            }else if (account.getCardNumber() != null){
                cardMap.put(account.getCardNumber(), account);
            }
        }
        List<TreasureAccountEntity> dictionary = new ArrayList<>();
        for (TreasureTransactionEntity tx : transactions) {
            // 处理本方账户
            processAccount(
                    tx.getName(),
                    tx.getCurrentCount(),
                    tx.getCurrentCard(),
                    tx.getFeedbackUnit(),
                    tx.getIdCard(),
                    accountMap,
                    cardMap
            );

            // 处理对方账户
            processAccount(
                    tx.getTradingCounterpartyName(),
                    tx.getTradingCounterpartyCount(),
                    tx.getTradingCounterpartyCard(),
                    tx.getTradingCounterpartyBank(),
                    tx.getTradingCounterpartyIdCard(),
                    accountMap,
                    cardMap
            );
        }

        // 将所有唯一实体收集到结果列表中
        dictionary.addAll(accountMap.values());
        return dictionary;
    }

    private void processAccount(
            String name,
            String accountNo,
            String cardNo,
            String feedbackUnit,
            String idCard,
            Map<String, TreasureAccountEntity> accountMap,
            Map<String, TreasureAccountEntity> cardMap) {
        if(StrUtil.isBlank(accountNo) && StrUtil.isBlank(cardNo)){
            return;
        }
        if (StrUtil.isNotBlank(accountNo)) {
            TreasureAccountEntity existing = accountMap.get(accountNo);
            if (existing != null) {

                // 存在该账户号，尝试更新其他字段
                if (StrUtil.isNotBlank(name) && StrUtil.isBlank(existing.getName())) {
                    existing.setName(name);
                }
                if (StrUtil.isNotBlank(feedbackUnit) && StrUtil.isBlank(existing.getBankName())) {
                    existing.setBankName(feedbackUnit);
                }
                if (StrUtil.isNotBlank(idCard)&& StrUtil.isBlank(existing.getIdCard())) {
                    existing.setIdCard(idCard);
                }
                if (StrUtil.isNotBlank(cardNo) && StrUtil.isBlank(existing.getCardNumber())) {
                    existing.setCardNumber(cardNo);
                    cardMap.put(cardNo, existing);
                }
                return;
            }
        }
        if (StrUtil.isNotBlank(cardNo)) {
            TreasureAccountEntity existing = cardMap.get(cardNo);
            if (existing != null) {
                if (StrUtil.isNotBlank(name) && StrUtil.isBlank(existing.getName())) {
                    existing.setName(name);
                }
                if (StrUtil.isNotBlank(feedbackUnit)&& StrUtil.isBlank(existing.getBankName())) {
                    existing.setBankName(feedbackUnit);
                }
                if (StrUtil.isNotBlank(idCard)&& StrUtil.isBlank(existing.getIdCard())) {
                    existing.setIdCard(idCard);
                }
                // 存在该卡号，尝试更新其他字段
                if (StrUtil.isNotBlank(accountNo)  && StrUtil.isBlank(existing.getAccountNumber())) {
                    existing.setAccountNumber(accountNo);
                    accountMap.put(accountNo, existing);
                }
                return;
            }
        }

        // 两者都不存在，创建新实体
        TreasureAccountEntity newAccount = new TreasureAccountEntity(name, feedbackUnit, accountNo, cardNo, idCard, null, null);

        if (accountNo != null) {
            accountMap.put(accountNo, newAccount);
        }
        if (cardNo != null) {
            cardMap.put(cardNo, newAccount);
        }
    }



    @Override
    public void saveTreasureAccount(List<TreasureTransactionEntity> transactions) {
        // 假设 transactions 是从某处获取的交易列表
        List<TreasureAccountEntity> allAccounts = buildDictionary(transactions);
        int batchSize = 10000;
        for (int i = 0; i < allAccounts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, allAccounts.size());
            List<TreasureAccountEntity> batch = allAccounts.subList(i, end);
            this.saveOrUpdateBatch(batch);
        }
    }


    @Override
    public void fillAnonymousNames() {
        // 查询所有 name 为空的记录
        List<TreasureAccountEntity> accounts = this.list(
                new LambdaQueryWrapper<TreasureAccountEntity>()
                        .isNull(TreasureAccountEntity::getName)
                        .or()                                   // 或者
                        .eq(TreasureAccountEntity::getName, "")
        );
        int sequence = 1;
        for (TreasureAccountEntity account : accounts) {
            account.setName("匿名" + sequence);
            sequence++;
            // 更新单个账户
            this.updateById(account);
        }
    }


    @Override
    public boolean saveByMyself(TreasureAccountEntity treasureAccount) {
         List<TreasureAccountEntity> list = list();
         treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_NORMAL.getCode());
         if (ObjectUtil.isNotNull(list)){
             //查询卡号是否已经存在
             List<TreasureAccountEntity> accountList = list.stream()
                     .filter(account -> {
                         String cardNumber = account.getCardNumber();
                         String treasureCardNumber = treasureAccount != null ? treasureAccount.getCardNumber() : null;
                         return cardNumber != null && cardNumber.equals(treasureCardNumber);
                     })
                     .collect(Collectors.toList());
             if (ObjectUtil.isNotNull(accountList) &&accountList.size()>0){
                 treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_DUPLICATE.getCode());
             }
             //查询账号是否已经存在
             List<TreasureAccountEntity> accountList1 = list.stream()
                     .filter(account -> {
                         String accountNumber = account.getAccountNumber();
                         String treasureAccountNumber = treasureAccount != null ? treasureAccount.getAccountNumber() : null;
                         return accountNumber != null && accountNumber.equals(treasureAccountNumber);
                     })
                     .collect(Collectors.toList());
             if (ObjectUtil.isNotNull(accountList1)&&accountList1.size()>0){
                 if (TreasureAccountEnum.ACCOUNT_DUPLICATE.getCode().equals(treasureAccount.getStatus())){
                     //账号和卡号重复
                     treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT_ACCOUNT.getCode());
                 }else {
                     treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT.getCode());
                 }
             }
         }
         return save(treasureAccount);
    }

    @Override
    public boolean updateByMyself(TreasureAccountEntity treasureAccount) {
        String id = treasureAccount.getId();
        baseMapper.deleteTreasureAccountById(id);
        List<TreasureAccountEntity> existingAccounts = list();
        treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_NORMAL.getCode());
        if (ObjectUtil.isNotEmpty(existingAccounts)){

            boolean isCardNumberDuplicate = existingAccounts.stream()
                    .anyMatch(account -> Objects.nonNull(account.getCardNumber())
                            && Objects.equals(account.getCardNumber(), treasureAccount.getCardNumber()));

            boolean isAccountNumberDuplicate = existingAccounts.stream()
                    .anyMatch(account -> Objects.nonNull(account.getAccountNumber())
                            && Objects.equals(account.getAccountNumber(), treasureAccount.getAccountNumber()));

            if (isCardNumberDuplicate && isAccountNumberDuplicate) {
                treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT_ACCOUNT.getCode());
            } else if (isCardNumberDuplicate) {
                treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_DUPLICATE.getCode());
            } else if (isAccountNumberDuplicate) {
                treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT.getCode());
            }

        }
        return save(treasureAccount);
    }

}
