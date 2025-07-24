package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.filter.DynamicKeywordMatcher;
import cn.szhg.tduck.filter.KeywordMatcher;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.filter.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.dto.TreasureTransactionDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.listener.RepeatListener;
import cn.szhg.tduck.adapter.bankStream.FilterManager;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.mapper.TreasureRuleTransformMapper;
import cn.szhg.tduck.treasure.mapper.TreasureTransactionMapper;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.service.rule.TreasureRuleFilterService;
import cn.szhg.tduck.treasure.util.AsyncRunProcessUtils;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import cn.szhg.tduck.util.FilePathUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;


/**
 * 数据宝典文件Service业务层处理
 *
 * @author tduck
 * &#064;date  2023-10-17 10:56:24
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureFileServiceImpl extends ServiceImpl<TreasureFileMapper, TreasureFileEntity> implements TreasureFileService {

    private final TreasureTransactionService transactionInfoService;

    private final TreasureRuleTransformService treasureRuleTransformService;

    private final CaffeineUtils caffeineUtils;

    private final FilterManager filterManager;

    private final SnowflakeGenerator snowflakeGenerator;

    private final TreasureAccountService treasureAccountService;

    private final TreasureTransactionMapper treasureTransactionMapper;


    private final DynamicKeywordMatcher dynamicKeywordMatcher;

    private final RepeatListener repeatListener;


    @Resource(name="asyncExecutor")
    private Executor executor;



    @Override
    public Page<TreasureFileEntity> pageTreasureFileEntity(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
        // 1. 设置分页与排序
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());

        // 2. 设置创建人信息
        treasureFile.setCreateBy(SecurityUtils.getUserId());

        // 3. 状态转换：如果 status == "5"，表示重复文件，需转换为新的状态码
        if (ObjectUtil.equals(5, treasureFile.getStatus())) {
            treasureFile.setStatus(null);
            treasureFile.setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
        }

        // 4. 执行分页查询
        Page<TreasureFileEntity> fileEntityPage = this.page(page, QueryWrapperUtils.toSimpleQuery(treasureFile));

        // 5. 数据聚合处理：按 fileId 合并 sheet 数据
        List<TreasureFileEntity> newRecords = groupFileEntities(fileEntityPage.getRecords());

        // 6. 更新分页记录
        fileEntityPage.setRecords(newRecords);

        // 7. 设置总条数（保持不变）
        fileEntityPage.setTotal(page.getTotal());

        return fileEntityPage;
    }
    private List<TreasureFileEntity> groupFileEntities(List<TreasureFileEntity> records) {
        if (CollectionUtil.isEmpty(records)) {
            return Collections.emptyList();
        }

        Map<String, List<TreasureFileEntity>> grouped = records.stream()
                .collect(Collectors.groupingBy(TreasureFileEntity::getId));

        List<TreasureFileEntity> newRecords = new ArrayList<>();

        for (Map.Entry<String, List<TreasureFileEntity>> entry : grouped.entrySet()) {
            List<TreasureFileEntity> entities = entry.getValue();

            if (entities.size() == 1) {
                newRecords.add(entities.getFirst());
            } else {
                TreasureFileEntity parent = new TreasureFileEntity();
                BeanUtil.copyProperties(entities.getFirst(), parent);
                parent.setId(entry.getKey());

                List<TreasureFileEntity> children = entities.stream()
                        .peek(e -> e.setFileName(e.getSheetName()))
                        .toList();

                parent.setChildren(children);
                newRecords.add(parent);
            }
        }

        // 按创建时间倒序排列
        newRecords.sort(Comparator.comparing(TreasureFileEntity::getCreateTime).reversed());
        return newRecords;
    }






    /**
     * 根据路径逻辑恢复文件*
     *
     * @param caseId   专案id
     * @param filePath 路径
     */
    @Override
    public void restoreFile(@Param("caseId") String caseId, String filePath) {
        baseMapper.restoreFile(caseId, filePath);
    }



    @Override
    @SuppressWarnings("unchecked")
    public Boolean deleteFileByFileIds(List<String> ids,String caseId) {
        // 获取当前对象的代理对象
        LambdaQueryWrapper<TreasureFileEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(TreasureFileEntity::getId, ids);
        List<TreasureFileEntity> treasureFileEntities = this.list(wrapper);
        if (!treasureFileEntities.isEmpty()){
            // 删除自己
            removeByIds(ids);
            treasureFileEntities.forEach(treasureFileEntity ->{
                // 删除流水数据
                transactionInfoService.deleteByFileId(treasureFileEntity.getId());
                // 删除文件
                OssStorageFactory.getStorageService().delete(treasureFileEntity.getFilePath());
                // 删除重复数据
                List<DuplicateDto> duplicateDtos = (List<DuplicateDto>) caffeineUtils.get(caseId);
                if (ObjectUtil.isNotEmpty(duplicateDtos)){
                    List<DuplicateDto> repeatVoList = duplicateDtos.parallelStream()
                            .map(dto -> {
                                List<TreasureTransactionEntity> filtered = dto.getTransactionEntities().stream()
                                        .filter(e -> !ids.contains(e.getSourceId()))
                                        .toList();

                                DuplicateDto newDto = new DuplicateDto();
                                newDto.setHashCodeStr(dto.getHashCodeStr());
                                newDto.setTransactionEntities(filtered);
                                return newDto;
                            })
                            .filter(dto -> dto.getTransactionEntities() != null &&
                                    dto.getTransactionEntities().size() > 1
                            )
                            .toList();
                    if (repeatVoList.isEmpty()) {
                        this.changeTreasureFileEntityStatusByCaseId(caseId);
                    }
                    caffeineUtils.put(caseId, repeatVoList);
                }

            });

        }
        return Boolean.TRUE;
    }

    @Override
    public Map<String, Long> countFile(String caseId) {
        // 已提取成功状态码
        Integer extractionSuccess = TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode();
        // 文件重复状态码
        String duplicateFileStatus = TreasureFileStatus1Enum.FILE_DUPLICATE.getCode();
        Integer duplicateStatus = TreasureFileStatusEnum.FILE_DUPLICATE.getCode();

        // 1. 查询上传文件数量：case_id == caseId 的所有不同 fileId 数量
        LambdaQueryWrapper<TreasureFileEntity> uploadWrapper = new LambdaQueryWrapper<>();
        uploadWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .isNotNull(TreasureFileEntity::getCaseId)
                .ne(TreasureFileEntity::getCaseId, "")
                .select(TreasureFileEntity::getId);

        long uploadNum = this.baseMapper.selectCount(uploadWrapper);

        // 2. 查询重复文件数量：fileStatus 或 status 是重复状态
        LambdaQueryWrapper<TreasureFileEntity> repeatWrapper = new LambdaQueryWrapper<>();
        repeatWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .and(wrapper -> wrapper
                        .eq(TreasureFileEntity::getFileStatus, duplicateFileStatus)
                        .or()
                        .eq(TreasureFileEntity::getStatus, duplicateStatus))
                .select(TreasureFileEntity::getId);

        long repeatNum = this.baseMapper.selectCount(repeatWrapper);

        // 3. 查询每个 fileId 分组，用于判断是否全部 sheet 都提取成功
        LambdaQueryWrapper<TreasureFileEntity> extractGroupWrapper = new LambdaQueryWrapper<>();
        extractGroupWrapper.eq(TreasureFileEntity::getCaseId, caseId)
                .ne(TreasureFileEntity::getFileStatus, duplicateFileStatus)
                .groupBy(TreasureFileEntity::getId)
                .select(TreasureFileEntity::getId);

        List<TreasureFileEntity> groupedFiles = this.baseMapper.selectList(extractGroupWrapper);

        long extractNum = 0;
        for (TreasureFileEntity file : groupedFiles) {
            String fileId = file.getId();

            LambdaQueryWrapper<TreasureFileEntity> sheetWrapper = new LambdaQueryWrapper<>();
            sheetWrapper.eq(TreasureFileEntity::getId, fileId)
                    .eq(TreasureFileEntity::getCaseId, caseId);

            List<TreasureFileEntity> sheets = this.baseMapper.selectList(sheetWrapper);

            boolean allExtracted = sheets.stream().allMatch(sheet ->
                    extractionSuccess.equals(sheet.getStatus()) &&
                            !duplicateFileStatus.equals(sheet.getFileStatus())
            );

            if (allExtracted) {
                extractNum++;
            }
        }

        // 4. 返回结果
        Map<String, Long> resultMap = new HashMap<>(8);
        resultMap.put("uploadNum", uploadNum);
        resultMap.put("extractNum", extractNum);
        resultMap.put("repeatNum", repeatNum);
        return resultMap;
    }
    /**
     * 异步提取数据*
     *
     * @param processKey processKey
     * @param treasureFile 文件对象
     */
    @Override
    public RepeatDto asyncGovernData(String processKey, TreasureFileEntity treasureFile) {
        String fileId = treasureFile.getId();
         // 获取数据
        TreasureTransactionDto treasureTransactionDto = getDataList(processKey, treasureFile);
         // 获取文件对象
         if (!ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode())
                 &&!ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())){
             caffeineUtils.put(fileId+CaffeineConstants.FILE_STATUS, 60);
         }
         if (ObjectUtil.isNotNull(treasureTransactionDto)){
             return new RepeatDto(treasureTransactionDto.getCaseId(),treasureTransactionDto.getFileId(),treasureTransactionDto.getInfoList());
         }
         return new RepeatDto();
    }




    /**
     * 同表数据重复判断
     * @param processKey 唯一键
     * @param treasureFile 文件id
     */
    @SneakyThrows
    @SuppressWarnings("unchecked")
    private TreasureTransactionDto getDataList(String processKey, TreasureFileEntity treasureFile){
        String fileId = treasureFile.getId();
        LocalDateTime localDateTime = FilePathUtil.getUniqueLocalDateTime();
        // 计时器
        TimeInterval timer = DateUtil.timer();

        TreasureTransactionDto treasureTransactionDto = new TreasureTransactionDto();
        // 表头
        Map<String, Integer> excelHeadMap;
        // 规则
        Map<String, String> ruleMap;
        // 映射
        Map<String, List<Integer>> reflectMap;
        //1.将表头的中文信息转化为 数据库中的字段信息 excelHeadMap
        try {
            if (ObjectUtil.isNotNull(treasureFile)
                    && ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                    && ObjectUtil.notEqual(treasureFile.getTransformStatus(), TreasureFileTransformStatusEnum.FILE_TRANSITION_FAILED.getCode())
            ) {
                // 获取文件输入流
                InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                //excelHeadMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
                //caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
                excelHeadMap = (Map<String, Integer>)caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
                //当执行了自动匹配规则时将excelHeadMap更改
                Map<String,String> transformMap = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);
//                if (ObjectUtil.isNotNull(caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId)) && excelHeadMap != null){
//                    for (String str : excelHeadMap.keySet()) {
//                        if (transformMap.containsKey(str)){
//                            for (String s : transformMap.keySet()) {
//                                if (StrUtil.equals(str,s)){
//                                    Integer index = excelHeadMap.get(str);
//                                    excelHeadMap.remove(str);
//                                    excelHeadMap.put(transformMap.get(str),index);
//                                }
//                            }
//                        }
//                    }
//                }

                if (transformMap != null && !transformMap.isEmpty() && excelHeadMap != null) {
                    List<String> keysToUpdate = new ArrayList<>();
                    for (String key : excelHeadMap.keySet()) {
                        if (transformMap.containsKey(key)) {
                            keysToUpdate.add(key);
                        }
                    }

                    for (String oldKey : keysToUpdate) {
                        Integer index = excelHeadMap.remove(oldKey);
                        String newKey = transformMap.get(oldKey);
                        if (newKey != null) {
                            excelHeadMap.put(newKey, index);
                        }
                    }
                }
                //2.读取数据
                // 获取转化规则
                TreasureRuleTransformEntity treasureTransform = treasureRuleTransformService.getById(treasureFile.getTransformId());
                if (ObjectUtil.isNotNull(treasureTransform) && StrUtil.isNotBlank(treasureTransform.getRule())) {
                      ruleMap = treasureTransform.getRuleDict();
                    if (CollUtil.isNotEmpty(ruleMap)) {
                        //AsyncRunProcessUtils.setProcess(processKey, TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + TreasureTransformRuleConstants.PROCESS_START) / fileLen, "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】进行数据读取");
                        // 获取一一对应的映射关系
                        reflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadMap);
                        //  需要重新获取文件流，不然会报错
                        inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                        try {
                            //                                获取该文件所属专案id
                            String caseId = treasureFile.getCaseId();
                            treasureTransactionDto.setCaseId(caseId);
                            treasureTransactionDto.setFileId(fileId);
                            // 获取数据集
                            List<TreasureTransactionEntity> transactionEntities = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple(inputStream, treasureFile, reflectMap, excelHeadMap);

                            // 补全字段
                            transactionEntities.forEach(item -> {
                                item.setSourceId(fileId);
                                item.setCaseId(caseId);
                                //item.setStatementAttributes(treasureRuleFilterService.getStatementAttributes(item, attributeRuleList));
                            });
                            // 补全名称无效数据
                            transactionEntities = treasureAccountService.handleCompleteInvalidNameDataByZzh(null, transactionEntities);
                            // 处理数据，把其中的流水属性【其它】根据条件转为【工资】
                            //transactionEntities = transactionInfoService.handleOtherDataToSalaryDataByZzh(treasureFile.getCaseId(), transactionEntities);

                            if (ObjectUtil.isNull(transactionEntities)){
                                treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
                                treasureFile.setRemarks("文件内容为空");
                                baseMapper.updateById(treasureFile);
                            }

                            //利用雪花算法生成id并将创建时间创建出来
                            transactionEntities.forEach(treasureTransactionEntity ->{
                                        treasureTransactionEntity.setCreateTime1(localDateTime).setId(snowflakeGenerator.next().toString());
                                        treasureTransactionEntity.setCodeStr(treasureTransactionEntity.getHashHf()+"_"+treasureTransactionEntity.getHashMix());
                                        // 填充姓名组 A  蔡陪凯 李翀 B  李翀 蔡陪凯  A.a = B.a or A.A = B.A or A.A = B.a or  A.a = B.A
                                        treasureTransactionEntity.buildGroupName();
                                        // ⚠️新增 添加ac自动机对数据进行匹配 todo
                                        if(dynamicKeywordMatcher.containsAnyKeyword(treasureTransactionEntity.getTradingCounterpartyName())){
                                            // 如果规则多了要判断可以改成在set方法中先获取这个值在修改这个值
                                            treasureTransactionEntity.setRuleCodeStr("1");
                                        }

                                    }
                            );
                            //将每个表格的时间插入到 caffeine 中
                            repeatListener.setFileTime(fileId,localDateTime);
                            // 将每一个表格的银行流水数据放在一起
                            treasureTransactionDto.setInfoList(transactionEntities);

                        } catch (Exception e) {
                            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                            treasureFile.setRemarks("数据格式出现异常，请检查该文件是否正确！");
                            System.out.printf("文件%s，数据提取失败，异常信息%s%n", treasureFile, e.getMessage());
                            //AsyncRunProcessUtils.setProcess(processKey, (TreasureTransformRuleConstants.BEFORE_COMPLETE_NAME_PROCESS_RATE * (fileIndex + 1) / fileLen), "对第" + (fileIndex + 1) + "个文件【" + treasureFile.getFileName() + "】提取失败");
                            baseMapper.updateById(treasureFile);
                        }
                    }
                }
            }


            //getObject(processKey, timer, successNum, dataSumNum, dataInsertNum, fileLen, caseId);
        } catch (Exception e) {
            long sumCostTime = timer.interval();
            AsyncRunProcessUtils.setProcess(processKey, e.getMessage(), 1, sumCostTime);
            // 使用 printf
            e.printStackTrace();
            System.out.printf("数据提取异常", e.getMessage());
        }
        return treasureTransactionDto;
    }









//    public void extractData2(TreasureFileEntity treasureFile)  {
//
//        Map<String, Integer> excelHeadMap = new HashMap<>(64);
//        String fileId = treasureFile.getId();
//        // 1.读取表头数据
//            // 只有未处理的文件数据才可以提取
//            if (
//                    ObjectUtil.isNotNull(treasureFile)
//                    && ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
//                    && StrUtil.isNotBlank(treasureFile.getFilePath())
//            ) {
//                // 获取文件输入流  InputStream 是单项流（只能使用一次）
//                try(InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath()))
//                 {
//                    // 获取要提取表格的表头信息
//                    excelHeadMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
//                    if (ObjectUtil.isNotNull(excelHeadMap)){
//                        caffeineUtils.put(CaffeineConstants.TABLE_HEAD + fileId , excelHeadMap);
//                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.FIFTEEN);
//                    }
//                } catch (Exception e) {
//                    caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS,ProgressConstants.HUNDRED);
//                    treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
//                    treasureFile.setRemarks("提取失败1");
//                    baseMapper.updateById(treasureFile);
//                    e.printStackTrace();
//                }
//            }
//
//
//            // 2.获取所有的转换规则 todo需要提取
//            List<TreasureRuleTransformEntity> transformList = treasureRuleTransformService.list(Wrappers.<TreasureRuleTransformEntity>lambdaQuery()
//                    .eq(TreasureRuleTransformEntity::getDelFlag, CommonConstants.FLAG_NO)
//                    .orderByAsc(TreasureRuleTransformEntity::getSort)
//            );
//            // 获取transformList中的ruleDict
//            List<Map<String,String>> ruleDictionaries = transformList.stream().map(TreasureRuleTransformEntity::getRuleDict).toList();
//
//            // 转换规则匹配
//            if (CollUtil.isNotEmpty(excelHeadMap)){
//                boolean isMate=true;
//                String transformId = "";
//                for (TreasureRuleTransformEntity treasureTransform : transformList) {
//                    // 主要规则匹配
//                    Map<String, String> ruleDict = treasureTransform.getRuleDict();
//                    isMate = true;
//                    if (CollUtil.isNotEmpty(ruleDict)) {
//                        // 校验是否完全匹配
//                        for (String dictKey : ruleDict.keySet()) {
//                            String dictValue = ruleDict.get(dictKey);
//                            String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
//                            //只有当表头中包含了规则中的全部字段才算转换成功
//                            for (String dictTmp : dictList) {
//                                if (StrUtil.isNotBlank(dictTmp) && !excelHeadMap.containsKey(dictTmp)) {
//                                    isMate = false;
//                                    break;
//                                }
//                            }
//                            if (!isMate) {
//                                break;
//                            }
//                        }
//                        // 完全匹配 记录规则id
//                        if (isMate) {
//                            transformId = treasureTransform.getId();
//                            break;
//                        }
//                    }
//                }
//                if (isMate) {
//                    // 如果有匹配的规则 更新文件状态
//                    treasureFile.setTransformId(transformId);
//                    treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode());
//                    treasureFile.setRemarks("提取中");
//                    updateById(treasureFile);
//                    caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, 30);
//                } else {
//                    // 固定规则不匹配
//                    boolean success;
//                    try {
//                        //success表示找到了匹配规则
//                        success = filterManager.executeFilters(treasureFile);
//                    } catch (Exception e) {
//                        success=true;
//                        e.printStackTrace();
//                    }
//                    if (success) {
//                        treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
//                        treasureFile.setRemarks("表头匹配失败，请检查该文件是否正确！");
//                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
//                        updateById(treasureFile);
//                    } else{
//                            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
//                            treasureFile.setRemarks("提取成功");
//                    }
//                }
//            } else {
//                treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
//                treasureFile.setRemarks("未获取到表头,请检查该文件是否正确！");
//                caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
//                updateById(treasureFile);
//            }
//
//        //开启自动匹配模式
//        if (ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())){
//            String tryTransformId= null;
//            if (excelHeadMap != null) {
//                tryTransformId = getMatch(new ArrayList<>(excelHeadMap.keySet()));
//            }
//            Map<String,String> matchMap=new HashMap<>();
//            //最多能支持两个字段自动匹配
//            int count=2;
//            //获取id规则
//            TreasureRuleTransformEntity transformEntity = treasureRuleTransformService.getById(tryTransformId);
//            Map<String, String> ruleDict = transformEntity.getRuleDict();
//            if (CollUtil.isNotEmpty(ruleDict)) {
//                // 校验是否完全匹配
//                for (String dictKey : ruleDict.keySet()) {
//                    String dictValue = ruleDict.get(dictKey);
//                    String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
//                    //只有当表头中包含了规则中的全部字段才算转换成功
//                    for (String dictTmp : dictList) {
//                        if (excelHeadMap != null && StrUtil.isNotBlank(dictTmp) && !excelHeadMap.containsKey(dictTmp)) {
//                            //获取ruleDicts
//                            List<String> keys = ruleDictionaries.stream().map(item -> item.get(dictKey)).distinct().collect(Collectors.toList());
//                            if (CollUtil.isNotEmpty(keys)) {
//                                for (String key : keys) {
//                                    if (ObjectUtil.isNotNull(key) && excelHeadMap.containsKey(key)) {
//                                        matchMap.put(key, dictTmp);
//                                        count--;
//                                        break;
//                                    }
//                                }
//                            }
//                        }
//                    }
//                    if (count < 0){
//                        break;
//                    }
//                }
//                if (count >= 0){
//                    treasureFile.setTransformId(tryTransformId);
//                    // 缓存转化规则
//                    caffeineUtils.put(CaffeineConstants.TRANSFORM+fileId,matchMap);
//                    caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
//                    updateById(treasureFile);
//                }
//            }
//
//        }
//    }

    @Override
    public void extractData(TreasureFileEntity treasureFile) {
        if (treasureFile == null || !TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode().equals(treasureFile.getStatus())) {
            log.warn("文件状态不合法，跳过提取: {}", treasureFile);
            return;
        }

        String fileId = treasureFile.getId();
        String filePath = treasureFile.getFilePath();

        if (StrUtil.isBlank(filePath)) {
            log.warn("文件路径为空，无法提取数据: {}", fileId);
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 1. 读取 Excel 表头
        Map<String, Integer> excelHeadMap = readExcelHeadMap(treasureFile);
        if (excelHeadMap == null) {
            log.error("读取表头失败，文件ID: {}", fileId);
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 2. 获取转换规则列表
        List<TreasureRuleTransformEntity> transformList = getTransformRules();
        if (CollUtil.isEmpty(transformList)) {
            log.warn("未找到可用转换规则");
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "未找到可用转换规则");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 3. 匹配固定转换规则
        TreasureRuleTransformEntity matchedRule = matchTransformRule(excelHeadMap, transformList);
        if (matchedRule != null) {
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_ING, "提取中");
            treasureFile.setTransformId(matchedRule.getId());
            updateById(treasureFile);
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
            return;
        }

        // 4. 执行动态规则过滤器
        boolean success = executeDynamicFilters(treasureFile);
        if (success) {
            updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_EXTRACTION_FAILED, "表头匹配失败，请检查该文件是否正确！");
            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            return;
        }

        // 5. 自动匹配模式
        autoMatchTransformRule(treasureFile, excelHeadMap, transformList);
    }

    /**
     * 读取Excel文件表头并建立字段映射
     *
     * @param treasureFile 文件实体对象，包含文件路径和状态信息
     * @return Map<String, Integer> 返回表头字段与列索引的映射关系，如果读取失败返回null
     * <p>
     * 该方法从OSS存储下载Excel文件，读取其表头信息并建立字段映射
     * 成功时将表头信息和文件状态存入缓存，并返回字段映射关系
     * 失败时记录错误日志，更新文件状态并返回null
     */
    private Map<String, Integer> readExcelHeadMap(TreasureFileEntity treasureFile) {
        try (InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())) {
            Map<String, Integer> headMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
            if (headMap != null) {
                // 成功读取表头后，将表头信息和文件状态存入缓存
                caffeineUtils.put(CaffeineConstants.TABLE_HEAD + treasureFile.getId(), headMap);
                caffeineUtils.put(treasureFile.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.FIFTEEN);
            }
            return headMap;
        } catch (Exception e) {
            // 读取表头失败，记录错误日志并更新文件状态
            log.error("读取Excel表头失败，文件ID: {}", treasureFile.getId(), e);
            caffeineUtils.put(treasureFile.getId() + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
            treasureFile.setRemarks("提取失败1");
            baseMapper.updateById(treasureFile);
            return null;
        }
    }

    /**
     * 统一更新 TreasureFileEntity 的状态和备注信息
     *
     * @param treasureFile 文件实体
     * @param statusEnum   目标状态枚举
     * @param remark       备注信息
     */
    private void updateTreasureFileStatus(TreasureFileEntity treasureFile,
                                          TreasureFileStatusEnum statusEnum,
                                          String remark) {
        treasureFile.setStatus(statusEnum.getCode());
        treasureFile.setRemarks(remark);
        baseMapper.updateById(treasureFile);
        log.info("文件状态更新成功: fileId={}, status={}, remark={}",
                treasureFile.getId(), statusEnum.getLabel(), remark);
    }

    private List<TreasureRuleTransformEntity> getTransformRules() {
        return treasureRuleTransformService.list(Wrappers.<TreasureRuleTransformEntity>lambdaQuery()
                .eq(TreasureRuleTransformEntity::getDelFlag, CommonConstants.FLAG_NO)
                .orderByAsc(TreasureRuleTransformEntity::getSort));
    }

    /**
     * 匹配适用的转换规则
     *
     * @param excelHeadMap      Excel表头字段与列索引的映射关系
     * @param transformList     可用的转换规则列表
     * @return TreasureRuleTransformEntity 返回匹配到的转换规则实体，如果没有匹配的规则返回null
     * <p>
     * 该方法遍历转换规则列表，检查每个规则的字段是否全部存在于Excel表头中
     * 如果所有字段都存在，则认为该规则匹配，返回这个规则
     */
    private TreasureRuleTransformEntity matchTransformRule(Map<String, Integer> excelHeadMap,
                                                           List<TreasureRuleTransformEntity> transformList) {
        for (TreasureRuleTransformEntity rule : transformList) {
            Map<String, String> ruleDict = rule.getRuleDict();
            if (CollUtil.isEmpty(ruleDict)) continue;

            // 检查规则中的所有字段是否都存在于Excel表头中
            boolean isMatch = ruleDict.values().stream()
                    .flatMap(value -> Arrays.stream(value.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR)))
                    .allMatch(excelHeadMap::containsKey);

            if (isMatch) {
                return rule;
            }
        }
        return null;
    }


    /**
     * 执行动态过滤器处理
     *
     * @param treasureFile 文件实体对象，包含需要处理的文件信息
     * @return boolean 返回过滤器执行结果，如果执行出错返回true表示需要继续处理
     * <p>
     * 该方法通过filterManager执行动态过滤器链，对文件进行处理
     * 如果执行过程中出现异常，会记录错误日志并返回true
     */
    private boolean executeDynamicFilters(TreasureFileEntity treasureFile) {
        try {
            return filterManager.executeFilters(treasureFile);
        } catch (Exception e) {
            log.error("执行动态过滤器出错", e);
            return true;
        }
    }

    /**
     * 自动匹配转换规则并建立字段映射关系
     *
     * @param treasureFile      文件实体对象，包含文件基本信息和转换状态
     * @param excelHeadMap      Excel表头字段与列索引的映射关系
     * @param transformList     可用的转换规则列表
     * <p>
     * 该方法通过分析Excel表头字段与转换规则的匹配关系，建立字段映射关系
     * 并将匹配结果存储到缓存中，同时更新文件的转换状态
     */
    private void autoMatchTransformRule(TreasureFileEntity treasureFile,
                                        Map<String, Integer> excelHeadMap,
                                        List<TreasureRuleTransformEntity> transformList) {
        String fileId = treasureFile.getId();
        String tryTransformId = getMatch(new ArrayList<>(excelHeadMap.keySet()));
        TreasureRuleTransformEntity transformEntity = treasureRuleTransformService.getById(tryTransformId);

        if (transformEntity == null) {
            log.warn("未找到自动匹配的规则");
            return;
        }

        Map<String, String> ruleDict = transformEntity.getRuleDict();
        Map<String, String> matchMap = new HashMap<>();
        int count = 2;

        if (CollUtil.isNotEmpty(ruleDict)) {
            // 遍历规则字典，建立字段匹配关系
            for (String dictKey : ruleDict.keySet()) {
                String dictValue = ruleDict.get(dictKey);
                String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);

                // 尝试匹配Excel表头字段
                for (String dictTmp : dictList) {
                    if (!excelHeadMap.containsKey(dictTmp)) {
                        List<String> keys = transformList.stream()
                                .map(TreasureRuleTransformEntity::getRuleDict)
                                .map(map -> map.get(dictKey))
                                .filter(Objects::nonNull)
                                .distinct()
                                .toList();

                        // 找到匹配的字段并建立映射
                        for (String key : keys) {
                            if (excelHeadMap.containsKey(key)) {
                                matchMap.put(key, dictTmp);
                                count--;
                                break;
                            }
                        }
                    }
                    if (count <= 0) break;
                }
            }

            // 如果匹配成功，更新文件转换状态和缓存信息
            if (count >= 0) {
                treasureFile.setTransformId(tryTransformId);
                caffeineUtils.put(CaffeineConstants.TRANSFORM + fileId, matchMap);
                caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.THIRTY);
                updateById(treasureFile);
            }
        }
    }


    /**
     * 选中合并
     * @param ids
     */

    @Override
    @SuppressWarnings("unchecked")
    public Boolean merge(String caseId,List<String> ids,String fileId,List<String> hashCodeStr) {
        // 1.删除缓存中的数据
        List<DuplicateDto> duplicateDtos = (List<DuplicateDto>) caffeineUtils.get(caseId);
        // 1.1 排除hashCodeStr
        if(!hashCodeStr.isEmpty()){
            duplicateDtos = duplicateDtos.parallelStream()
                    .filter(dto -> dto.getTransactionEntities() != null &&
                            !hashCodeStr.contains(dto.getHashCodeStr())
                    ).toList();
        }
        // 1.2 删除ids对应的组
        if(!ids.isEmpty()){
            // 将id不在这个里面的组保留
            duplicateDtos= duplicateDtos.parallelStream()
                    .filter(dto -> {
                        List<TreasureTransactionEntity> entities = dto.getTransactionEntities();
                        return entities != null &&
                                entities.stream().noneMatch(e -> ids.contains(e.getId())
                                );
                    })
                    .toList();
        }
        if (duplicateDtos.isEmpty()) {
            //this.changeTreasureFileEntityStatus(fileId);
            this.changeTreasureFileEntityStatusByCaseId(caseId);
        }else{
            caffeineUtils.put(caseId, duplicateDtos);
        }
        // 2.删除数据库中的数据
        return transactionInfoService.removeByIds(ids);
    }





    /**
     * 全部保留
     * @param fileId 文件id
     */
    @Override
    @SuppressWarnings("unchecked")
    public Boolean allKeepNew(String fileId,String caseId) {
        List<DuplicateDto> duplicateDtos = (List<DuplicateDto>) caffeineUtils.get(caseId);
        // 把不包含这个文件id的数据全部保留
        List<DuplicateDto> repeatVoList = duplicateDtos.parallelStream()
                .filter(dto -> {
                    List<TreasureTransactionEntity> entities = dto.getTransactionEntities();
                    return entities != null &&
                            entities.stream().noneMatch(e -> fileId.equals(e.getSourceId()));
                })
                .toList();

        if (repeatVoList.isEmpty()) {
            this.changeTreasureFileEntityStatusByCaseId(caseId);
        }
        caffeineUtils.put(caseId, repeatVoList);
        //将文件对应的status和remarks
        if (repeatVoList.isEmpty()){
            return this.changeTreasureFileEntityStatusByCaseId(caseId);
        }else {
            return this.changeTreasureFileEntityStatus(fileId);
        }
    }

    /**
     * 保留第一个条
     * @param fileId 文件id
     */

    @Override
    @SuppressWarnings("unchecked")
    public Boolean allMerge(String fileId,String caseId) {
            // 1. 获取缓存数据（带空值处理）
            List<DuplicateDto> duplicateDtos = Optional.ofNullable((List<DuplicateDto>) caffeineUtils.get(caseId))
                    .orElse(Collections.emptyList());

            // 2. 分类处理：分为包含 fileId 和 不包含 fileId 的 DTO
            Map<Boolean, List<DuplicateDto>> partitioned = duplicateDtos.parallelStream()
                    .filter(dto -> dto.getTransactionEntities() != null)
                    .collect(Collectors.partitioningBy(dto ->
                            dto.getTransactionEntities().stream()
                                    .anyMatch(e -> fileId.equals(e.getSourceId()))
                    ));

            List<DuplicateDto> repeatVoList = partitioned.get(true);  // 包含 fileId 的 DTO
            List<DuplicateDto> repeatVoList2 = partitioned.get(false); // 不包含 fileId 的 DTO

            // 3. 提取要删除的 ID（每组中除第一个外的所有记录）
            List<String> ids = new ArrayList<>();
            if (!repeatVoList.isEmpty()) {
                ids = repeatVoList.parallelStream()
                        .flatMap(dto -> dto.getTransactionEntities().stream().skip(1))
                        .map(TreasureTransactionEntity::getId)
                        .distinct()
                        .collect(Collectors.toList());

                try {
                    treasureTransactionMapper.deleteBatchIds(ids);
                } catch (Exception e) {
                    log.error("删除数据库记录失败", e);
                    return Boolean.FALSE ;
                }
            }

            // 4. 如果已无重复数据，清理缓存并返回
            if (repeatVoList2.isEmpty()) {
                caffeineUtils.delete(caseId);
                return this.changeTreasureFileEntityStatusByCaseId(caseId);
            }

            // 5. 否则更新缓存
            caffeineUtils.put(caseId, repeatVoList2);
            return this.changeTreasureFileEntityStatus(fileId);

    }


    /**
     * 获取与当前表头匹配度最高的规则
     * @param excelHead 表头
     * @return 匹配度最高的规则id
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
            for (int i = 0; i < numberOfSheets; i++) {
                TreasureFileEntity treasureFileEntity = new TreasureFileEntity();
                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
                treasureFileEntity.setSheetNum(i);
                treasureFileEntity.setSheetName(workbook.getSheetName(i));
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

    public Boolean changeTreasureFileEntityStatus(String fileId){
        //将文件对应的status和remarks
        TreasureFileEntity treasureFile = getById(fileId);
        treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
        if (StrUtil.equals(treasureFile.getFileStatus(),TreasureFileStatus1Enum.NORMAl.getCode())&&ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())){
            treasureFile.setRemarks("提取成功");
        }
        return updateById(treasureFile);
    }
    public Boolean changeTreasureFileEntityStatusByCaseId(String caseId){
        //将文件对应的status和remarks
        LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
                .eq(TreasureFileEntity::getCaseId, caseId)
                .set(TreasureFileEntity::getFileStatus, TreasureFileStatus1Enum.NORMAl.getCode())
                .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode())
                .set(TreasureFileEntity::getRemarks, "提取成功");
        return update(updateWrapper);
    }

    @Override
    public Map<String, Object> batchAdd(List<TreasureFileEntity> fileList) {
        String caseId = fileList.getFirst().getCaseId();
        //先清楚数据重复缓存
        caffeineUtils.delete(caseId);
        // 1.恢复文件为正常状态 (上传时给文件数据设置了禁用状态（逻辑删除）)
        fileList.forEach(treasureFile-> this.restoreFile(treasureFile.getCaseId(),treasureFile.getUrl()) );
        // 2.文件数据入库
        //批量获取fileList的id
//        List<String> ids = fileList.stream().map(TreasureFileEntity::getId).toList();
//        if (CollectionUtil.isEmpty(ids)) {
//            return null;
//        }



        String uuid = IdUtil.simpleUUID();
        // 一个文件开启一个 线程进行 处理
        List<CompletableFuture<Void>> completableFutures = new ArrayList<>();

        for (TreasureFileEntity treasureFileEntity : fileList) {
            String fileId = treasureFileEntity.getId();
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                        // todo 提取成固定方法（TreasureFileEntity）
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.TEN);
                        this.extractData(treasureFileEntity);
                    }, executor)
                    .thenApplyAsync(res -> {
                        // 补 全数据（异步）
                        return this.asyncGovernData(uuid, treasureFileEntity);
                    }, executor)
                    .thenCompose(repeatListener::handleEvent)
                    .exceptionally(ex -> {
                        ex.printStackTrace();
                        System.out.println(Thread.currentThread().getName());
                        System.out.println(ex.getMessage());
                        log.error("文件处理异常，fileId: {}", fileId, ex);
                        // 修改文件状态为提取失败
                        LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
                                .in(TreasureFileEntity::getId, fileId)
                                .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                                .set(TreasureFileEntity::getRemarks, "提取失败3");
                        this.update(updateWrapper);
                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED); // 标记失败
                        return null;
                    });
            completableFutures.add(future);
        }
//
//        for (String fileId : ids) {
//            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
//                        // todo 提取成固定方法（TreasureFileEntity）
//                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.TEN);
//                        this.extractData(fileId);
//                    }, executor)
//                    .thenApplyAsync(res -> {
//                        // 补 全数据（异步）
//                        return this.asyncGovernData(uuid, fileId);
//                    }, executor)
//                    .thenCompose(repeatListener::handleEvent)
//                    .exceptionally(ex -> {
//                        ex.printStackTrace();
//                        System.out.println(Thread.currentThread().getName());
//                        System.out.println("???????????????????????????????????????????????????");
//                        System.out.println(ex.getMessage());
//                        log.error("文件处理异常，fileId: {}", fileId, ex);
//                        // 修改文件状态为提取失败
//                        LambdaUpdateWrapper<TreasureFileEntity> updateWrapper = new LambdaUpdateWrapper<TreasureFileEntity>()
//                                .in(TreasureFileEntity::getId, fileId)
//                                .set(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
//                                .set(TreasureFileEntity::getRemarks, "提取失败3");
//                        this.update(updateWrapper);
//                        caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED); // 标记失败
//                        return null;
//                    });
//            completableFutures.add(future);
//        }
        // 等待所有任务完成并执行后续处理
        CompletableFuture.allOf(completableFutures.toArray(new CompletableFuture[0]))
                .thenRunAsync(()->repeatListener.duplicateWithSql2(caseId))
                .thenRunAsync(()->repeatListener.postProcessing(caseId))
                .exceptionally(ex -> {
                    log.error("所有任务完成后的处理出现异常", ex);
                    return null;
                });

        return new HashMap<>();
    }

    @Override
    public Map<String, TreasureFileEntity> queryFileProgress(String caseId) {
        if (StrUtil.isBlank(caseId)){
            return new HashMap<>();
        }
        // 1.查询当前 case 的文件列表
        List<TreasureFileEntity> list = this.list(
                new LambdaQueryWrapper<TreasureFileEntity>()
                        .eq(TreasureFileEntity::getCaseId, caseId)
                        .select(TreasureFileEntity::getId, TreasureFileEntity::getStatus, TreasureFileEntity::getFileStatus, TreasureFileEntity::getRemarks)
        );
        // 转化为map
        Map<String,TreasureFileEntity> map = list.stream().collect(Collectors.toMap(TreasureFileEntity::getId,
                i -> i.setProgress(
                        ObjectUtil.isNull(caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS))? ProgressConstants.HUNDRED: (Integer) caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS)
                ))
        );
        return map;
    }

    @Override
    public Boolean clearByCaseId(String caseId) {
        LambdaQueryWrapper<TreasureFileEntity>  wrappers = new LambdaQueryWrapper<TreasureFileEntity>().eq(TreasureFileEntity::getCaseId,caseId);

        // 查询所有的 文件路径
        List<String> filePaths = this.list(wrappers).stream().map(TreasureFileEntity::getUrl).toList();
        filePaths.forEach(filePath -> {
            OssStorageFactory.getStorageService().delete(filePath);
        });
        remove(wrappers);
        return transactionInfoService.deleteTransactionByCaseId(caseId);
    }


//    @SuppressWarnings("unchecked")
//    private String buildRemarkMessage(String fileId) {
//        StringBuilder remark = new StringBuilder("提取成功");
//        Map<String, String> transformMap = caffeineUtils.get(CaffeineConstants.TRANSFORM + fileId, Map.class);
//        if (transformMap != null && !transformMap.isEmpty()) {
//            for (Map.Entry<String, String> entry : transformMap.entrySet()) {
//                remark.append(";表中的").append(entry.getKey()).append("改成").append(entry.getValue());
//            }
//        }
//
//        return remark.toString();
//    }

}
