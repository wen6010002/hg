package cn.szhg.tduck.treasure.listener;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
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
import cn.szhg.tduck.treasure.service.*;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import static com.baomidou.mybatisplus.extension.toolkit.Db.updateById;

@Component
@Slf4j
public class RepeatListener {

    @Autowired
    private TreasureFileMapper treasureFileMapper;

    @Autowired
    private CaffeineUtils caffeineUtils;

    @Autowired
    private TreasureFileService treasureFileService;

    @Autowired
    private TreasureTransactionService transactionInfoService;


    @Autowired
    private KeyDatesService keyDatesService;

    @Resource(name="asyncExecutor")
    private Executor asyncExecutor;

    public CompletableFuture<Void> handleEvent(RepeatDto repeatDto) {
        if (ObjectUtil.isNull(repeatDto)) {
            return null;
        }

        String fileId = repeatDto.getFileId();
        String caseId = repeatDto.getCaseId();
        List<TreasureTransactionEntity> infoList = repeatDto.getInfoList();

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
                        //duplicateWithSql2(caseId);
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);

                        removeFileFromTimeCache(fileId);
                        updateFileStatus(fileId);

                    } catch (Exception e) {
                        log.error("【{}】数据重复处理阶段异常", fileId, e);
                    }
                }, asyncExecutor);// 使用自定义线程池
        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
        return voidCompletableFuture;
    }

    private void updateGlobalTimeCache(String fileId) {
        Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.FILE_STATUS, Map.class);
        if (map != null && map.containsKey(fileId)) {
            TimeDto timeDto = map.get(fileId);
            if (timeDto != null) {
                timeDto.setSuccess(true);
                caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
            }
        }
    }
    private void removeFileFromTimeCache(String fileId) {
        Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.TABLE_TIME, Map.class);
        if (map != null) {
            map.remove(fileId);
            caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
        }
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


    @SuppressWarnings("unchecked")
//    public void handleEvent2(RepeatDto repeatDto) {
//       if (ObjectUtil.isNull(repeatDto)){
//           return;
//       }
//       String fileId = repeatDto.getFileId();
//       String caseId=repeatDto.getCaseId();
//       List<TreasureTransactionEntity> infoList = repeatDto.getInfoList();
//       CompletableFuture.runAsync(() -> {
//           //先存入数据库
//           saveData(caseId, fileId, infoList);
//           caffeineUtils.put(fileId + "_status", 70);
//           // 缓存插入数据的全局时间
//           Map<String, TimeDto> map = caffeineUtils.get("time", Map.class);
//           if (ObjectUtil.isNotNull(map)&&map.containsKey(fileId)) {
//               TimeDto timeDto = map.get(fileId);
//               if (ObjectUtil.isNotNull(timeDto)) {
//                   timeDto.setSuccess(true);
//                   caffeineUtils.put("time", map);
//               }
//
//           }
//       }, asyncExecutor).thenRun(()-> {
//               caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, 100);
//               //删除缓存中fileId
//              Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.TABLE_TIME, Map.class);
//              if (ObjectUtil.isNotNull(map)) {
//                  map.remove(fileId);
//                  caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
//              }
//
//               TreasureFileEntity file = treasureFileService.getById(fileId);
//               if (!file.getStatus().equals(TreasureFileStatusEnum.FILE_DUPLICATE.getCode())&&!file.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())){
//                   String remark = "提取成功";
//                   if(ObjectUtil.isNotNull(caffeineUtils.get(CaffeineConstants.TRANSFORM+fileId))){
//                       Map<String,String> map1 = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);
//                       for (String s : map1.keySet()) {
//                           remark = remark + ";表中的"+s+"改成"+map1.get(s);
//                       }
//                   }
//                   file.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
//                   caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, 100);
//                   file.setRemarks(remark);
//                   updateById(file);
//               }
//
//       });
//
//
//    }
//
//    /**
//     * 判断该文件数据跟数据库中的数据是否重复
//     *
//     * @param caseId
//     * @param fileId
//     * @param infoList
//     */
//    public void duplicateWithSql(String caseId, String fileId,
//                                  List<TreasureTransactionEntity> infoList) {
//        // 获取所有的文件数据
//        TreasureFileEntity treasureFile = treasureFileMapper.selectById(fileId);
//        // 重复数据
//        List<RepeatVo> repeatInfoList = new ArrayList<>();
//        // 获取重复数据map
//        Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> repeatMap =
//                getTreasureTransactionEntityListMap(fileId,caseId,infoList);
//
//        //构造返回值
//        if (ObjectUtil.isNotNull(repeatMap)&& !repeatMap.isEmpty()) {
//            //todo 数据重复处理手段
//            //将repeatList中的重复数据与从数据库查出的对应数据进行合并
//            repeatMap.forEach((key, value) -> {
//                RepeatVo repeatVo = new RepeatVo();
//                BeanUtil.copyProperties(key, repeatVo);
//                repeatVo.setChildren(value);
//                repeatInfoList.add(repeatVo);
//            });
//            //将重复数据存在缓存里面
//            caffeineUtils.put(fileId, repeatInfoList);
//            // 设置状态为 【异表数据重复】
//            treasureFile.setStatus(TreasureFileStatusEnum.FILE_DUPLICATE.getCode());
//            treasureFile.setRemarks("数据重复,请确定数据是否替换或保留原数据");
//            treasureFileService.updateById(treasureFile);
//        }
//
//    }
    public void duplicateWithSql2(String caseId) {
        System.out.println(Thread.currentThread().getName()+"--duplicateWithSql2");
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TreasureTransactionEntity::getCaseId, caseId);

        List<TreasureTransactionEntity>  transactionEntities = transactionInfoService.getFileNameAndSheetNameByCaseId(caseId);
        // 使用 Java Stream 进行分组
        Map<String, List<TreasureTransactionEntity>> groupedMap = transactionEntities.stream()
                .collect(Collectors.groupingBy(
                        TreasureTransactionEntity::getCodeStr
                ))
                .entrySet().stream()
                .filter(e -> e.getValue().size() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        // 通过groupedMap 中的key查找出所有的sourceId 然后 更新这些 TreasureFileEntity 为 数据重复
        Set<String> strings = groupedMap.keySet();
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper1 = new LambdaQueryWrapper<>();
        wrapper1.in(TreasureTransactionEntity::getCodeStr,strings).select(TreasureTransactionEntity::getSourceId);
        List<String>  ids = transactionInfoService.list(wrapper1).stream().map(TreasureTransactionEntity::getSourceId).toList();
        List<TreasureFileEntity> treasureFiles = treasureFileMapper.selectBatchIds(ids);
        treasureFiles.forEach(treasureFile ->{
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_DUPLICATE.getCode());
            treasureFile.setRemarks("数据重复,请确定数据是否替换或保留原数据");
            treasureFileService.updateById(treasureFile);
        });

        // 转换为 List<DuplicateDto>
        List<DuplicateDto> collect = groupedMap.entrySet().stream()
                .map(entry -> {
                    DuplicateDto dto = new DuplicateDto();
                    dto.setHashCodeStr(entry.getKey());
                    dto.setTransactionEntities(entry.getValue());
                    return dto;
                })
                .collect(Collectors.toList());
        caffeineUtils.delete(caseId);
        System.out.println("collect::size---->"+ collect.size());
        caffeineUtils.put(caseId, collect);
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
        List<TreasureTransactionEntity>  transactionEntities = transactionInfoService.list(wrapper);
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

        TreasureFileEntity treasureFile=treasureFileService.getById(fileId);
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
                    transactionInfoService.saveBatch(infoList.subList(tmpIndex, tmpLen));
                }catch (Exception e){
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
}
