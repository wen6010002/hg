package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.*;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.dto.TreasureTransactionDto;
import cn.szhg.tduck.treasure.entity.*;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.manage.FilterManager;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.mapper.TreasureRuleTransformMapper;
import cn.szhg.tduck.treasure.service.*;
import cn.szhg.tduck.treasure.util.AsyncRunProcessUtils;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import cn.szhg.tduck.util.FilePathUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;

import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;


/**
 * 数据宝典文件Service业务层处理
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
@Slf4j
@Service
public class TreasureFileServiceImpl extends ServiceImpl<TreasureFileMapper, TreasureFileEntity> implements TreasureFileService {

    @Resource
    private TreasureTransactionService transactionInfoService;
    @Resource
    private TreasureRuleTransformMapper treasureRuleTransformMapper;
    @Resource
    private TreasureRuleFilterService treasureRuleFilterService;

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private KeyDatesService keyDatesService;

    @Resource
    private CaffeineUtils caffeineUtils;


    @Resource
    private FilterManager filterManager;

    @Resource
    private SnowflakeGenerator snowflakeGenerator;

    @Resource
    private ApplicationEventPublisher applicationEventPublisher;
    @Resource
    private TreasureAccountService treasureAccountService;




    /**
     * 通过专案id获取该专案的已删除文件列表*
     *
     * @param caseId   专案id
     * @param createBy createBy
     * @return 已删除文件列表
     */
    @Override
    public List<TreasureFileEntity> selectDeletedFileList(@Param("caseId") String caseId, String createBy) {
        return baseMapper.selectDeletedFileList(caseId, createBy);
    }

    /**
     * 根据路径逻辑恢复文件*
     *
     * @param caseId   专案id
     * @param filePath 路径
     * @return 恢复结果
     */
    @Override
    public boolean restoreFile(@Param("caseId") String caseId, String filePath) {
        return SqlHelper.retBool(baseMapper.restoreFile(caseId, filePath));
    }

    /**
     * 根据专案id物理删除数据*
     *
     * @param id       id
     * @param caseId   专案id
     * @param createBy createBy
     */
    @Override
    public void deleteFile(String id, @Param("caseId") String caseId, String createBy) {
        baseMapper.deleteFile(id, caseId, createBy);
    }

    @Override
    public Boolean deleteFileByFileIds(List<String> ids) {
        // 获取当前对象的代理对象
        TreasureFileServiceImpl proxy = (TreasureFileServiceImpl) AopContext.currentProxy();
        for (String id : ids) {
            // 查出所有的文件信息 进行过滤
            List<TreasureFileEntity> fileLists = proxy.list().stream().filter(item -> item.getFileId().equals(id)).distinct().toList();
            List<String> filePaths = proxy.list().stream().filter(item -> item.getFileId().equals(id)).map(TreasureFileEntity::getFilePath)
                    .distinct().toList();
            if (fileLists.isEmpty()){
                TreasureFileEntity treasureFileEntity = proxy.getById(id);
                //根据文件id删除对应的交易记录
                transactionInfoService.deleteByFileId(id);
                //逻辑删除文件
                proxy.removeById(id);
                //删除文件
                OssStorageFactory.getStorageService().delete(treasureFileEntity.getFilePath());
                proxy.deleteFile(id, null, null);
            }else{
                for (TreasureFileEntity fileList : fileLists) {
                    //根据文件id删除对应的交易记录
                    transactionInfoService.deleteByFileId(fileList.getId());
                    //逻辑删除文件
                    proxy.removeById(fileList.getId());
                }
                //删除文件
                OssStorageFactory.getStorageService().delete(filePaths.get(0));
                proxy.deleteFile(id, null, null);
            }
        }
        return Boolean.TRUE;
    }

    @Override
    public Map<String, Long> countFile(String caseId) {
        // todo 直接使用 sql查询出数量，不要全查后过滤
        //上传文件数量
        long uploadNum = this.list().stream().filter(i -> ObjectUtil.isNotNull(i.getCaseId()) && StrUtil.equals(i.getCaseId(),caseId))
                .map(TreasureFileEntity::getFileId).distinct().count();

        //已提取数量
        long extractNum = 0;
        List<String> fileIds = this.list().stream().filter(i -> ObjectUtil.isNotNull(i.getCaseId()) && i.getCaseId().equals(caseId)).map(TreasureFileEntity::getFileId).distinct().collect(Collectors.toList());
        for (String fileId : fileIds) {

            List<TreasureFileEntity> files = this.list().stream().filter(i->i.getFileId().equals(fileId)).collect(Collectors.toList());
            boolean flag=true;
            for (TreasureFileEntity file : files) {
                if (!file.getStatus().equals(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())||file.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())) {
                    flag=false;
                    break;
                }
            }
            if (flag) {
                extractNum++;
            }
        }
        //上传文件数量
        long repeatNum = this.list().stream().filter(i->ObjectUtil.isNotNull(i.getCaseId())&&StrUtil.equals(i.getCaseId(),caseId))
                .filter(i->i.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())||i.getStatus().equals(TreasureFileStatusEnum.FILE_DUPLICATE.getCode()))
                .distinct().count();

        Map<String, Long> resultMap = new HashMap<>(8);
        resultMap.put("uploadNum", uploadNum);
        resultMap.put("extractNum", extractNum);
        resultMap.put("repeatNum",repeatNum);
        return resultMap;
    }

    /**
     * 异步提取数据*
     *
     * @param processKey processKey
     * @param
     */
    @Override
    public RepeatDto asyncGovernData(String processKey, String fileId) {
         // 获取数据
         List<TreasureTransactionDto> treasureTransactionDtos = getDataList(processKey, fileId);
         TreasureFileEntity file = getById(fileId);
         if (!StrUtil.equals(file.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode())
                 &&!StrUtil.equals(file.getStatus(),TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())){
             caffeineUtils.put(fileId+"_status", 60);
         }
         if (ObjectUtil.isNotNull(treasureTransactionDtos) && !treasureTransactionDtos.isEmpty()){
             TreasureTransactionDto treasureTransactionDto = treasureTransactionDtos.getFirst();
             duplicate(treasureTransactionDto.getFileId(), treasureTransactionDto.getInfoList());
             return new RepeatDto(treasureTransactionDto.getCaseId(),treasureTransactionDto.getFileId(),treasureTransactionDto.getInfoList());
         }
         return null;
    }

    /**
     * 同表数据重复判断
     * @param fileId
     * @param infoList
     */
    private void duplicate(String fileId, List<TreasureTransactionEntity> infoList) {
        TreasureFileEntity treasureFile = baseMapper.selectById(fileId);
        if (ObjectUtil.isNull(treasureFile)) {
            // 处理文件不存在的情况
            return;
        }

        Map<String, List<TreasureTransactionEntity>> hashMap = new HashMap<>();
        for (TreasureTransactionEntity entity : infoList) {
            String key = entity.getHashMix().toString() + entity.getHashHf().toString();
            hashMap.computeIfAbsent(key, k -> new ArrayList<>()).add(entity);
        }

        List<RepeatVo> repeatInfoList = new ArrayList<>();
        for (List<TreasureTransactionEntity> entities : hashMap.values()) {
            if (entities.size() > 1) {
                RepeatVo repeatVo = new RepeatVo();
                repeatVo.setChildren(entities.subList(1, entities.size()));
                BeanUtil.copyProperties(entities.getFirst(), repeatVo);
                repeatInfoList.add(repeatVo);
            }
        }

        if (!repeatInfoList.isEmpty()) {
            caffeineUtils.put("file" + fileId, repeatInfoList);
            // 设置状态为同表数据重复
            treasureFile.setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
            treasureFile.setRemarks("数据重复,请确定数据是否替换或保留原数据");
            updateById(treasureFile);
        }
    }



    @SneakyThrows
    @SuppressWarnings("unchecked")
    private List<TreasureTransactionDto> getDataList(String processKey, String fileId){
        // todo 去掉流水属性感觉无用
//        List<TreasureRuleFilterEntity> attributeRuleList = treasureRuleFilterService.
//                list(Wrappers.<TreasureRuleFilterEntity>lambdaQuery()
//                    .eq(TreasureRuleFilterEntity::getFilterType, TreasureFilterTypeEnum.STATEMENT_ATTRIBUTES.getCode()));

        LocalDateTime localDateTime = FilePathUtil.getUniqueLocalDateTime();
        System.out.println("开始时间："+localDateTime);
        // 计时器
        TimeInterval timer = DateUtil.timer();

        List<TreasureTransactionDto> treasureTransactionDtos = new ArrayList<>();
        // 表头
        Map<String, Integer> excelHeadMap;
        // 规则
        Map<String, String> ruleMap;
        // 映射
        Map<String, List<Integer>> reflectMap;
        // 成功的文件数
//        int successNum = 0;
////                文件数据的总数量
//        int dataSumNum = 0;
////                插入数据的数量
//        int dataInsertNum = 0;

        //1.将表头的中文信息转化为 数据库中的字段信息 excelHeadMap
        try {
            TreasureFileEntity treasureFile = baseMapper.selectById(fileId);
            if (ObjectUtil.isNotNull(treasureFile)
                    && ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                    && ObjectUtil.notEqual(treasureFile.getTransformStatus(), TreasureFileTransformStatusEnum.FILE_TRANSITION_FAILED.getCode())
            ) {
                // 获取文件输入流
                InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                excelHeadMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
                //当执行了自动匹配规则时将excelHeadMap更改 todo
                Map<String,String> transformMap = caffeineUtils.get("transform" + fileId, Map.class);
                if (ObjectUtil.isNotNull(caffeineUtils.get("transform" + fileId)) && excelHeadMap != null){
                    for (String str : excelHeadMap.keySet()) {
                        if (transformMap.containsKey(str)){
                            for (String s : transformMap.keySet()) {
                                if (StrUtil.equals(str,s)){
                                    Integer index = excelHeadMap.get(str);
                                    excelHeadMap.remove(str);
                                    excelHeadMap.put(transformMap.get(str),index);
                                }
                            }
                        }
                    }
                }
                //2.读取数据
                // 获取转化规则
                TreasureRuleTransformEntity treasureTransform = treasureRuleTransformMapper.selectById(treasureFile.getTransformId());
                // todo 删除 StrUtil.isNotBlank(treasureTransform.getRule())
                if (ObjectUtil.isNotNull(treasureTransform) && StrUtil.isNotBlank(treasureTransform.getRule())) {
//                    ruleMap = JsonUtils.jsonToMap(treasureTransform.getRule());
                      ruleMap = treasureTransform.getRuleDict();
                    if (CollUtil.isNotEmpty(ruleMap)) {
//                            AsyncRunProcessUtils.setProcess(processKey, TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + TreasureTransformRuleConstants.PROCESS_START) / fileLen, "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】进行数据读取");
                        // 获取一一对应的映射关系
                        reflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadMap);
                        //  需要重新获取文件流，不然会报错
                        inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                        try {
                            //                                获取该文件所属专案id
                            String caseId = treasureFile.getCaseId();
                            TreasureTransactionDto treasureTransactionDto = new TreasureTransactionDto();
                            treasureTransactionDto.setCaseId(caseId);
                            treasureTransactionDto.setFileId(treasureFile.getId());
                            // 获取数据集
                            List<TreasureTransactionEntity> transactionEntities = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple(inputStream, treasureFile, reflectMap, excelHeadMap);

                            // 补全字段
                            transactionEntities.forEach(item -> {
                                item.setSourceId(fileId);
                                item.setCaseId(caseId);
                                // todo 去掉流水属性感觉无用
                                //item.setStatementAttributes(treasureRuleFilterService.getStatementAttributes(item, attributeRuleList));
                            });
                            // 补全名称无效数据
                            transactionEntities = treasureAccountService.handleCompleteInvalidNameDataByZzh(null, transactionEntities);
                            // 处理数据，把其中的流水属性【其它】根据条件转为【工资】
                            // todo 去掉流水属性感觉无用
                            //transactionEntities = transactionInfoService.handleOtherDataToSalaryDataByZzh(treasureFile.getCaseId(), transactionEntities);

                            if (ObjectUtil.isNull(transactionEntities)){
                                treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
                                treasureFile.setRemarks("文件内容为空");
                                baseMapper.updateById(treasureFile);
                            }

                            //利用雪花算法生成id并将创建时间创建出来
                            transactionEntities.forEach(treasureTransactionEntity ->{
                                        treasureTransactionEntity.setCreateTime1(localDateTime).setId(snowflakeGenerator.next().toString());
                                    }
                            );
                            //将每个表格的时间插入到 caffeine 中
                            Map<String, TimeDto> map = ObjectUtil.isNull(caffeineUtils.get("time"))
                                    ? new ConcurrentHashMap<>()
                                    : caffeineUtils.get("time", Map.class);
                            TimeDto timeDto = new TimeDto();
                            timeDto.setSuccess(false);
                            timeDto.setCreateTime1(localDateTime);
                            map.put(fileId, timeDto);
                            caffeineUtils.put("time", map);


                            treasureTransactionDto.setInfoList(transactionEntities);
                            treasureTransactionDtos.add(treasureTransactionDto);
//                                    treasureFile = getObject(caseId, fileId, treasureFile, infoList);
//                                    saveData(caseId, fileId, treasureFile, infoList);


                        } catch (Exception e) {
                            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                            treasureFile.setRemarks("数据格式出现异常，请检查该文件是否正确！");
                            log.warn("文件{}，数据提取失败，异常信息{}", treasureFile, e.getMessage());
//                                AsyncRunProcessUtils.setProcess(processKey, (TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + 1) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】提取失败");
                            baseMapper.updateById(treasureFile);
                        }
                    }
                }
            }


            //getObject(processKey, timer, successNum, dataSumNum, dataInsertNum, fileLen, caseId);
        } catch (Exception e) {
            long sumCostTime = timer.interval();
            AsyncRunProcessUtils.setProcess(processKey, e.getMessage(), 1, sumCostTime);
            log.error("数据提取异常", e);
        }
        return treasureTransactionDtos;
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
//            String importDate="";
//            for (KeyDatesEntity keyDatesEntity : keyDatesEntityList){
//                if (importDate.equals("")){
//                    importDate=keyDatesEntity.getFestivalName();
//                }
//                else{
//                    importDate=importDate+","+keyDatesEntity.getFestivalName();
//                }
//            }
//            treasureTransactionEntity.setImportantDate(importDate);
//
//        }
//    }



    @Override
    public CompletableFuture<Void> extractData(String fileId, Map<String, Object> resultMap)  {

            Map<String, Integer> excelHeadMap = new HashMap<>(32);
            // 1.获取所有的转换规则,转换规则只有管理员角色才能加
            List<TreasureRuleTransformEntity> transformList = treasureRuleTransformService.list(Wrappers.<TreasureRuleTransformEntity>lambdaQuery()
                    .eq(TreasureRuleTransformEntity::getDelFlag, CommonConstants.FLAG_NO)
                    .orderByAsc(TreasureRuleTransformEntity::getSort)
            );
            //获取transformList中的ruleDict
            List<Map<String,String>> ruleDicts = transformList.stream().map(TreasureRuleTransformEntity::getRuleDict).toList();

            Integer successNum = 0;
            Integer failedNum = 0;
            // 获取文件对象
            TreasureFileEntity treasureFile = getById(fileId);
                // 只有未处理的文件数据才可以提取
                if (
                        ObjectUtil.isNotNull(treasureFile)
                        && ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                        && StrUtil.isNotBlank(treasureFile.getFilePath())
                ) {
                    // 获取文件输入流
                    InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                    try {
                        // 获取要提前表格的表头信息
                        excelHeadMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
                        if (ObjectUtil.isNotNull(excelHeadMap)){
                            caffeineUtils.put("head" + fileId , excelHeadMap.keySet());
                            caffeineUtils.put(fileId + "_status", 15);
                        }
                    } catch (Exception e) {
                        caffeineUtils.put(fileId + "_status", 100);
                        treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                        treasureFile.setRemarks("提取失败");
                        baseMapper.updateById(treasureFile);
                        e.printStackTrace();
                    }
                }
                // 转换规则匹配
                if (CollUtil.isNotEmpty(excelHeadMap)){
                    boolean isMate=true;
                    String transformId = "";
                    for (TreasureRuleTransformEntity treasureTransform : transformList) {
                        // 主要规则匹配
                        //System.out.println("treasureTransform  ==> name=" + treasureTransform.getName() + ";sort=" + treasureTransform.getSort());
                        Map<String, String> ruleDict = treasureTransform.getRuleDict();
                        isMate = true;
                        if (CollUtil.isNotEmpty(ruleDict)) {
                            // 校验是否完全匹配
                            for (String dictKey : ruleDict.keySet()) {
                                String dictValue = ruleDict.get(dictKey);
                                String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
                                //只有当表头中包含了规则中的全部字段才算转换成功
                                for (String dictTmp : dictList) {
                                    if (StrUtil.isNotBlank(dictTmp) && !excelHeadMap.containsKey(dictTmp)) {
                                        isMate = false;
                                        break;
                                    }
                                }
                                if (!isMate) {
                                    break;
                                }
                            }
                            // 完全匹配 记录规则id
                            if (isMate) {
                                transformId = treasureTransform.getId();
                                break;
                            }
                        }
                    }

                    if (isMate) {
                        // 如果有匹配的规则 更新文件状态
                        treasureFile.setTransformId(transformId);
                        treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode());
                        treasureFile.setRemarks("提取中");
                        updateById(treasureFile);
                        caffeineUtils.put(fileId + "_status", 30);
                        successNum++;
                    } else {
                        // 固定规则不匹配
                        boolean success = false;
                        try {
                            //success表示找到了匹配规则
                            success = filterManager.executeFilters(treasureFile);
                        } catch (Exception e) {
                            success=true;
                            e.printStackTrace();
                        }
                        if (success) {
                            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                            treasureFile.setRemarks("表头匹配失败，请检查该文件是否正确！");
                            caffeineUtils.put(fileId + "_status", 100);
                            updateById(treasureFile);
                            failedNum++;
                        } else{
                                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
                                treasureFile.setRemarks("提取成功");
                        }
                    }
                } else {
                    treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
                    treasureFile.setRemarks("未获取到表头,请检查该文件是否正确！");
                    caffeineUtils.put(fileId + "_status", 100);
                    updateById(treasureFile);
                }

        //开启自动匹配模式
        if (StrUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())){
            String tryTransformId=getMatch(new ArrayList<>(excelHeadMap.keySet()));
            Map<String,String> matchMap=new HashMap<>();
            //最多能支持两个字段自动匹配
            int count=2;
            //获取id规则
            TreasureRuleTransformEntity transformEntity = treasureRuleTransformService.getById(tryTransformId);
            Map<String, String> ruleDict = transformEntity.getRuleDict();
            if (CollUtil.isNotEmpty(ruleDict)) {
                // 校验是否完全匹配
                for (String dictKey : ruleDict.keySet()) {
                    String dictValue = ruleDict.get(dictKey);
                    String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
                    //只有当表头中包含了规则中的全部字段才算转换成功
                    for (String dictTmp : dictList) {
                        if (StrUtil.isNotBlank(dictTmp) && !excelHeadMap.containsKey(dictTmp)) {
                            //获取ruleDicts
                            List<String> keys = ruleDicts.stream().map(item -> item.get(dictKey)).distinct().collect(Collectors.toList());
                            if (CollUtil.isNotEmpty(keys)){
                                for (String key : keys) {
                                    if (ObjectUtil.isNotNull(key)&&excelHeadMap.containsKey(key)){
                                        matchMap.put(key,dictTmp);
                                        count--;
                                        break;
                                    }
                                }
                                //todo
                            }
                        }
                    }
                    if (count < 0){
                        break;
                    }
                }
                if (count >= 0){
                    treasureFile.setTransformId(tryTransformId);
                    // 缓存转化规则
                    caffeineUtils.put("transform"+fileId,matchMap);
                    caffeineUtils.put(fileId + "_status", 30);
                    updateById(treasureFile);
                }
            }

        }
        return null;
    }

    @Override
    public List<RepeatVo> selectDuplicateData(String fileId) {
        return (List<RepeatVo>) caffeineUtils.get(fileId);

    }

    /**
     * 保留新数据--当前file跟数据库之间的数据重复
     * @param ids
     */
    @Override
    public void keepNew(String fileId,List<String> ids) {
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        //将没有包含在ids中的transactioninfo给删掉
        List<RepeatVo> repeatVoList= (List<RepeatVo>) caffeineUtils.get(fileId);
        repeatVoList=repeatVoList.stream().filter(repeatVo -> !ids.contains(repeatVo.getId())).collect(Collectors.toList());
        if (repeatVoList.size()>0){
            //删除对应的缓存
            caffeineUtils.delete(fileId);
            caffeineUtils.put(fileId,repeatVoList);
        }else{
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
            if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
                treasureFile.setRemarks("提取成功");
            }
            updateById(treasureFile);
            //删除对应的缓存
            caffeineUtils.delete(fileId);

        }

    }

    /**
     * 合并去重--当前file跟数据库之间的数据重复
     * @param ids
     */

    @Override
    public void merge(String fileId,List<String> ids) {

        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);


        //将新数据删掉
        List<RepeatVo> repeatVoList= (List<RepeatVo>) caffeineUtils.get(fileId);
        List<RepeatVo> NoRepeatList = repeatVoList.stream().filter(repeatVo -> !ids.contains(repeatVo.getId())).collect(Collectors.toList());
        repeatVoList=repeatVoList.stream().filter(repeatVo -> ids.contains(repeatVo.getId())).collect(Collectors.toList());
        for (RepeatVo repeatVo : repeatVoList) {
            for (TreasureTransactionEntity child : repeatVo.getChildren()) {
                 transactionInfoService.removeById(child.getId());
            }
        }
        if (NoRepeatList.size()>0){
            //删除对应的缓存
            caffeineUtils.delete(fileId);
            caffeineUtils.put(fileId,NoRepeatList);
        }else{
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());

            if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
                treasureFile.setRemarks("提取成功");
            }
            updateById(treasureFile);
            //删除对应的缓存
            caffeineUtils.delete(fileId);

        }

    }

    /***
     *
     * 合并去重--当前file内的数据重复
     * @param ids
     */

    @Override
    public void deleteAndMerge(List<String> ids) {
        //获取transactionInfo中的fileId
        TreasureTransactionEntity transactionEntity = transactionInfoService.getById(ids.get(0));
        String fileId=transactionEntity.getSourceId();
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        //将新数据删掉
        List<RepeatVo> repeatVoList= (List<RepeatVo>) caffeineUtils.get("file"+fileId);
        List<RepeatVo> NoRepeatList = repeatVoList.stream().filter(repeatVo -> !ids.contains(repeatVo.getId())).collect(Collectors.toList());
        repeatVoList=repeatVoList.stream().filter(repeatVo->ids.contains(repeatVo.getId())).collect(Collectors.toList());
        for (RepeatVo repeatVo : repeatVoList) {
            for (TreasureTransactionEntity child : repeatVo.getChildren()) {
                transactionInfoService.removeById(child.getId());
            }
        }
        if (NoRepeatList.size()>0){
            //删除对应的缓存
            caffeineUtils.delete("file"+fileId);
            caffeineUtils.put("file"+fileId,NoRepeatList);
        }else{
            treasureFile.setFileStatus(TreasureFileStatus1Enum.NORMAl.getCode());

            if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
                treasureFile.setRemarks("提取成功");
            }
            updateById(treasureFile);
            //删除对应的缓存
            caffeineUtils.delete("file"+fileId);
        }

    }

    /**
     * 保留新数据--当前file内的数据重复
     * @param ids
     */
    @Override
    public void retain(List<String> ids) {
        //获取transactionInfo中的fileId
        TreasureTransactionEntity transactionEntity = transactionInfoService.getById(ids.getFirst());
        String fileId=transactionEntity.getSourceId();
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        //将没有包含在ids中的transactionInfo给删掉
        List<RepeatVo> repeatVoList= (List<RepeatVo>) caffeineUtils.get("file"+fileId);
        repeatVoList=repeatVoList.stream().filter(repeatVo -> !ids.contains(repeatVo.getId())).collect(Collectors.toList());
        caffeineUtils.delete("file"+fileId);
        if (!repeatVoList.isEmpty()){
            //删除对应的缓存
            caffeineUtils.put("file"+fileId,repeatVoList);
        }else{
            treasureFile.setFileStatus(TreasureFileStatus1Enum.NORMAl.getCode());
            if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
                treasureFile.setRemarks("提取成功");
            }
            updateById(treasureFile);
        }

    }



    /**
     * 全部保留新数据--当前file跟数据库之间的数据重复
     * @param fileId
     */
    @Override
    public void allKeepNew(String fileId) {
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
        if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
            treasureFile.setRemarks("提取成功");
        }
        updateById(treasureFile);

        //删除对应的缓存
        caffeineUtils.delete(fileId);


    }

    /**
     * 全部合并去重--当前file跟数据库之间的数据重复
     * @param fileId
     */

    @Override
    public void allMerge(String fileId) {
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
        if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
            treasureFile.setRemarks("提取成功");
        }
        updateById(treasureFile);
        //将新数据删掉
        List<RepeatVo> repeatVoList= (List<RepeatVo>) caffeineUtils.get(fileId);
        for (RepeatVo repeatVo : repeatVoList) {
            for (TreasureTransactionEntity child : repeatVo.getChildren()) {
                transactionInfoService.removeById(child.getId());
            }
        }
        //删除对应的缓存
        caffeineUtils.delete(fileId);

    }

    /***
     *
     * 全部合并去重--当前file内的数据重复
     * @param fileId
     */

    @Override
    @SuppressWarnings("unchecked")
    public void allDeleteAndMerge(String fileId) {
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        // 更新一下文件状态
        treasureFile.setFileStatus(TreasureFileStatus1Enum.NORMAl.getCode());
        if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())
                && StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())
        ){
            treasureFile.setRemarks("提取成功");
        }
        updateById(treasureFile);
        //将新进的重复数据删掉
        List<RepeatVo> repeatVoList= (List<RepeatVo>) caffeineUtils.get("file"+fileId);
        for (RepeatVo repeatVo : repeatVoList) {
            for (TreasureTransactionEntity child : repeatVo.getChildren()) {
                transactionInfoService.removeById(child.getId());
            }
        }
        //删除对应的缓存
        caffeineUtils.delete("file"+fileId);
    }

    /**
     * 全部保留新数据--当前file内的数据重复
     * @param fileId
     */
    @Override
    public void allRetain(String fileId) {
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        treasureFile.setFileStatus(TreasureFileStatus1Enum.NORMAl.getCode());
        if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&StrUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
            treasureFile.setRemarks("提取成功");
        }
        updateById(treasureFile);

        //删除对应的缓存
        caffeineUtils.delete("file"+fileId);
    }

    /**
     * 获取与当前表头匹配度最高的规则
     * @param excelHead
     * @return
     */
    @Override
    public String getMatch(List<String> excelHead) {
        double match=0.0;
        String templateId="";
        List<TreasureRuleTransformEntity> list = treasureRuleTransformService.list();
        for (TreasureRuleTransformEntity treasureRuleTransformEntity : list) {
            Map<String, String> ruleMaps = treasureRuleTransformEntity.getRuleDict();
             List<String> ruleMap = ruleMaps.values().stream().collect(Collectors.toList());
                int count=0;
                int count1=0;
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



    public synchronized List<TreasureFileEntity>  getInfo(TreasureFileEntity treasureFile) throws IOException {


        //url = OssStorageFactory.getStorageService().upload(file.getInputStream(), FilePathUtil.generatePath(file.getOriginalFilename()));
        //获取文件的信息:
        Workbook workbook = null;
        InputStream inputStream = null;
        List<TreasureFileEntity> treasureFileEntities = new ArrayList<>();
        try{
            System.out.println("-=-=-=-=-=-=");
            System.out.println(treasureFile.getFilePath());
            inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
            IOUtils.setByteArrayMaxOverride(271676592);
            workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
            //获取其有几个sheet
            int numberOfSheets = workbook.getNumberOfSheets();
            //利用雪花算法生成file_id
            String fileIdAll = snowflakeGenerator.next().toString();
            for (int i = 0; i < numberOfSheets; i++) {
                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
                treasureFileEntity.setSheetNum(i);
                treasureFileEntity.setFileId(fileIdAll);
                treasureFileEntity.setSheetName(workbook.getSheetName(i));
                //treasureFileEntity.setDelFlag(1);
                save(treasureFileEntity);
                // todo 直接将这数据设置为逻辑删除了
                removeById(treasureFileEntity);
                treasureFileEntities.add(treasureFileEntity);
            }

        } finally {
            inputStream.close();
            if(ObjectUtil.isNotNull(workbook)){
                workbook.close();
            }
        }
        return treasureFileEntities;
    }

    @Override
    public synchronized List<TreasureFileEntity> getUploadTreasureInfo(MultipartFile file) throws IOException {

        String url = OssStorageFactory.getStorageService().upload(file.getInputStream(), FilePathUtil.generatePath(file.getOriginalFilename()));
        TreasureFileEntity treasureFile = new TreasureFileEntity();
        treasureFile
                .setFileName(file.getOriginalFilename())
                .setFilePath(url)
                .setUploadTime(LocalDateTime.now())
                .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
        //获取文件的信息:
        Workbook workbook = null;
        InputStream inputStream = null;
        List<TreasureFileEntity> treasureFileEntities = new ArrayList<>();
        try{
            inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
            IOUtils.setByteArrayMaxOverride(271676592);
            workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
            //获取其有几个sheet
            int numberOfSheets = workbook.getNumberOfSheets();
            //利用雪花算法生成file_id
            String fileIdAll = snowflakeGenerator.next().toString();
            for (int i = 0; i < numberOfSheets; i++) {
                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
                treasureFileEntity.setSheetNum(i);
                treasureFileEntity.setFileId(fileIdAll);
                treasureFileEntity.setSheetName(workbook.getSheetName(i));
                //treasureFileEntity.setDelFlag(1);
                save(treasureFileEntity);
                removeById(treasureFileEntity);
                treasureFileEntities.add(treasureFileEntity);
            }

        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if(ObjectUtil.isNotNull(workbook)){
                workbook.close();
            }
        }
        return treasureFileEntities;
    }

    @Override
    public Page<TreasureFileEntity> pageTreasureFileEntity(Page<TreasureFileEntity> page,TreasureFileEntity treasureFile) {
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());
        treasureFile.setCreateBy(SecurityUtils.getUserId());

        //当源文件数据重复时status，进行status的转换 todo 5是什么意识 为什么没有放到常量中
        if (StrUtil.equals(treasureFile.getStatus(),"5")){
            treasureFile= treasureFile.setStatus(null).
                    setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
        }
        // todo  simpleQuery 对性能要求高考虑不要用
//        return Result.success(treasureFileService.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile)));


//        LambdaQueryWrapper<TreasureFileEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper
//                .eq(TreasureFileEntity::getCreateBy,treasureFile.getCreateBy())
//                .eq(StrUtil.isNotBlank(treasureFile.getStatus()),TreasureFileEntity::getFileStatus,treasureFile.getFileStatus())
//                .eq(StrUtil.isNotBlank(treasureFile.getFileName()),TreasureFileEntity::getFileName,treasureFile.getFileName())
//                .eq(TreasureFileEntity::getCaseId,treasureFile.getCaseId())
//        ;
        Page<TreasureFileEntity> fileEntityPage = this.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile));

        // 嵌套表格（分页以子表为基础）
        List<TreasureFileEntity> records = fileEntityPage.getRecords();
        Set<String> fileIds = records.stream().map(i -> i.getFileId()).collect(Collectors.toSet());
        List<TreasureFileEntity> newRecords = new ArrayList<>();
        for (String fileId : fileIds) {
            List<TreasureFileEntity> fileEntities = records.stream().filter(i -> i.getFileId().equals(fileId)).collect(Collectors.toList());
            if (fileEntities.size()==1){
                // 一个sheet
                newRecords.add(fileEntities.get(0));
            }else{
                TreasureFileEntity entity = new TreasureFileEntity();
                BeanUtil.copyProperties(fileEntities.get(0),entity);
                entity.setId(fileId);
                //Integer flag = 0;
                //children
                List<TreasureFileEntity> children = new ArrayList<>();
                for (TreasureFileEntity fileEntity : fileEntities) {

                    fileEntity.setFileName(fileEntity.getSheetName());
                    children.add(fileEntity);
                }
                entity.setChildren(children);
                newRecords.add(entity);
            }
        }
        // 对newRecords按createTime倒序
//        newRecords.sort(Comparator.comparing(TreasureFileEntity::getCreateTime).reversed());
        fileEntityPage.setRecords(newRecords);
        //设置total
        fileEntityPage.setTotal(page.getTotal());
        return fileEntityPage;
    }


}
