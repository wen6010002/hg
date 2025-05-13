package cn.szhg.tduck.police.listener;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.police.dto.PoliceRepeatDto;
import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.police.service.PoliceTransactionService;
import cn.szhg.tduck.police.vo.PeopleRepeatVo;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

import static com.baomidou.mybatisplus.extension.toolkit.Db.updateById;

@Component
@Slf4j
public class PoliceRepeatListener {

    @Resource(name = "asyncExecutor")
    private Executor asyncExecutor;

    @Autowired
    private TreasureFileService treasureFileService;

    @Autowired
    private CaffeineUtils caffeineUtils;

    @Autowired
    private PoliceTransactionService policeTransactionService;

    @Autowired
    private TreasureFileMapper treasureFileMapper;


    public void handleEvent(PoliceRepeatDto policeRepeatDto){
        if (ObjectUtil.isNull(policeRepeatDto)){
            return;
        }
        String fileId = policeRepeatDto.getFileId();
        String caseId=policeRepeatDto.getCaseId();
        List<PeopleCensusEntity>infoList = policeRepeatDto.getInfoList();

        CompletableFuture.runAsync(()->{
            saveData(caseId,fileId,infoList);
            caffeineUtils.put(fileId+"_status",70);

        },asyncExecutor).thenRun(()->{
            System.out.println("/////////////////////////////////////////////////////////");


            System.out.println("=====================================================================");
            duplicateWithSql(caseId,fileId,infoList);
            caffeineUtils.put(fileId+"_status",100);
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

    private void saveData(String caseId,String fileId,List<PeopleCensusEntity>infoList){
        TreasureFileEntity treasureFile=treasureFileService.getById(fileId);
        if (CollUtil.isNotEmpty(infoList)) {
            int dataNum=0;
            dataNum=infoList.size();
            for(int tmpIndex=0;tmpIndex<dataNum;tmpIndex+= TreasureTransformRuleConstants.BATCH_INSERT_NUM){
                int tmplen=tmpIndex+ TreasureTransformRuleConstants.BATCH_INSERT_NUM;
                tmplen=Math.min(tmplen,dataNum);
                try{
                    policeTransactionService.saveBatch(infoList.subList(tmpIndex,tmplen));
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }else{
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
            treasureFile.setRemarks("可提取的数据条数为0！");
            treasureFileMapper.updateById(treasureFile);
        }

    }

    /**
     * 判断该文件数据跟数据库中的数据是否重复
     *
     * @param caseId
     * @param fileId
     * @param infoList
     */
    public void duplicateWithSql(String caseId, String fileId,
                                 List<PeopleCensusEntity> infoList) {
        // todo start
        TreasureFileEntity treasureFile = treasureFileMapper.selectById(fileId);
        //重复数据
        List<PeopleCensusEntity> repeatList = new ArrayList<>();
        List<PeopleRepeatVo> repeatInfoList = new ArrayList<>();
        // 获取重复数据map
        Map<PeopleCensusEntity, List<PeopleCensusEntity>> repeatMap = getpeopleCenusEntityListMap(fileId,caseId, infoList, repeatList);

        //构造返回值
        if (ObjectUtil.isNotNull(repeatMap)&& !repeatMap.isEmpty()) {
            //todo 数据重复处理手段
            //将repeatList中的重复数据与从数据库查出的对应数据进行合并
            repeatMap.forEach((key, value) -> {
                PeopleRepeatVo repeatVo = new PeopleRepeatVo();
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

    // 数据去重函数
    public Map<PeopleCensusEntity, List<PeopleCensusEntity>> getpeopleCenusEntityListMap(String fileId, String caseId, List<PeopleCensusEntity> infoList, List<PeopleCensusEntity> repeatList) {
        // 判断
        if (ObjectUtil.isNull(infoList) || infoList.isEmpty()) {
            return Collections.emptyMap(); // 返回空Map而不是null
        }

        // 定义格式化器，保留毫秒部分
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
//        // 将 LocalDateTime 转换为字符串


        // 去重判断
        Map<PeopleCensusEntity, List<PeopleCensusEntity>> repeatMap = new HashMap<>();
//        Set<Long> hashMixSet = transactionInfoService.selectHashMixValueListByFileIdAndCreateTime(caseId,fileId,formattedDateTime);
//        Set<Long> hashHfSet = transactionInfoService.selectHashHfValueListByFileIdAndCreateTime(caseId,fileId,formattedDateTime);

        //将数据库中的list全部查找出来
        LambdaQueryWrapper<PeopleCensusEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PeopleCensusEntity::getCaseId, caseId);
        List<PeopleCensusEntity>  transactionEntities=policeTransactionService.list(wrapper);

        transactionEntities= transactionEntities.stream().filter(item -> !StrUtil.equals(item.getSourceId(), fileId)).collect(Collectors.toList());
        Set<String> IdCardSet=transactionEntities.stream().map(PeopleCensusEntity::getIdentityCard).collect(Collectors.toSet());
        Map<String,List<PeopleCensusEntity>> res=new HashMap<>();
        transactionEntities.stream().forEach(item->{
            String key=item.getIdentityCard();
            res.computeIfAbsent(key,k->new ArrayList<>()).add(item);
        });

        for (PeopleCensusEntity element : infoList) {
            if (isDuplicate(element,IdCardSet)) {
                String key=element.getIdentityCard();
                List<PeopleCensusEntity> transactionEntities1 = res.get(key);
                if (ObjectUtil.isNull(transactionEntities1)){
                    continue;
                }
                for (PeopleCensusEntity treasureTransactionEntity : transactionEntities1) {
                    repeatMap.computeIfAbsent(treasureTransactionEntity, k -> new ArrayList<>()).add(element);
                }

            } else {
               IdCardSet.add(element.getIdentityCard());
            }
        }
        return repeatMap;
    }

    private boolean isDuplicate(PeopleCensusEntity element, Set<String> idCardSet) {
        return idCardSet.contains(element.getIdentityCard());
    }

}
