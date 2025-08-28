package cn.szhg.tduck.handle;


import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.mapper.TreasureTransactionMapper;
import cn.szhg.tduck.treasure.service.KeyDatesService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class RepeatListener {

    private final TreasureFileMapper treasureFileMapper;

    private final TreasureTransactionMapper treasureTransactionMapper;

    private final CaffeineUtils caffeineUtils;


    public List<DuplicateDto> duplicateWithSql(String caseId, TreasureTransactionEntity treasureTransaction) {

        try {
            if (treasureTransaction == null) {
                handleNoDuplicateData(caseId);
            }
            // 1.查询所有的重复数据
            List<TreasureTransactionEntity> allEntities = treasureTransactionMapper.getFileNameAndSheetName(caseId,treasureTransaction);

            if (treasureTransaction == null) {
                updateFileStatusAndProgress(allEntities, caseId);
                return Collections.emptyList();
            }

            // 3. 按 codeStr 分组
            Map<String, List<TreasureTransactionEntity>> groupedMap = allEntities.stream()
                    .collect(Collectors.groupingBy(TreasureTransactionEntity::getCodeStr));

            // 4. 转换为 DuplicateDto 列表
            return groupedMap.entrySet().stream()
                    .map(entry -> new DuplicateDto(entry.getKey(), entry.getValue()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            log.error("处理重复数据时发生异常", e);
            return Collections.emptyList();
        }
    }

    private void handleNoDuplicateData(String caseId ) {

        LambdaQueryWrapper<TreasureFileEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .select(TreasureFileEntity::getId);
        treasureFileMapper.selectList(queryWrapper).forEach(
                file -> caffeineUtils.put(file.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED)
        );

    }

    private void updateFileStatusAndProgress(List<TreasureTransactionEntity> entities, String caseId) {
        Set<String> ids = entities.stream()
                .map(TreasureTransactionEntity::getSourceId)
                .collect(Collectors.toSet());

        if (!ids.isEmpty()) {
            LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
                    .in(TreasureFileEntity::getId, ids)
                    .ne(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())
                    .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode());
                    //.set(TreasureFileEntity::getRemarks, "数据重复,请确定数据是否替换或保留原数据");
            treasureFileMapper.update(null, updateWrapper);
        }

        LambdaQueryWrapper<TreasureFileEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TreasureFileEntity::getCaseId, caseId);
        treasureFileMapper.selectList(queryWrapper).forEach(
                file -> caffeineUtils.put(file.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED)
        );
    }



//    public void setFestivalDate(List<TreasureTransactionEntity> infoList) {
//        List<KeyDatesEntity> keyDatesEntities = keyDatesService.list();
//        for (TreasureTransactionEntity treasureTransactionEntity : infoList) {
//            //用DateUtil获取日期
//            //判断一下日期
//            if (treasureTransactionEntity.getTradingTime() == null) {
//                continue;
//            }
//            LocalDate localDate = treasureTransactionEntity.getTradingTime().toLocalDate();
//            //判断其是不是在某个节假日内
//            List<KeyDatesEntity> keyDatesEntityList = keyDatesEntities.stream().filter(item -> item.getStartDate().isBefore(localDate) && item.getEndDate().isAfter(localDate)).collect(Collectors.toList());
//            StringBuilder importDate= new StringBuilder();
//            for (KeyDatesEntity keyDatesEntity : keyDatesEntityList){
//                if (importDate.isEmpty()){
//                    importDate = new StringBuilder(keyDatesEntity.getFestivalName());
//                }
//                else{
//                    importDate.append(",").append(keyDatesEntity.getFestivalName());
//                }
//            }
//            treasureTransactionEntity.setImportantDate(importDate.toString());
//
//        }
//    }






//    @SuppressWarnings("unchecked")
//    public void setFileTime(String fileId, LocalDateTime localDateTime) {
//        // 获取缓存中的 map，若不存在则创建新的
//        Map<String, TimeDto> map = caffeineUtils.get(CaffeineConstants.TABLE_TIME, Map.class);
//        if (map == null) {
//            map = new ConcurrentHashMap<>();
//        } else {
//            // 创建新 map 避免直接修改缓存中的引用（可选）
//            map = new ConcurrentHashMap<>(map);
//        }
//
//        // 构造 TimeDto 实例
//        TimeDto timeDto = new TimeDto();
//        timeDto.setSuccess(false);
//        timeDto.setCreateTime1(localDateTime);
//
//        // 更新或插入
//        map.put(fileId, timeDto);
//
//        // 一次性写回缓存
//        caffeineUtils.put(CaffeineConstants.TABLE_TIME, map);
//    }


//    public void postProcessing(String caseId) {
//        caffeineUtils.delete(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + caseId);
//        // 删除时间缓存
//        //caffeineUtils.delete(CaffeineConstants.TABLE_TIME + caseId);
//        // 删除文件进度缓存
//        LambdaQueryWrapper<TreasureFileEntity> select = new LambdaQueryWrapper<TreasureFileEntity>()
//                .eq(TreasureFileEntity::getCaseId, caseId)
//                .select(TreasureFileEntity::getId);
//        List<TreasureFileEntity> fileEntities = treasureFileMapper.selectList(select);
//        fileEntities.forEach(fileEntity -> {
//            String id = fileEntity.getId();
//            caffeineUtils.delete(id + CaffeineConstants.FILE_STATUS);
//            caffeineUtils.delete(CaffeineConstants.TABLE_HEAD + id );
//            caffeineUtils.delete(CaffeineConstants.TRANSFORM+ id);
//        });
//
//    }
}
