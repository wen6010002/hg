package cn.szhg.tduck.treasure.listener;



import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.entity.BaseEntity;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.mapper.TreasureTransactionMapper;
import cn.szhg.tduck.treasure.service.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import static com.baomidou.mybatisplus.extension.toolkit.Db.updateById;

@Slf4j
@Component
@RequiredArgsConstructor
public class RepeatListener {

    private final TreasureFileMapper treasureFileMapper;

    private final TreasureTransactionMapper treasureTransactionMapper;

    private final CaffeineUtils caffeineUtils;


    @Autowired
    @Lazy
    private  TreasureFileService treasureFileService;


    @Autowired
    TreasureTransactionService treasureTransactionServiceImpl;

    private final KeyDatesService keyDatesService;

    @Resource(name="asyncExecutor")
    private Executor asyncExecutor;

    /**
     * 入库
     * @param repeatDto 重复数据
     * @return
     */
    public CompletableFuture<Void> handleEvent(RepeatDto repeatDto) {
            if (ObjectUtil.isNull(repeatDto)) {
                return new CompletableFuture<Void>();
            }
            String fileId = repeatDto.getFileId();
            String caseId = repeatDto.getCaseId();
            List<TreasureTransactionEntity> infoList = repeatDto.getInfoList();

            // 标记失败
            // 使用自定义线程池
            //caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);

            CompletableFuture<Void> voidCompletableFuture = CompletableFuture.runAsync(() -> {
                        try {
                            log.info("【{}】开始保存数据到数据库", fileId);
                            saveData(caseId, fileId, infoList);
                            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.SEVENTY);
                            updateGlobalTimeCache(fileId);
                        } catch (Exception e) {
                            log.error("【{}】保存数据时发生异常", fileId, e);
                            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, -1); // 标记失败
                        }
                    }, asyncExecutor)
                    .thenRunAsync(() -> {
                        try {
                            log.info("【{}】开始执行数据重复处理", fileId);
                            removeFileFromTimeCache(fileId);
                            updateFileStatus(fileId);
                            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.EIGHTY_FIVE);
                        } catch (Exception e) {
                            log.error("【{}】数据重复处理阶段异常", fileId, e);
                        }
                    }, asyncExecutor);

            return voidCompletableFuture;


    }


    private void updateFileStatus(String fileId) {
        TreasureFileEntity file = treasureFileService.getById(fileId);
        if (file == null) return;

        if (TreasureFileStatusEnum.FILE_DUPLICATE.getCode().equals(file.getStatus())
                || TreasureFileStatus1Enum.FILE_DUPLICATE.getCode().equals(file.getFileStatus())) {
            return; // 跳过重复文件
        }
        String remark = buildRemarkMessage(fileId);
        file.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
        file.setRemarks(remark);
        updateById(file);
    }

    @SuppressWarnings("unchecked")
    private String buildRemarkMessage(String fileId) {
        StringBuilder remark = new StringBuilder("提取成功");
        Map<String, String> transformMap = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);

        if (transformMap != null && !transformMap.isEmpty()) {
            for (Map.Entry<String, String> entry : transformMap.entrySet()) {
                remark.append(";表中的").append(entry.getKey()).append("改成").append(entry.getValue());
            }
        }

        return remark.toString();
    }

    public void duplicateWithSql2(String caseId) {

        try {
            // 0.先删除缓存中的数据重复
            caffeineUtils.delete(caseId);
            //System.out.println(Thread.currentThread().getName() + "--数据重复");
            // 1. 先查出所有重复的id
            List<String> treasureTransactionEntityIds = treasureTransactionMapper.findDuplicateCodeStrs(caseId);
            //System.out.println("数据重复数量：" + treasureTransactionEntityIds.size());
            if (CollectionUtils.isEmpty(treasureTransactionEntityIds)){
                LambdaQueryWrapper<TreasureFileEntity> queryWrapper = new LambdaQueryWrapper<>();
                queryWrapper.eq(TreasureFileEntity::getCaseId,caseId).select(TreasureFileEntity::getId);
                treasureFileMapper.selectList(queryWrapper).stream().map(BaseEntity::getId).forEach(
                        fileId -> {
                            // 改为删除这个文件的值, 因为这个文件已经处理完成.这样可以释放内存
                            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
                        }
                );
                return ;
            }

            // 2.查询复合条件的TreasureTransactionEntity
            List<TreasureTransactionEntity> treasureTransactionEntities = new ArrayList<>();
            int batchSize = 2000;
            for (int i = 0; i < treasureTransactionEntityIds.size(); i += batchSize) {
                int end = Math.min(i + batchSize, treasureTransactionEntityIds.size());
                List<String> subIds = treasureTransactionEntityIds.subList(i, end);

                List<TreasureTransactionEntity> batchResult = treasureTransactionMapper.getFileNameAndSheetNameByCaseId(caseId, subIds);
                treasureTransactionEntities.addAll(batchResult); // 或者按逻辑合并成 DuplicateDto
            }

            //System.out.println("数据重复对象数量：" + treasureTransactionEntities.size());

            // 使用 Java Stream 进行分组
            Map<String, List<TreasureTransactionEntity>> groupedMap = treasureTransactionEntities.parallelStream()
                    .collect(Collectors.groupingBy(
                            TreasureTransactionEntity::getCodeStr
                    ))
                    .entrySet().stream()
                    .filter(e -> e.getValue().size() > 1)
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

            Set<String> ids = treasureTransactionEntities.stream()
                    .map(TreasureTransactionEntity::getSourceId)
                    .collect(Collectors.toSet());

            //System.out.println("数据重复数量：" + ids.size());


            LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
                    .in(TreasureFileEntity::getId, ids)
                    .ne(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())
                    .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                    .set(TreasureFileEntity::getRemarks, "数据重复,请确定数据是否替换或保留原数据");

            treasureFileMapper.update(updateWrapper);
            LambdaQueryWrapper<TreasureFileEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(TreasureFileEntity::getCaseId,caseId);
            treasureFileMapper.selectList(queryWrapper).stream().map(BaseEntity::getId).forEach(
                    fileId -> {
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
                    }
            );
            // 转换为 List<DuplicateDto>
            List<DuplicateDto> collect = groupedMap.entrySet().stream()
                    .map(entry -> {
                        DuplicateDto dto = new DuplicateDto();
                        dto.setHashCodeStr(entry.getKey());
                        dto.setTransactionEntities(entry.getValue());
                        return dto;
                    })
                    .collect(Collectors.toList());

            caffeineUtils.put(caseId, collect);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * 数据去重函数
     * 本函数的目的是在给定的交易信息列表中找出重复的交易信息，并将它们映射到一个Map中 ，key为 参考数据，value为重复数据
     * 重复的判断依据是交易的混合哈希和哈希本身，如果这两者相同，则认为是重复的交易
     *
     * @param fileId 文件ID，用于标识数据来源
     * @param caseId 案件ID，用于限定查询范围
     * @param infoList 待处理的交易信息列表
     * @return 返回一个Map，键是原始交易信息，值是与之重复的交易信息列表
     */
    public Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> getTreasureTransactionEntityListMap(
            String fileId,
            String caseId,
            List<TreasureTransactionEntity> infoList)
    {
        // 判断
        if (ObjectUtil.isNull(infoList) || infoList.isEmpty()) {
            return Collections.emptyMap(); // 返回空Map而不是null
        }
        Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> repeatMap = new HashMap<>();

        // 将数据库中入库时间在当前数据之前的的list全部查找出来
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TreasureTransactionEntity::getCaseId, caseId);
        //这里只需要做异表不需要等于
        wrapper.lt(TreasureTransactionEntity::getCreateTime1, infoList.getFirst().getCreateTime1());
        wrapper.ne(TreasureTransactionEntity::getSourceId, fileId);
        List<TreasureTransactionEntity>  transactionEntities = treasureTransactionServiceImpl.list(wrapper);
       // transactionEntities = transactionEntities.stream().filter(item -> !StrUtil.equals(item.getSourceId(), fileId)).toList();

        // 获取属于该专案的流水数据哈希列表
//        Set<Long> hashMixSet= transactionEntities.stream().map(TreasureTransactionEntity::getHashMix).collect(Collectors.toSet());
//        Set<Long> hashHfSet= transactionEntities.stream().map(TreasureTransactionEntity::getHashHf).collect(Collectors.toSet());
//        Map<String,List<TreasureTransactionEntity>> res = new HashMap<>();
//        // 将交易实体根据哈希值组合成映射，便于后续查重
//        transactionEntities.forEach(item->{
//            String key = item.getHashMix()+"-"+item.getHashHf();
//            res.computeIfAbsent(key,k->new ArrayList<>()).add(item);
//        });

        // 获取属于该专案的流水数据哈希列表
        Set<Long> hashMixSet = new HashSet<>();
        Set<Long> hashHfSet = new HashSet<>();
        Map<String, List<TreasureTransactionEntity>> res = new HashMap<>();

        for (TreasureTransactionEntity item : transactionEntities) {
            Long hashMix = item.getHashMix();
            Long hashHf = item.getHashHf();

            hashMixSet.add(hashMix);
            hashHfSet.add(hashHf);

            String key = hashMix + "-" + hashHf;
            res.computeIfAbsent(key, k -> new ArrayList<>()).add(item);
        }


        // 遍历输入的交易信息列表，进行去重处理
        for (TreasureTransactionEntity element : infoList) {
            // 如果当前交易信息是重复的，则将其添加到结果映射中
            if (isDuplicate(element, hashMixSet, hashHfSet)) {
                String key= element.getHashMix()+"-"+element.getHashHf();
                List<TreasureTransactionEntity> transactionEntities1 = res.get(key);
                if (ObjectUtil.isNull(transactionEntities1)){
                    continue;
                }
                for (TreasureTransactionEntity treasureTransactionEntity : transactionEntities1) {
                    repeatMap.computeIfAbsent(treasureTransactionEntity, k -> new ArrayList<>()).add(element);
                }

            } else {
                // 如果当前交易信息不是重复的，则将其哈希值添加到已知哈希值集合中
                hashMixSet.add(element.getHashMix());
                hashHfSet.add(element.getHashHf());
            }
        }
        return repeatMap;
    }

    private boolean isDuplicate(TreasureTransactionEntity element, Set<Long> hashMixSet, Set<Long> hashHfSet) {
        return hashMixSet.contains(element.getHashMix()) && hashHfSet.contains(element.getHashHf());
    }



    /**
     * 补全并保存数据
     * @param caseId
     * @param fileId
     * @param infoList
     */
    private void saveData(String caseId, String fileId, List<TreasureTransactionEntity> infoList) {
        TreasureFileEntity treasureFile = treasureFileService.getById(fileId);
        // 如果为空表就跳过 || StrUtil.equals(treasureFile.getFileStatus(), TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())
        if(ObjectUtil.isEmpty(treasureFile) ){
            return ;
        }
        if (CollUtil.isNotEmpty(infoList)) {


            //补全重点日期
            setFestivalDate(infoList);
            //dataSumNum += dataNum;
            //dataNum = infoList.size();
            //todo 增加一层过滤，排除掉一些不符合的数据
            //对手账户名称清洗，排除天猫，京东，淘宝，美团，拼多多，财付通
            //tradingCounterpartyName
            //对方账号清洗：9位，10位为商户号
            //AsyncRunProcessUtils.setProcess(processKey, (TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + TreasureTransformRuleConstants.PROCESS_READ + TreasureTransformRuleConstants.PROCESS_REMOVE) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】的数据清洗结束，剩余" + dataNum + "条数据");

            //将name为空或者""找出来


            int dataNum = 0;
            dataNum = infoList.size();
            for (int tmpIndex = 0; tmpIndex < dataNum; tmpIndex += TreasureTransformRuleConstants.BATCH_INSERT_NUM) {
                int tmpLen = tmpIndex + TreasureTransformRuleConstants.BATCH_INSERT_NUM;
                tmpLen = Math.min(tmpLen, dataNum);
                // todo 考虑使用 不需要事物的大文件事物回滚会导致h2数据库崩溃
                try {
                    treasureTransactionServiceImpl.saveBatch(infoList.subList(tmpIndex, tmpLen));
                }catch (Exception e){
                    log.error("批量插入数据失败，文件id为：{}",fileId);
                    System.out.println(e.getMessage());
                    e.printStackTrace();
                }
                //AsyncRunProcessUtils.setProcess(processKey, (TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + TreasureTransformRuleConstants.PROCESS_READ + TreasureTransformRuleConstants.PROCESS_REMOVE + TreasureTransformRuleConstants.PROCESS_SAVE * tmpLen / dataNum) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】的数据进行存储,已插入" + (tmpLen + 1) + "条数据，共有" + dataNum + "条数据.");
            }
            //dataInsertNum += dataNum;

            //successNum++;
            //AsyncRunProcessUtils.setProcess(processKey, ((TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE - 1) * (fileIndex + 1) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】提取成功");
        } else {
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
            treasureFile.setRemarks("可提取的数据条数为0！");
            //AsyncRunProcessUtils.setProcess(processKey, (TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + 1) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】提取失败");
            treasureFileMapper.updateById(treasureFile);
        }
        //对已存储在数据库中流水数据的名称和交易对方名称进行数据补全
//        treasureAccountService.handleCompleteInvalidNameData(null);
        //                对流水属性进行补全
//        treasureTransactionService.handleOtherDataToSalaryData(treasureFile.getCaseId());
        System.out.println(Thread.currentThread().getName()+"---插入数据完成");

    }

    public void setFestivalDate(List<TreasureTransactionEntity> infoList) {
        List<KeyDatesEntity> keyDatesEntities = keyDatesService.list();
        for (TreasureTransactionEntity treasureTransactionEntity : infoList) {
            //用DateUtil获取日期
            //判断一下日期
            if (treasureTransactionEntity.getTradingTime() == null) {
                continue;
            }
            LocalDate localDate = treasureTransactionEntity.getTradingTime().toLocalDate();
            //判断其是不是在某个节假日内
            List<KeyDatesEntity> keyDatesEntityList = keyDatesEntities.stream().filter(item -> item.getStartDate().isBefore(localDate) && item.getEndDate().isAfter(localDate)).collect(Collectors.toList());
            String importDate="";
            for (KeyDatesEntity keyDatesEntity : keyDatesEntityList){
                if (importDate.equals("")){
                    importDate=keyDatesEntity.getFestivalName();
                }
                else{
                    importDate=importDate+","+keyDatesEntity.getFestivalName();
                }
            }
            treasureTransactionEntity.setImportantDate(importDate);

        }
    }




    public void fileStatusAdd(String fileId){
        // 每次调用都+10
        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS,
                (int)caffeineUtils.get(fileId + CaffeineConstants.FILE_STATUS) + ProgressConstants.TEN
        );
    }


    @SuppressWarnings("unchecked")
    public void setFileTime(String fileId, LocalDateTime localDateTime) {
        // 获取缓存中的 map，若不存在则创建新的
        Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.TABLE_TIME, Map.class);
        if (map == null) {
            map = new ConcurrentHashMap<>();
        } else {
            // 创建新 map 避免直接修改缓存中的引用（可选）
            map = new ConcurrentHashMap<>(map);
        }

        // 构造 TimeDto 实例
        TimeDto timeDto = new TimeDto();
        timeDto.setSuccess(false);
        timeDto.setCreateTime1(localDateTime);

        // 更新或插入
        map.put(fileId, timeDto);

        // 一次性写回缓存
        caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
    }

    @SuppressWarnings("unchecked")
    private void updateGlobalTimeCache(String fileId) {
        // todo 更新全局时间缓存
        Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.FILE_STATUS, Map.class);
        if (map != null && map.containsKey(fileId)) {
            TimeDto timeDto = map.get(fileId);
            if (timeDto != null) {
                timeDto.setSuccess(true);
                caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private void removeFileFromTimeCache(String fileId) {
        // todo 移除文件时间缓存
        Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.TABLE_TIME, Map.class);
        if (map != null) {
            map.remove(fileId);
            caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
        }
    }

    public void postProcessing(String caseId) {
        caffeineUtils.delete(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + caseId);
        // 删除时间缓存
        caffeineUtils.delete(CaffeineConstants.TABLE_TIME + caseId);
        // 删除文件进度缓存
        LambdaQueryWrapper<TreasureFileEntity> select = new LambdaQueryWrapper<TreasureFileEntity>()
                .eq(TreasureFileEntity::getCaseId, caseId)
                .select(TreasureFileEntity::getId);
        List<TreasureFileEntity> fileEntities = treasureFileMapper.selectList(select);
        fileEntities.forEach(fileEntity -> {
            String id = fileEntity.getId();
            caffeineUtils.delete(id + CaffeineConstants.FILE_STATUS);
            caffeineUtils.delete(CaffeineConstants.TABLE_HEAD + id );
            caffeineUtils.delete(CaffeineConstants.TRANSFORM+ id);
        });

    }
}
