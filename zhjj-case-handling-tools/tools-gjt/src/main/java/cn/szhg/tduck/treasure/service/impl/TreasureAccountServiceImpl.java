package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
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


    private final CaffeineUtils caffeineUtils;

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




    @SuppressWarnings("unchecked")
    public List<TreasureAccountEntity> buildDictionary(List<TreasureTransactionEntity> transactions) {
        // 1. 从数据库加载已有的账户和卡信息
        List<TreasureAccountEntity> existingAccounts = this.list();
        // 1. 加载缓存中的 accountMap 和 cardMap
        Object accObj = caffeineUtils.get("accountMap");
        Object cardObj = caffeineUtils.get("cardMap");
        Map<String, TreasureAccountEntity> accountMap = (accObj instanceof Map) ? (Map<String, TreasureAccountEntity>) accObj : new HashMap<>();
        Map<String, TreasureAccountEntity> cardMap = (cardObj instanceof Map) ? (Map<String, TreasureAccountEntity>) cardObj : new HashMap<>();
        if (ObjectUtil.isEmpty(accountMap)){
            accountMap = new HashMap<>();
        }
        if (ObjectUtil.isEmpty(cardMap)){
            cardMap = new HashMap<>();
        }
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
        caffeineUtils.put("accountMap", accountMap);
        caffeineUtils.put("cardMap", cardMap);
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
        // 删除缓存
        caffeineUtils.delete("accountMap");
        caffeineUtils.delete("cardMap");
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
