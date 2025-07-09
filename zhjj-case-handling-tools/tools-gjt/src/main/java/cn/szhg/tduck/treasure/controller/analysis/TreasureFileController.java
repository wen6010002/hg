package cn.szhg.tduck.treasure.controller.analysis;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.BaseEntity;
import cn.szhg.tduck.common.util.*;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.ProgressConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.dto.DuplicateDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.vo.ExcelHeadVo;
import cn.szhg.tduck.treasure.vo.ModelVo;
import cn.szhg.tduck.treasure.vo.PageVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


/**
 * 数据宝典文件
 *
 * @author tduck
 * @since 2023-10-17 10:56:24
 */
@Tag(name = "关纪通-文件管理模块")
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/treasure/file")
public class TreasureFileController {

    private final TreasureFileService treasureFileService;

    private final TreasureTransactionService transactionInfoService;

    private final CaffeineUtils caffeineUtils;

    private final TreasureRuleTransformService treasureRuleTransformService;


    /**
     * 查询数据宝典文件列表  (需要caseId)
     */
    @Operation(summary = "查询数据宝典文件列表  (需要caseId)")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureFileEntity> page,TreasureFileEntity treasureFile) {
        return Result.success(treasureFileService.pageTreasureFileEntity(page, treasureFile));
    }


    /**
     * 统计文件的已上传数量，已提取数量，已转换完成数量 (需要caseId)
     */
    @Operation(summary = "统计文件的已上传数量，已提取数量，已转换完成数量  (需要caseId)")
    @GetMapping("/statistics/{caseId}")
    public Result<?> statistics(@PathVariable("caseId") String caseId) {
        return Result.success(treasureFileService.countFile(caseId));
    }



    /**
     * 删除数据宝典文件
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete")
    public Result<Boolean> delete( @RequestParam("ids") List<String> ids,@RequestParam("caseId") String caseId) {
        return Result.success(treasureFileService.deleteFileByFileIds(ids,caseId));
    }


    /**
     * 【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)
     */
    @Operation(summary = "【物理重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)")
    @GetMapping("/clear/delete/{caseId}")
    public Result<?> clearDelete(@PathVariable("caseId") String caseId) {
        LambdaQueryWrapper<TreasureFileEntity>  wrappers = new LambdaQueryWrapper<TreasureFileEntity>().eq(TreasureFileEntity::getCaseId,caseId);
        treasureFileService.remove(wrappers);
        return Result.success(transactionInfoService.deleteTransactionByCaseId(caseId));
    }



    /**
     * 查询文件提取进度
     */
    @Operation(summary = "查询文件提取进度")
    @GetMapping("/progress/{caseId}")
    public Result<?> progress(@PathVariable("caseId") String caseId) {
        List<TreasureFileEntity> list = treasureFileService.list(
                new LambdaQueryWrapper<TreasureFileEntity>()
                        .eq(StrUtil.isNotBlank(caseId), TreasureFileEntity::getCaseId, caseId)
                        .select(TreasureFileEntity::getId, TreasureFileEntity::getStatus, TreasureFileEntity::getFileStatus,TreasureFileEntity::getRemarks));
        List<String> ids = list.stream().map(BaseEntity::getId).toList();
        List<String> fileIds = treasureFileService.list().stream().map(TreasureFileEntity::getFileId).distinct().filter(i->!ids.contains(i)).collect(Collectors.toList());
        Map<Object,Object> map = list.stream().collect(Collectors.toMap(BaseEntity::getId,
                i -> i.setProgress(
                        ObjectUtil.isNull(caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS))?
                                ProgressConstants.HUNDRED: (Integer) caffeineUtils.get(i.getId()+CaffeineConstants.FILE_STATUS)
                ))
        );
        //将fileIds加入map中,并且fileId中不能为空
        if (ObjectUtil.isNotNull(fileIds)){
            fileIds.forEach(i->map.put(i,new TreasureFileEntity().setProgress(ProgressConstants.HUNDRED)));
        }
        return Result.success(map);
    }


    /**
     * 上传文件
     *
     * @param file 文件
     * @return url
     */
    @Operation(summary = "上传文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.OTHER)
    @PostMapping("/upload")
    public Result<?> commonUpload(@RequestParam("file") MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            //上传整个文件实体类
            return Result.success(treasureFileService.getUploadTreasureInfo(file));
        }
        return Result.failed("上传文件异常，请联系管理员");
    }


    /**
     * 在确定功能上实现一键上传，数据提取和治理
     *
     * @param fileList 文件列表
     * @return url
     */
    @Operation(summary = "数据批量上传")
    @PostMapping("/batch/add")
    public Result<?> batchAdd(@Validated(AddGroup.class) @RequestBody List<TreasureFileEntity> fileList)  {
        if( !(!fileList.isEmpty() && StrUtil.isNotBlank(fileList.getFirst().getCaseId()))) {
            return Result.failed("需要携带专案id");
        }
        return Result.success(treasureFileService.batchAdd(fileList));
    }



    /**
     * 获取数据重复文件
     */
    @Operation(summary = "获取数据重复文件")
    @GetMapping("/getRepeat")
    public Result<?> getRepeat(Page<TreasureFileEntity> page, TreasureFileEntity treasureFile) {
        PageUtils.setPageOrderByParams(page, treasureFile.getParams());
        treasureFile.setCreateBy(SecurityUtils.getUserId());

        // 构建查询条件
        LambdaQueryWrapper<TreasureFileEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StrUtil.isNotBlank(treasureFile.getFileName()), TreasureFileEntity::getFileName, treasureFile.getFileName());
        queryWrapper.eq(StrUtil.isNotBlank(treasureFile.getStatus()), TreasureFileEntity::getStatus, treasureFile.getStatus());
        queryWrapper.eq(StrUtil.isNotBlank(treasureFile.getFileStatus()), TreasureFileEntity::getFileStatus, treasureFile.getFileStatus());

        // 只查询重复文件（status 或 fileStatus 为 FILE_DUPLICATE）
        queryWrapper.and(wrapper -> wrapper
                .eq(TreasureFileEntity::getStatus, TreasureFileStatusEnum.FILE_DUPLICATE.getCode())
                .or()
                .eq(TreasureFileEntity::getFileStatus, TreasureFileStatus1Enum.FILE_DUPLICATE.getCode())
        );

        // 查询当前页数据（数据库分页）
        Page<TreasureFileEntity> filePage = treasureFileService.page(page, queryWrapper);

        // 聚合相同 fileId 的数据，构建父子结构
        Map<String, List<TreasureFileEntity>> groupedMap = filePage.getRecords().stream()
                .collect(Collectors.groupingBy(TreasureFileEntity::getFileId));

        List<TreasureFileEntity> newRecords = new ArrayList<>();

        for (Map.Entry<String, List<TreasureFileEntity>> entry : groupedMap.entrySet()) {
            List<TreasureFileEntity> entities = entry.getValue();
            if (!entities.isEmpty()) {
                TreasureFileEntity parent = new TreasureFileEntity();
                BeanUtil.copyProperties(entities.get(0), parent);
                parent.setId(entry.getKey());

                List<TreasureFileEntity> children = entities.stream()
                        .peek(e -> e.setFileName(e.getSheetName()))
                        .toList();

                parent.setChildren(children);
                newRecords.add(parent);
            }
        }

        // 返回分页结果
        PageVo<TreasureFileEntity> pageVo = new PageVo<>((int) filePage.getTotal(), newRecords);
        return Result.success(pageVo);
    }





    /**
     * 获取异表数据重复
     */
    @Operation(summary = "获取数据重复")
    @GetMapping("/contrast")
    public Result<?> duplicate(@RequestParam("fileId") String fileId,
                               @RequestParam("caseId") String caseId,
                               @RequestParam("size") Integer size,
                               @RequestParam("current") Integer current,
                               TreasureTransactionEntity treasureTransaction) {

        List<DuplicateDto> duplicateDtos = getDuplicateDtosFromCache(caseId);
        if (duplicateDtos == null) {
            return Result.success("数据重复已经合并无需再操作");
        }

        List<DuplicateDto> repeatVoList = filterByFileId(duplicateDtos, fileId);

        if (repeatVoList.isEmpty()) {
            treasureFileService.changeTreasureFileEntityStatus(fileId);
            return Result.success("当前数据重复已合并完成");
        }

        List<DuplicateDto> filteredDtos = filterByTreasureTransaction(repeatVoList, treasureTransaction);
        filteredDtos = removeEmptyTransactionDtos(filteredDtos);

        // 分页处理
        PageVo<DuplicateDto> pageVo = paginate(filteredDtos, size, current);
        return Result.success(pageVo);
    }

    private List<DuplicateDto> getDuplicateDtosFromCache(String caseId) {

// 注入 ObjectMapper 或者 new 一个
        ObjectMapper objectMapper = new ObjectMapper();

        List<DuplicateDto> duplicateDtos = objectMapper.convertValue(
                caffeineUtils.get(caseId),
                new TypeReference<List<DuplicateDto>>() {}
        );
        if (ObjectUtil.isEmpty(duplicateDtos)) {
            return null;
        }
        return duplicateDtos;
    }
    private List<DuplicateDto> filterByFileId(List<DuplicateDto> duplicateDtos, String fileId) {
        return duplicateDtos.stream()
                .filter(dto -> dto.getTransactionEntities() != null &&
                        dto.getTransactionEntities().stream()
                                .anyMatch(entity -> fileId.equals(entity.getSourceId())))
                .toList();
    }
    private List<DuplicateDto> removeEmptyTransactionDtos(List<DuplicateDto> duplicateDtos) {
        return duplicateDtos.stream()
                .filter(dto -> !CollectionUtil.isEmpty(dto.getTransactionEntities()))
                .toList();
    }
    private PageVo<DuplicateDto> paginate(List<DuplicateDto> list, int size, int current) {
        if (current <= 0) current = 1;

        int total = list.size();
        int startIndex = (current - 1) * size;

        if (startIndex >= total) {
            return new PageVo<>(total, Collections.emptyList());
        }

        List<DuplicateDto> paginatedList = list.stream()
                .skip(startIndex)
                .limit(size)
                .toList();

        return new PageVo<>(total, paginatedList);
    }

    private List<DuplicateDto> filterByTreasureTransaction(List<DuplicateDto> duplicateDtos, TreasureTransactionEntity treasureTransaction) {
        System.out.println("treasureTransaction");
        System.out.println(treasureTransaction);
        duplicateDtos.parallelStream().forEach(dto -> {
            if (dto.getTransactionEntities() != null) {
                List<TreasureTransactionEntity> filtered = dto.getTransactionEntities().stream()
                        .filter(entity ->
                                (ObjectUtil.isNotNull(treasureTransaction.getFeedbackUnit()) &&
                                        ObjectUtil.isNotNull(entity.getFeedbackUnit()) &&
                                        entity.getFeedbackUnit().contains(treasureTransaction.getFeedbackUnit()))
                                        || StrUtil.isBlank(treasureTransaction.getFeedbackUnit())
                        )
                        .filter(entity ->
                                (ObjectUtil.isNotNull(treasureTransaction.getName()) &&
                                        ObjectUtil.isNotNull(entity.getName()) &&
                                        entity.getName().contains(treasureTransaction.getName()))
                                        || StrUtil.isBlank(treasureTransaction.getName())
                        )
                        .filter(entity ->
                                (ObjectUtil.isNotNull(treasureTransaction.getBorrowFlag()) &&
                                        ObjectUtil.isNotNull(entity.getBorrowFlag()) &&
                                        entity.getBorrowFlag().equals(treasureTransaction.getBorrowFlag()))
                                        || StrUtil.isBlank(treasureTransaction.getBorrowFlag())
                        )
                        .filter(entity ->
                                (ObjectUtil.isNotNull(treasureTransaction.getAmount()) &&
                                        ObjectUtil.isNotNull(entity.getAmount()) &&
                                        entity.getAmount().compareTo(treasureTransaction.getAmount()) >= 0)
                                        || ObjectUtil.isNull(treasureTransaction.getAmount())
                        )
                        .filter(entity ->
                                (ObjectUtil.isNotNull(treasureTransaction.getBalance()) &&
                                        ObjectUtil.isNotNull(entity.getBalance()) &&
                                        entity.getBalance().compareTo(treasureTransaction.getBalance()) >= 0)
                                        || ObjectUtil.isNull(treasureTransaction.getBalance())
                        )

                        .filter(entity ->
                                (ObjectUtil.isNotNull(treasureTransaction.getTradingTime()) &&
                                        ObjectUtil.isNotNull(entity.getTradingTime()) &&
                                        entity.getTradingTime().toLocalDate().isAfter(treasureTransaction.getTradingTime().toLocalDate()))
                                        || ObjectUtil.isNull(treasureTransaction.getTradingTime())
                        )
                        .toList();

                dto.setTransactionEntities(filtered);
            }
        });
        return duplicateDtos;
    }


    /**
     *
     * 选中合并
     */
    @Operation(summary = "选中合并")
    @GetMapping("/merge")
    public Result<?> merge(@RequestParam("caseId") String caseId,
                           @RequestParam("fileId")String fileId,
                           @RequestParam("ids") List<String> ids,
                           @RequestParam("hashCodeStr") List<String> hashCodeStr) {
        return Result.success(treasureFileService.merge(caseId,ids,fileId,hashCodeStr));
    }



    /**
     *
     * 保留第一条
     */
    @Operation(summary = "保留第一条")
    @GetMapping("/allMerge")
    public Result<?> allMerge( String fileId,String caseId) {
        return Result.success(treasureFileService.allMerge(fileId,caseId));
    }





    /**
     *
     * 全部保留
     */
    @Operation(summary = "全部保留")
    @GetMapping("/allKeepNew")
    public Result<?> allKeepNew( String fileId,String caseId) {
        return Result.success(treasureFileService.allKeepNew(fileId,caseId));
    }



    //

    /**
     * 匹配度 todo
     */
    @Operation(summary = "查询匹配度")
    @GetMapping("/match/{fileId}")
    @SuppressWarnings("unchecked")
    public Result<?> match(@PathVariable("fileId") String fileId) {
        // 直接从本地缓存中获取当前表头信息
        Map<String, Integer>excelHead1= (Map<String, Integer>) caffeineUtils.get(CaffeineConstants.TABLE_HEAD + fileId);
        List<String> excelHead = new ArrayList<>();
        if (ObjectUtil.isNotNull(excelHead)){
            excelHead = new ArrayList<>(excelHead1.keySet());
        }
        //获取全部的规则模板
        return Result.success(treasureFileService.getMatch(excelHead));
    }













    /*----------------------------------------------------------数据字典--------------------------------------------------------------------*/










    /**
     * 获取数据宝典文件详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取数据宝典文件详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureFileEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureFileService.getById(id));
    }

    /**
     * 新增数据宝典文件
     */
    @Operation(summary = "新增数据宝典文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureFileEntity treasureFile) {
        treasureFile.setFileName(treasureFile.getName()).setFilePath(treasureFile.getUrl()).setUploadTime(LocalDateTime.now())
                .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
                .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
        return Result.success(treasureFileService.save(treasureFile));
    }

    /**
     * 修改数据宝典文件
     */
    @Operation(summary = "修改数据宝典文件")
    @Log(title = "数据宝典-文件管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")

    public Result<Boolean> update(@RequestBody TreasureFileEntity treasureFile) {
        return Result.success(treasureFileService.updateById(treasureFile));
    }



//    public class  printer implements Callable<String>{
//        @Override
//        public String call() throws Exception {
//            return "";
//        }
//    }






//     /**
//     * 【数据提取】识别文件数据是否有匹配的转换规则
//     *
//     * @param ids 主键串
//     */
//    @Operation(summary = "【数据提取】识别文件数据是否有匹配的转换规则")
//    @PostMapping("/extract/{ids}")
//    public Result<?> extractData(@PathVariable(value = "ids") List<String> ids) throws IOException {
//
//        return Result.success(resultMap);
//    }

    /**
     * 【数据上传】批量新增数据宝典文件  (需要caseId)
     */



/*
    */
/**
     * 【数据治理】根据匹配的转换规则把文件数据存储到mysql中
     *
     * @param ids 主键串
     *//*

    @Operation(summary = "【数据治理】根据匹配的转换规则把文件数据存储到mysql中")
    @PostMapping("/govern/{ids}")
    public Result<?> governData(@PathVariable List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Result.failed("没有数据可治理");
        }
        String uuid = IdUtil.simpleUUID();
        treasureFileService.asyncGovernData(uuid, ids);
        return Result.success(uuid);
    }
*/
//--------------------------------1111111111111111111111111111111111111111111111111111111111111111
//    /**
//     * 【重置】把文件状态恢复成 status=0;transformStatus=0
//     *
//     * @param ids 主键串
//     */
//    @Operation(summary = "【重置】把文件状态恢复成 status=0;transformStatus=0")
//    @PostMapping("/reset/{ids}")
//    public Result<?> resetData(@PathVariable("ids") List<String> ids) {
//        if (CollectionUtil.isEmpty(ids)) {
//            return Result.failed("没有数据可重置");
//        }
//        boolean result = treasureFileService.update(new TreasureFileEntity() {{
//            setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode());
//            setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode());
//            setRemarks("无");
//        }}, Wrappers.<TreasureFileEntity>lambdaQuery().in(TreasureFileEntity::getId, ids));
//        return Result.success(result);
//    }
//
//
//    /**
//     * 【重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)
//     */
//    @Operation(summary = "【重置数据库】清空自己的数据，需要物理删除，不可逻辑删除  (需要caseId)")
//    @GetMapping("/clear/soft/{caseId}")
//    public Result<?> clearSoft(@PathVariable("caseId") String caseId) {
//        return Result.success(transactionInfoService.remove(Wrappers.<TreasureTransactionEntity>lambdaQuery()
//                .eq(ObjectUtil.isNotNull(caseId), TreasureTransactionEntity::getCaseId, caseId)
//        ));
//    }
//
//
//
//
//
//
//
//    @Operation(summary = "获取所有模板信息")
//    @GetMapping("/model")
//    public Result<?> getModel() {
//        // id 和 名称
//        LambdaQueryWrapper<TreasureRuleTransformEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper.select(TreasureRuleTransformEntity::getId, TreasureRuleTransformEntity::getName);
//        List<TreasureRuleTransformEntity> list = treasureRuleTransformService.list(wrapper);
//        List<ModelVo> modelVos = list.stream().map(i -> {
//            ModelVo modelVo = new ModelVo();
//            modelVo.setValue(i.getName());
//            modelVo.setId(i.getId());
//            return modelVo;
//        }).collect(Collectors.toList());
//        return Result.success(modelVos);
//    }
//
//
//
//    @Operation(summary = "获取模板表头信息")
//    @GetMapping("/model/head")
//    public Result<?> getModelHead(@RequestParam("fileId") String fileId,@RequestParam("templateId") String templateId) {
//        // 获取模板表头
//        LambdaQueryWrapper<TreasureRuleTransformEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper.select(TreasureRuleTransformEntity::getRule).eq(TreasureRuleTransformEntity::getId, templateId);
//        TreasureRuleTransformEntity treasureRuleTransformEntity = treasureRuleTransformService.getOne(wrapper);
//        Map<String, String> ruleDict = treasureRuleTransformEntity.getRuleDict();
//        List<String> modelHead=new ArrayList<>();
//        //规则表头
//        for (String value : ruleDict.values()) {
//            if (value.contains(";")){
//                String[] values = value.split(";");
//                modelHead.addAll(Arrays.asList(values));
//            }else {
//                modelHead.add(value);
//            }
//        }
//        // 直接从本地缓存中获取当前表头信息
//        Set<String> excelHead1= (Set<String>) caffeineUtils.get("head"+fileId);
//        List<String> excelHead=new ArrayList<>();
//        if (ObjectUtil.isNotNull(excelHead1)){
//            excelHead = excelHead1.stream().collect(Collectors.toList());
//        }
//        ExcelHeadVo excelHeadVo = new ExcelHeadVo();
//        excelHeadVo.setExcelHead(excelHead);
//        excelHeadVo.setModelHead(modelHead);
//        return Result.success(excelHeadVo);
//    }
//










}
