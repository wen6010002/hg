package cn.szhg.tduck.treasure.listener;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.TreasureTransactionEntity;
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
    private TreasureRuleFilterService treasureRuleFilterService;

    @Autowired
    private KeyDatesService keyDatesService;

    @Autowired
    private TreasureAccountService treasureAccountService;
    @Autowired
    private TreasureTransactionService treasureTransactionService;

    @Resource(name="asyncExecutor")
    private Executor asyncExecutor;






    public void handleEvent(RepeatDto repeatDto) {
       if (ObjectUtil.isNull(repeatDto)){
           return;
       }
       String fileId = repeatDto.getFileId();
       String caseId=repeatDto.getCaseId();
       List<TreasureTransactionEntity> infoList = repeatDto.getInfoList();
       CompletableFuture.runAsync(() -> {
           //先存入数据库
           saveData(caseId, fileId, infoList);
           caffeineUtils.put(fileId + "_status", 70);

           Map<String, TimeDto> map = caffeineUtils.get("time", Map.class);
           System.out.println("-------------------------------------------");
           if (ObjectUtil.isNotNull(map)&&map.containsKey(fileId)) {
               TimeDto timeDto = map.get(fileId);
               if (ObjectUtil.isNotNull(timeDto)) {
                   timeDto.setSuccess(true);
                   caffeineUtils.put("time", map);
               }

           }
           System.out.println("+++++++++++++++++++++++++++++++++++++++++++");
       }, asyncExecutor).thenRun(()-> {
           System.out.println("/////////////////////////////////////////////////////////");


           System.out.println("=====================================================================");

//               TimeDto timeDto = map.get(fileId);
//               if (ObjectUtil.isNull(timeDto)) { return;}
//               LocalDateTime createTime1 = timeDto.getCreateTime1();
//               for (String id: map.keySet()) {
//                   if (!map.get(id).getSuccess()){
//                   map.get(id).getCreateTime1().isBefore(createTime1)
//                       return;
//                   }
//               }
               duplicateWithSql(caseId, fileId, infoList);
               caffeineUtils.put(fileId + "_status", 100);
               //删除缓存中fileId
              Map<String, TimeDto> map = caffeineUtils.get("time", Map.class);
              if (ObjectUtil.isNotNull(map)) {
                  map.remove(fileId);
                  caffeineUtils.put("time", map);
              }

               TreasureFileEntity file = treasureFileService.getById(fileId);
               if (!file.getStatus().equals(TreasureFileStatusEnum.FILE_DUPLICATE.getCode())&&!file.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())){
                   String remark="提取成功";
                   if(ObjectUtil.isNotNull(caffeineUtils.get("transform"+fileId))){
                       Map<String,String> map1 = caffeineUtils.get("transform" + fileId, Map.class);
                       for (String s : map1.keySet()) {
                           remark=remark+";表中的"+s+"改成"+map1.get(s);
                       }
                   }
                   file.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
                   caffeineUtils.put(fileId + "_status", 100);
                   file.setRemarks(remark);
                   updateById(file);
               }

       });


    }

    /**
     * 判断该文件数据跟数据库中的数据是否重复
     *
     * @param caseId
     * @param fileId
     * @param infoList
     */
    public void duplicateWithSql(String caseId, String fileId,
                                  List<TreasureTransactionEntity> infoList) {
        // todo start
        TreasureFileEntity treasureFile = treasureFileMapper.selectById(fileId);
        //重复数据
        List<TreasureTransactionEntity> repeatList = new ArrayList<>();
        List<RepeatVo> repeatInfoList = new ArrayList<>();
        // 获取重复数据map
        Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> repeatMap = getTreasureTransactionEntityListMap(fileId,caseId, infoList, repeatList);

        //构造返回值
        if (ObjectUtil.isNotNull(repeatMap)&& !repeatMap.isEmpty()) {
            //todo 数据重复处理手段
            //将repeatList中的重复数据与从数据库查出的对应数据进行合并
            repeatMap.forEach((key, value) -> {
                RepeatVo repeatVo = new RepeatVo();
                BeanUtil.copyProperties(key, repeatVo);
                repeatVo.setChildren(value);
                repeatInfoList.add(repeatVo);
            });
            //存在缓存里面
            caffeineUtils.put(fileId, repeatInfoList);
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_DUPLICATE.getCode());
            treasureFile.setRemarks("数据重复,请确定数据是否替换或保留原数据");
            treasureFileService.updateById(treasureFile);

        }

    }
//
//    //数据去重函数
//    public Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> getTreasureTransactionEntityListMap(String fileId,String caseId, List<TreasureTransactionEntity> infoList, List<TreasureTransactionEntity> repeatList) {
//        //判断
//        if(ObjectUtil.isNull(infoList)||infoList.isEmpty()){
//            return null;
//        }
//
//        // 定义格式化器，保留毫秒部分
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
//        // 将 LocalDateTime 转换为字符串
//        String formattedDateTime = infoList.get(0).getCreateTime1().format(formatter);
//
//        //  获取属于该专案的流水数据哈希列表
//        Set<Long> hashMixSet = transactionInfoService.selectHashMixValueListByFileIdAndCreateTime(caseId,fileId,formattedDateTime);
//        Set<Long> hashHfSet = transactionInfoService.selectHashHfValueListByFileIdAndCreateTime(caseId,fileId,formattedDateTime);
//
//        //todo 去重判断
//        Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> repeatMap = new HashMap<>();
//        //列表中的数据
//        Iterator<TreasureTransactionEntity> iterator = infoList.iterator();
//
//        while (iterator.hasNext()) {
//            TreasureTransactionEntity element = iterator.next();
//            /* 根据具体条件判断是否删除元素 */
//            if (hashMixSet.contains(element.getHashMix()) && hashHfSet.contains(element.getHashHf())) {
//                //将重复的数据放在repeatList中不应该将其删除
//                repeatList.add(element);
//                List<TreasureTransactionEntity> treasureTransactionEntities = transactionInfoService.selectByHashMixAndHashHf(element.getHashMix(), element.getHashHf(), caseId);
//                treasureTransactionEntities=treasureTransactionEntities.stream().filter(item-> !StrUtil.equals(item.getSourceId(),fileId)).collect(Collectors.toList());
//                for (TreasureTransactionEntity treasureTransactionEntity : treasureTransactionEntities) {
//                    if (!repeatMap.containsKey(treasureTransactionEntity)) {
//                        List<TreasureTransactionEntity> list = new ArrayList<>();
//                        list.add(element);
//                        repeatMap.put(treasureTransactionEntity, list);
//                    } else {
//                        repeatMap.get(treasureTransactionEntity).add(element);
//                    }
//                }
//            } else {
//                hashMixSet.add(element.getHashMix());
//                hashHfSet.add(element.getHashHf());
//            }
//        }
//        return repeatMap;
//    }

    // 数据去重函数
    public Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> getTreasureTransactionEntityListMap(String fileId, String caseId, List<TreasureTransactionEntity> infoList, List<TreasureTransactionEntity> repeatList) {
        // 判断
        if (ObjectUtil.isNull(infoList) || infoList.isEmpty()) {
            return Collections.emptyMap(); // 返回空Map而不是null
        }

        // 定义格式化器，保留毫秒部分
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
//        // 将 LocalDateTime 转换为字符串


        // 去重判断
        Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> repeatMap = new HashMap<>();
//        Set<Long> hashMixSet = transactionInfoService.selectHashMixValueListByFileIdAndCreateTime(caseId,fileId,formattedDateTime);
//        Set<Long> hashHfSet = transactionInfoService.selectHashHfValueListByFileIdAndCreateTime(caseId,fileId,formattedDateTime);

        //将数据库中的list全部查找出来
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TreasureTransactionEntity::getCaseId, caseId);
        wrapper.le(TreasureTransactionEntity::getCreateTime1, infoList.get(0).getCreateTime1());
        List<TreasureTransactionEntity>  transactionEntities=transactionInfoService.list(wrapper);
        transactionEntities= transactionEntities.stream().filter(item -> !StrUtil.equals(item.getSourceId(), fileId)).collect(Collectors.toList());
        // 获取属于该专案的流水数据哈希列表
        Set<Long> hashMixSet= transactionEntities.stream().map(TreasureTransactionEntity::getHashMix).collect(Collectors.toSet());
        Set<Long> hashHfSet= transactionEntities.stream().map(TreasureTransactionEntity::getHashHf).collect(Collectors.toSet());
        Map<String,List<TreasureTransactionEntity>> res=new HashMap<>();
        transactionEntities.stream().forEach(item->{
            String key=item.getHashMix()+"-"+item.getHashHf();
            res.computeIfAbsent(key,k->new ArrayList<>()).add(item);
        });

        for (TreasureTransactionEntity element : infoList) {
            if (isDuplicate(element, hashMixSet, hashHfSet)) {
                String key=element.getHashMix()+"-"+element.getHashHf();
                List<TreasureTransactionEntity> transactionEntities1 = res.get(key);
                if (ObjectUtil.isNull(transactionEntities1)){
                    continue;
                }
                for (TreasureTransactionEntity treasureTransactionEntity : transactionEntities1) {
                    repeatMap.computeIfAbsent(treasureTransactionEntity, k -> new ArrayList<>()).add(element);
                }

            } else {
                hashMixSet.add(element.getHashMix());
                hashHfSet.add(element.getHashHf());
            }
        }
        return repeatMap;
    }

    private boolean isDuplicate(TreasureTransactionEntity element, Set<Long> hashMixSet, Set<Long> hashHfSet) {
        return hashMixSet.contains(element.getHashMix()) && hashHfSet.contains(element.getHashHf());
    }

//    private void handleDuplicateElement(TreasureTransactionEntity element, Map<TreasureTransactionEntity, List<TreasureTransactionEntity>> repeatMap, String caseId, String fileId) {
//        List<TreasureTransactionEntity> treasureTransactionEntities = transactionInfoService.selectByHashMixAndHashHf(element.getHashMix(), element.getHashHf(), caseId)
//                .stream()
//                .filter(item -> !StrUtil.equals(item.getSourceId(), fileId))
//                .collect(Collectors.toList());
//
//        for (TreasureTransactionEntity treasureTransactionEntity : treasureTransactionEntities) {
//            repeatMap.computeIfAbsent(treasureTransactionEntity, k -> new ArrayList<>()).add(element);
//        }
//    }


    /**
     * 补全并保存数据
     * @param caseId
     * @param fileId
     * @param infoList
     */
    private void  saveData(String caseId, String fileId, List<TreasureTransactionEntity> infoList) {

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
