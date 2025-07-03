package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureAccountEnum;
import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureAccountMapper;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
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

    private final TreasureTransactionService treasureTransactionService;

    private final CaffeineUtils caffeineUtils;

    private Map<String, String> accountCard;

    @PostConstruct
    private void init() {
        //先将无交易名称的账号卡号做映射
        accountCard=new ConcurrentHashMap<>();
    }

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

//    /**
//     * 获取所有有效和不同的银行账号信息数据列表*
//     *
//     * @param caseId        专案id
//     * @param anonymousName 匿名用户名称
//     * @return 有效数据列表
//     */
//    @Override
//    public List<TreasureAccountEntity> selectAllValidAndDistinctBlankBankAccount(String caseId, String anonymousName) {
//        return baseMapper.selectAllValidAndDistinctBlankBankAccount(caseId, anonymousName);
//    }

    private boolean isAllZeros(String str) {
        if (StrUtil.isBlank(str)) return false;
        return str.matches("^0+$"); // 匹配全0字符串，如 "0", "0000"
    }

    /**
     * 数据补全名称无效数据,用来对名称和交易对方名称缺失的数据进行补全
     *
     * @param caseId 专案id
     * @return 是否处理成功
     */
    @Override
    public List<TreasureTransactionEntity> handleCompleteInvalidNameDataByZzh(String caseId, List<TreasureTransactionEntity> infoLists) {

        Map<String, String> accountNameMap = new HashMap<>(16);
        Map<String, String> cardNameMap = new HashMap<>(16);
        TimeInterval timer = DateUtil.timer();
        long currentTime = timer.interval();
        log.info("===>>数据补全-开始,计时 {}", currentTime / 1000);
        try {
//        获取有效账号数据存储到map
            List<TreasureAccountEntity> accountList = list();
            for (TreasureAccountEntity account : accountList) {
                if (StrUtil.isNotBlank(account.getAccountNumber())) {
                    accountNameMap.put(account.getAccountNumber(), account.getName());
                }
                if (StrUtil.isNotBlank(account.getCardNumber())) {
                    cardNameMap.put(account.getCardNumber(), account.getName());
                }
            }
            currentTime = timer.interval();
            log.info("===>>数据补全-获取有效账号数据：{}，共耗时{}秒", accountList.size(), currentTime / 1000);
            accountList.clear();
            //      获取所有有效的银行账号信息数据列表
            accountList = selectAllValidBlankBankAccount(caseId, TreasureConstants.ANONYMOUS_USER_NAME);
            //            把有效且不同的信息表的账号数据存储到map
            Set<TreasureAccountEntity> validAndDistinctAccountSet = new HashSet<>();
            for (TreasureAccountEntity account : accountList) {
                if (StrUtil.isNotBlank(account.getAccountNumber())) {
                    if (!accountNameMap.containsKey(account.getAccountNumber())) {
                        validAndDistinctAccountSet.add(account);
                    }
                    accountNameMap.put(account.getAccountNumber(), account.getName());
                }
                if (StrUtil.isNotBlank(account.getCardNumber())) {
                    if (!cardNameMap.containsKey(account.getCardNumber())) {
                        validAndDistinctAccountSet.add(account);
                    }
                    cardNameMap.put(account.getCardNumber(), account.getName());
                }
            }
            currentTime = timer.interval();
            log.info("===>>数据补全-获取有效且不同的信息表的账号数据：{}，共耗时{}秒", validAndDistinctAccountSet.size(), currentTime / 1000);
//            能够改的数据
            List<TreasureTransactionEntity> transactionList = new ArrayList<>();
//        获取名称无效的数据并进行数据补充
            List<TreasureTransactionEntity> invalidNameList =infoLists.stream().filter(transaction -> StrUtil.isBlank(transaction.getName())).collect(Collectors.toList());
            List<TreasureTransactionEntity> validNameList =infoLists.stream().filter(transaction -> !StrUtil.isBlank(transaction.getName())).collect(Collectors.toList());

            //遍历没有Name的list
            for (TreasureTransactionEntity item: invalidNameList) {
                if(StrUtil.isNotBlank(item.getCurrentCount())&&StrUtil.isNotBlank(item.getCurrentCard())){
                    //如果与values中的某个值相同则跳过，不相同就记录
                    if (!accountCard.containsKey(item.getCurrentCard())){
                        accountCard.put(item.getCurrentCard(),item.getCurrentCount());
                    }
                }
            }
            log.info("===>>数据补全-获取名称无效的数据数量：{}，共耗时{}秒", invalidNameList.size(), currentTime / 1000);
            for (TreasureTransactionEntity transaction : invalidNameList) {
                boolean isUpdate = false;
                if (StrUtil.isBlank(transaction.getCurrentCount()) && StrUtil.isBlank(transaction.getCurrentCard())) {
                    isUpdate = true;
                }
                if (accountNameMap.containsKey(transaction.getCurrentCount())) {
                    transaction.setName(accountNameMap.get(transaction.getCurrentCount()));
                    isUpdate = true;
                }
                if (cardNameMap.containsKey(transaction.getCurrentCard())) {
                    transaction.setName(cardNameMap.get(transaction.getCurrentCard()));
                    isUpdate = true;
                }
                if (isUpdate) {
                    transactionList.add(transaction);
                } else {
                    if (StrUtil.isBlank(transaction.getName())) {

                        // 新增条件：如果 currentCount 全为 0 或 空白，则不填充
                        String currentCount = transaction.getCurrentCount();
                        if (isAllZeros(currentCount) || StrUtil.isBlank(currentCount)) {
                            continue; // 不填充，也不加入 transactionList
                        }

                        String key;
                        if (StrUtil.isNotBlank(currentCount)) {
                            key = currentCount;
                        } else {
                            if (StrUtil.isNotBlank(transaction.getCurrentCard()) && accountCard.containsKey(transaction.getCurrentCard())) {
                                key = accountCard.get(transaction.getCurrentCard());
                            } else {
                                key = transaction.getCurrentCard();
                            }
                        }

                        Map<String, Integer> map;
                        if (ObjectUtil.isNull(caffeineUtils.get("card", Map.class))) {
                            map = new ConcurrentHashMap<>();
                            map.put(key, 1);
                            transaction.setName(TreasureConstants.ANONYMOUS_USER_NAME + map.get(key));
                        } else {
                            map = caffeineUtils.get("card", Map.class);
                            if (map.containsKey(key)) {
                                transaction.setName(TreasureConstants.ANONYMOUS_USER_NAME + map.get(key));
                            } else {
                                int number = map.size() + 1;
                                map.put(key, number);
                                transaction.setName(TreasureConstants.ANONYMOUS_USER_NAME + number);
                            }
                        }

                        caffeineUtils.put("card", map);
                        transactionList.add(transaction);
                    }
                }
            }
            //合并成完整的list
            transactionList.addAll(validNameList);
            currentTime = timer.interval();
//         获取交易对手名称无效的数据并进行数据补充
            List<TreasureTransactionEntity> invalidCounterpartyNameList =transactionList.stream().filter(transaction -> StrUtil.isBlank(transaction.getTradingCounterpartyName())).collect(Collectors.toList());
            List<TreasureTransactionEntity> validCounterpartyNameList =transactionList.stream().filter(transaction -> !StrUtil.isBlank(transaction.getTradingCounterpartyName())).collect(Collectors.toList());
            transactionList.clear();
            //遍历没有Name的list
            for (TreasureTransactionEntity item: invalidCounterpartyNameList) {
                if(StrUtil.isNotBlank(item.getTradingCounterpartyCount())&&StrUtil.isNotBlank(item.getTradingCounterpartyCard())){
                    //如果与values中的某个值相同则跳过，不相同就记录
                    if (!accountCard.containsKey(item.getTradingCounterpartyCard())){
                        accountCard.put(item.getTradingCounterpartyCard(),item.getTradingCounterpartyCount());
                    }
                }
            }
            //遍历没有Name的list
            log.info("===>>数据补全-获取交易对手名称无效的数据数量：{}，共耗时{}秒", invalidCounterpartyNameList.size(), currentTime / 1000);
            for (TreasureTransactionEntity transaction : invalidCounterpartyNameList) {
                boolean isUpdate = false;
                if (StrUtil.isBlank(transaction.getTradingCounterpartyCount())&&StrUtil.isBlank(transaction.getTradingCounterpartyCard())){
                    isUpdate = true;
                }
                if (accountNameMap.containsKey(transaction.getTradingCounterpartyCount())) {
                    transaction.setTradingCounterpartyName(accountNameMap.get(transaction.getTradingCounterpartyCount()));
                    isUpdate = true;
                }
                if (cardNameMap.containsKey(transaction.getTradingCounterpartyCard())) {
                    transaction.setTradingCounterpartyName(cardNameMap.get(transaction.getTradingCounterpartyCard()));
                    isUpdate = true;
                }
                if (isUpdate) {
                    transactionList.add(transaction);
                } else {
                    if (StrUtil.isBlank(transaction.getTradingCounterpartyName())) {
                        String key;
                        if (StrUtil.isNotBlank(transaction.getTradingCounterpartyCount())){
                            key=transaction.getTradingCounterpartyCount();
                        }else{
                            if (StrUtil.isNotBlank(transaction.getTradingCounterpartyCard())&&accountCard.containsKey(transaction.getTradingCounterpartyCard())){
                                key=accountCard.get(transaction.getTradingCounterpartyCard());
                            }else{
                                key=transaction.getTradingCounterpartyCard();
                            }
                        }
                        Map<String, Integer> map;
                        if (ObjectUtil.isNull(caffeineUtils.get("card",Map.class))){
                            map=new ConcurrentHashMap<>();
                            map.put(key,1);
                            transaction.setTradingCounterpartyName(TreasureConstants.ANONYMOUS_USER_NAME+map.get(key));
                            caffeineUtils.put("card",map);
                        }else {
                            map=caffeineUtils.get("card",Map.class);
                            if (map.containsKey(key)){
                                transaction.setTradingCounterpartyName(TreasureConstants.ANONYMOUS_USER_NAME+map.get(key));
                            }else {
                                int number=map.size()+1;
                                map.put(key,number);
                                transaction.setTradingCounterpartyName(TreasureConstants.ANONYMOUS_USER_NAME+number);
                            }
                        }
                        caffeineUtils.put("card",map);
                        transactionList.add(transaction);
                    }
                }
            }

            //合并成完整的list
            transactionList.addAll(validCounterpartyNameList);
            infoLists.clear();
            infoLists.addAll(transactionList);
            currentTime = timer.interval();
            log.info("===>>数据补全-补全交易对手名称的数据数量：{}，共耗时{}秒", transactionList.size(), currentTime / 1000);
//        把有效且不同信息表的账号数据批量插入到账号表中
            saveBatch(validAndDistinctAccountSet);
            currentTime = timer.interval();
            log.info("===>>数据补全-新增账号数据数量：{}，共耗时{}秒", validAndDistinctAccountSet.size(), currentTime / 1000);
            long sumCostTime = timer.interval();
            log.info("===>>数据补全-完成，共耗时{}秒", sumCostTime / 1000);
        } catch (Exception e) {
            log.info("handleCompleteInvalidNameData Generate Error: {}", e.getMessage());
            e.printStackTrace();
            return null;
        }
        return infoLists;
    }



    /**
     * 数据补全名称无效数据,用来对名称和交易对方名称缺失的数据进行补全
     *
     * @param caseId 专案id
     * @return 是否处理成功
     */
    @Override
    public boolean handleCompleteInvalidNameData(String caseId) {
        Map<String, String> accountNameMap = new HashMap<>(16);
        Map<String, String> cardNameMap = new HashMap<>(16);
        TimeInterval timer = DateUtil.timer();
        long currentTime = timer.interval();
        log.info("===>>数据补全-开始,计时 {}", currentTime / 1000);
        try {
//        获取有效账号数据存储到map
            List<TreasureAccountEntity> accountList = list();
            for (TreasureAccountEntity account : accountList) {
                if (StrUtil.isNotBlank(account.getAccountNumber())) {
                    accountNameMap.put(account.getAccountNumber(), account.getName());
                }
                if (StrUtil.isNotBlank(account.getCardNumber())) {
                    cardNameMap.put(account.getCardNumber(), account.getName());
                }
            }
            currentTime = timer.interval();
            log.info("===>>数据补全-获取有效账号数据：{}，共耗时{}秒", accountList.size(), currentTime / 1000);
            accountList.clear();
//      获取所有有效的银行账号信息数据列表
            accountList = selectAllValidBlankBankAccount(caseId, TreasureConstants.ANONYMOUS_USER_NAME);
//            把有效且不同的信息表的账号数据存储到map
            Set<TreasureAccountEntity> validAndDistinctAccountSet = new HashSet<>();
            for (TreasureAccountEntity account : accountList) {
                if (StrUtil.isNotBlank(account.getAccountNumber())) {
                    if (!accountNameMap.containsKey(account.getAccountNumber())) {
                        validAndDistinctAccountSet.add(account);
                    }
                    accountNameMap.put(account.getAccountNumber(), account.getName());
                }
                if (StrUtil.isNotBlank(account.getCardNumber())) {
                    if (!cardNameMap.containsKey(account.getCardNumber())) {
                        validAndDistinctAccountSet.add(account);
                    }
                    cardNameMap.put(account.getCardNumber(), account.getName());
                }
            }
            currentTime = timer.interval();
            log.info("===>>数据补全-获取有效且不同的信息表的账号数据：{}，共耗时{}秒", validAndDistinctAccountSet.size(), currentTime / 1000);
//            能够改的数据
            List<TreasureTransactionEntity> transactionList = new ArrayList<>();
//        获取名称无效的数据并进行数据补充
            List<TreasureTransactionEntity> invalidNameList = treasureTransactionService.selectNameIsInvalidBlankBankAccountByName(caseId, TreasureConstants.ANONYMOUS_USER_NAME);
            log.info("===>>数据补全-获取名称无效的数据数量：{}，共耗时{}秒", invalidNameList.size(), currentTime / 1000);
            for (TreasureTransactionEntity transaction : invalidNameList) {
                boolean isUpdate = false;

                if (StrUtil.isBlank(transaction.getCurrentCount())&&StrUtil.isBlank(transaction.getCurrentCard())){
                    isUpdate = true;
                }
                if (accountNameMap.containsKey(transaction.getCurrentCount())) {
                    transaction.setName(accountNameMap.get(transaction.getCurrentCount()));
                    isUpdate = true;
                }
                if (cardNameMap.containsKey(transaction.getCurrentCard())) {
                    transaction.setName(cardNameMap.get(transaction.getCurrentCard()));
                    isUpdate = true;
                }
                if (isUpdate) {
                    transactionList.add(transaction);
                } else {
                    if (StrUtil.isBlank(transaction.getName())) {
                        String key;
                        if (StrUtil.isNotBlank(transaction.getCurrentCount())){
                            key=transaction.getCurrentCount();
                        }else{
                            if (StrUtil.isNotBlank(transaction.getCurrentCard())&&accountCard.containsKey(transaction.getCurrentCard())){
                                key=accountCard.get(transaction.getCurrentCard());
                            }else{
                                key=transaction.getCurrentCard();
                            }
                        }
                        Map<String, Integer> map;
                        if (ObjectUtil.isNull(caffeineUtils.get("card",Map.class))){
                            map=new ConcurrentHashMap<>();
                            map.put(key,1);
                            transaction.setName(TreasureConstants.ANONYMOUS_USER_NAME+map.get(key));
                        }else {
                            map=caffeineUtils.get("card",Map.class);
                            if (map.containsKey(key)){
                                transaction.setName(TreasureConstants.ANONYMOUS_USER_NAME+map.get(key));
                            }else {
                                int number=map.size()+1;
                                map.put(key,number);
                                transaction.setName(TreasureConstants.ANONYMOUS_USER_NAME+number);
                            }
                        }
                        caffeineUtils.put("card",map);
                        transactionList.add(transaction);
                    }
                }
            }
//            批量修改流水数据表数据
            treasureTransactionService.updateBatchById(transactionList);
            currentTime = timer.interval();
            log.info("===>>数据补全-补全名称的数据数量：{}，共耗时{}秒", transactionList.size(), currentTime / 1000);
            transactionList.clear();
//        获取交易对手名称无效的数据并进行数据补充
            List<TreasureTransactionEntity> invalidCounterpartyNameList = treasureTransactionService.selectNameIsInvalidBlankBankAccountByCounterpartyName(caseId, TreasureConstants.ANONYMOUS_USER_NAME);
            log.info("===>>数据补全-获取交易对手名称无效的数据数量：{}，共耗时{}秒", invalidCounterpartyNameList.size(), currentTime / 1000);
            for (TreasureTransactionEntity transaction : invalidCounterpartyNameList) {
                boolean isUpdate = false;
                if (StrUtil.isBlank(transaction.getTradingCounterpartyCount())&&StrUtil.isBlank(transaction.getTradingCounterpartyCard())){
                    isUpdate=true;
                }
                if (accountNameMap.containsKey(transaction.getTradingCounterpartyCount())) {
                    transaction.setTradingCounterpartyName(accountNameMap.get(transaction.getTradingCounterpartyCount()));
                    isUpdate = true;
                }
                if (cardNameMap.containsKey(transaction.getTradingCounterpartyCard())) {
                    transaction.setTradingCounterpartyName(cardNameMap.get(transaction.getTradingCounterpartyCard()));
                    isUpdate = true;
                }
                if (isUpdate) {
                    transactionList.add(transaction);
                } else {
                    if (StrUtil.isBlank(transaction.getTradingCounterpartyName())) {
                        String key;
                        if (StrUtil.isNotBlank(transaction.getTradingCounterpartyCount())){
                            key=transaction.getTradingCounterpartyCount();
                        }else{
                            if (StrUtil.isNotBlank(transaction.getTradingCounterpartyCard())&&accountCard.containsKey(transaction.getTradingCounterpartyCard())){
                                key=accountCard.get(transaction.getTradingCounterpartyCard());
                            }else{
                                key=transaction.getTradingCounterpartyCard();
                            }
                        }
                        Map<String, Integer> map;
                        if (ObjectUtil.isNull(caffeineUtils.get("card",Map.class))){
                            map=new ConcurrentHashMap<>();
                            map.put(key,1);
                            transaction.setTradingCounterpartyName(TreasureConstants.ANONYMOUS_USER_NAME+map.get(key));
                            caffeineUtils.put("card",map);
                        }else {
                            map=caffeineUtils.get("card",Map.class);
                            if (map.containsKey(key)){
                                transaction.setTradingCounterpartyName(TreasureConstants.ANONYMOUS_USER_NAME+map.get(key));
                            }else {
                                int number=map.size()+1;
                                map.put(key,number);
                                transaction.setTradingCounterpartyName(TreasureConstants.ANONYMOUS_USER_NAME+number);
                            }
                        }
                        caffeineUtils.put("card",map);
                        transactionList.add(transaction);
                    }
                }
            }
//            批量修改流水数据表数据
            treasureTransactionService.updateBatchById(transactionList);
            currentTime = timer.interval();
            log.info("===>>数据补全-补全交易对手名称的数据数量：{}，共耗时{}秒", transactionList.size(), currentTime / 1000);
//        把有效且不同信息表的账号数据批量插入到账号表中
            saveBatch(validAndDistinctAccountSet);
            currentTime = timer.interval();
            log.info("===>>数据补全-新增账号数据数量：{}，共耗时{}秒", validAndDistinctAccountSet.size(), currentTime / 1000);
            long sumCostTime = timer.interval();
            log.info("===>>数据补全-完成，共耗时{}秒", sumCostTime / 1000);
        } catch (Exception e) {
            log.info("handleCompleteInvalidNameData Generate Error: {}", e.getMessage());
            return false;
        }
        return true;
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
//            //查询卡号是否已经存在
//            List<TreasureAccountEntity> accountList = list.stream().filter(account -> ObjectUtil.isNotNull(account.getCardNumber())&&ObjectUtil.isNotNull(treasureAccount.getCardNumber())&&account.getCardNumber().equals(treasureAccount.getCardNumber())).collect(Collectors.toList());
//            if (accountList.size()>0){
//                treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_DUPLICATE.getCode());
//            }
//            //查询账号是否已经存在
//            List<TreasureAccountEntity> accountList1 = list.stream().filter(account ->ObjectUtil.isNotNull(account.getAccountNumber())&&ObjectUtil.isNotNull(treasureAccount.getAccountNumber())&& account.getAccountNumber().equals(treasureAccount.getAccountNumber())).collect(Collectors.toList());
//            if (accountList1.size()>0){
//                if (TreasureAccountEnum.ACCOUNT_DUPLICATE.getCode().equals(treasureAccount.getStatus())){
//                    //账号和卡号重复
//                    treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT_ACCOUNT.getCode());
//                }else {
//                    treasureAccount.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT.getCode());
//                }
//            }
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
