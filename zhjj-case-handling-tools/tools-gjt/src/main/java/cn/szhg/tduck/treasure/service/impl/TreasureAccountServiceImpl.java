package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureAccountEnum;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.mapper.TreasureAccountMapper;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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


    private final SnowflakeGenerator snowflakeGenerator;

    private final TreasureTransactionService treasureTransactionService;

    private final CaffeineUtils caffeineUtils;

    private final ReentrantLock lock = new ReentrantLock();


    /**
     * 账户信息
     */
    private final ConcurrentHashMap<String, TreasureAccountEntity> accountMap = new ConcurrentHashMap<>();
    /**
     * 卡号信息
     */
    private final ConcurrentHashMap<String, TreasureAccountEntity> cardMap = new ConcurrentHashMap<>();

    @Transactional(rollbackFor = Exception.class)
    protected void saveOrUpdateBatchMyself(List<TreasureAccountEntity> entityList) {
        if (entityList == null || entityList.isEmpty()) {
            return ;
        }

        int batchSize = TreasureTransformRuleConstants.BATCH_INSERT_NUM;
        int totalSize = entityList.size();

        for (int i = 0; i < totalSize; i += batchSize) {
            List<TreasureAccountEntity> subList = entityList.subList(i, Math.min(i + batchSize, totalSize));

            List<TreasureAccountEntity> updateList = new ArrayList<>();
            List<TreasureAccountEntity> insertList = new ArrayList<>();

            for (TreasureAccountEntity entity : subList) {
                if (entity.getId() != null) {
                    updateList.add(entity);
                } else {
                    insertList.add(entity);
                }
            }
            try {
                // 执行更新操作
                if (!baseMapper.updateBatch(updateList)) {
                    return ;
                }
                // 执行插入操作
                if (!baseMapper.batchInsert(insertList)) {
                    return ;
                }
            }catch (Exception e) {
                e.printStackTrace();
                log.error("批量更新数据失败：{}", e.getMessage());
                return ;
            }

        }
    }

    @Override
    public void truncateTable() {
        baseMapper.truncateTable();
    }

    public void loadDbAccount() {
        // 1. 从数据库加载已有的账户和卡信息
        List<TreasureAccountEntity> existingAccounts = this.list();
        for (TreasureAccountEntity account : existingAccounts) {
            if (account.getAccountNumber() != null){
                accountMap.put(account.getAccountNumber(), account);
            }
            if (account.getCardNumber() != null){
                cardMap.put(account.getCardNumber(), account);
            }
        }
        // 2.清空数据库
//        this.truncateTable();
    }

    public void buildDictionary(List<TreasureTransactionEntity> transactions) {
        //2.补全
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
    }
    private void processAccount(
            String name,
            String accountNo,
            String cardNo,
            String feedbackUnit,
            String idCard,
            Map<String, TreasureAccountEntity> accountMap,
            Map<String, TreasureAccountEntity> cardMap) {

        // 如果 accountNo 和 cardNo 都为空，直接返回
        if (StrUtil.isBlank(accountNo) && StrUtil.isBlank(cardNo)) {
            return;
        }
        TreasureAccountEntity entity = null;
        // 1. 尝试通过 accountNo 查找实体
        if (StrUtil.isNotBlank(accountNo)) {
            entity = accountMap.get(accountNo);
        }

        // 2. 如果账号为空或accountMap中不包含这个accountNo，尝试通过 cardNo 查找实体
        if (entity == null && StrUtil.isNotBlank(cardNo)) {
            entity = cardMap.get(cardNo);
        }

        // 3. 如果找到实体，更新字段并返回
        if (entity != null) {
            updateEntityFields(entity, name, feedbackUnit, idCard, accountNo, cardNo, accountMap, cardMap);
            return;
        }
        // 4. 两者都不存在，创建新实体并添加到 Map 中
        entity = new TreasureAccountEntity(name, feedbackUnit, accountNo, cardNo, idCard, null, null);
        entity.setId(snowflakeGenerator.next().toString());

        if (StrUtil.isNotBlank(accountNo)) {
            accountMap.put(accountNo, entity);
        }
        if (StrUtil.isNotBlank(cardNo)) {
            cardMap.put(cardNo, entity);
        }
    }

    /**
     * 更新实体字段，确保只填充空字段，避免覆盖已有数据
     */
    private void updateEntityFields(
            TreasureAccountEntity existing,
            String name,
            String feedbackUnit,
            String idCard,
            String accountNo,
            String cardNo,
            Map<String, TreasureAccountEntity> accountMap,
            Map<String, TreasureAccountEntity> cardMap) {

        if (StrUtil.isNotBlank(name) && StrUtil.isBlank(existing.getName())) {
            existing.setName(name);
        }
        if (StrUtil.isNotBlank(feedbackUnit) && StrUtil.isBlank(existing.getBankName())) {
            existing.setBankName(feedbackUnit);
        }
        if (StrUtil.isNotBlank(idCard) && StrUtil.isBlank(existing.getIdCard())) {
            existing.setIdCard(idCard);
        }

        // 更新 accountNo 并同步到 accountMap
        if (StrUtil.isNotBlank(accountNo) && StrUtil.isBlank(existing.getAccountNumber())) {
            existing.setAccountNumber(accountNo);
            accountMap.put(accountNo, existing);
        }
        if (StrUtil.isNotBlank(cardNo) && StrUtil.isBlank(existing.getCardNumber())) {
            // 更新 cardNo 并同步到 cardMap
            existing.setCardNumber(cardNo);
            cardMap.put(cardNo, existing);
        }
    }

    @Override
    public void saveTreasureAccountToMap(List<TreasureTransactionEntity> transactions) {
        buildDictionary(transactions);
    }

    @Override
    public void saveTreasureAccountToDb() {
        ArrayList<TreasureAccountEntity> allAccounts = new ArrayList<>(accountMap.values());
        allAccounts.addAll(cardMap.values());
        int batchSize = TreasureTransformRuleConstants.BATCH_INSERT_NUM;
        for (int i = 0; i < allAccounts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, allAccounts.size());
            List<TreasureAccountEntity> batch = allAccounts.subList(i, end);
            //this.saveOrUpdateBatchMyself(batch);
            this.saveOrUpdateBatch(batch);
        }
    }


    @Override
    public void fillAnonymousNames() {
        accountMap.clear();
        cardMap.clear();

        Long  sequence = (Long) caffeineUtils.get("sequence");


        if (sequence == null){
            lock.lock();
            try {
                sequence = (Long) caffeineUtils.get("sequence");
                if (sequence == null){
                    // 获取当前数据库中的最后一个匿名用户编号 匿名n
                    LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
                    wrapper
                            .select(TreasureTransactionEntity::getName, TreasureTransactionEntity::getTradingCounterpartyName)
                            .like(TreasureTransactionEntity::getName, "匿名")
                            .or()
                            .like(TreasureTransactionEntity::getTradingCounterpartyName, "匿名");
                    List<TreasureTransactionEntity> list = treasureTransactionService.list(wrapper);



                    // 提取所有包含“匿名”的名字
                    Set<String> anonymousNames = list.stream()
                            .flatMap(entity -> Stream.of(entity.getName(), entity.getTradingCounterpartyName()))
                            .filter(str -> str != null && str.startsWith("匿名"))
                            .collect(Collectors.toSet());

                    // 使用正则提取数字部分
                    Pattern pattern = Pattern.compile("^匿名(\\d+)$");

                    Optional<Integer> maxNumber = anonymousNames.stream()
                            .map(pattern::matcher)
                            .filter(Matcher::matches)
                            .map(matcher -> Integer.parseInt(matcher.group(1)))
                            .max(Integer::compareTo);

                    sequence = (long) (maxNumber.orElse(0) + 1); // 下一个可用的编号
                    caffeineUtils.put("sequence", sequence);
                }
            } finally {
                lock.unlock();
            }

        }
        // 查询所有 name 为空的记录
        List<TreasureAccountEntity> accounts = this.list(
                new LambdaQueryWrapper<TreasureAccountEntity>()
                        .isNull(TreasureAccountEntity::getName)
                        .or()                                   // 或者
                        .eq(TreasureAccountEntity::getName, "")
        );
        for (TreasureAccountEntity account : accounts) {
            account.setName("匿名" + sequence);
            sequence++;
            // 更新单个账户
            this.updateById(account);
        }
        caffeineUtils.put("sequence", sequence);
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
