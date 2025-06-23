//package cn.szhg.tduck.treasure.processor.stream;
//
//import cn.hutool.core.collection.CollUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.common.constant.CommonConstants;
//import cn.szhg.tduck.common.util.CaffeineUtils;
//import cn.szhg.tduck.storage.cloud.OssStorageFactory;
//import cn.szhg.tduck.treasure.constants.CaffeineConstants;
//import cn.szhg.tduck.treasure.constants.ProgressConstants;
//import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
//import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
//import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
//import cn.szhg.tduck.treasure.processor.ExcelProcessor;
//import cn.szhg.tduck.treasure.service.TreasureFileService;
//import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
//import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//
//import java.io.InputStream;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//
//
//@Component
//@RequiredArgsConstructor
//public class StreamProcessor implements ExcelProcessor<TreasureTransactionEntity> {
//
//    private final CaffeineUtils caffeineUtils;
//
//    private final TreasureFileService treasureFileService;
//
//    @Override
//    public void matchHeader(TreasureFileEntity treasureFile,List<TreasureRuleTransformEntity> transformList ) {
//        Map<String, Integer> excelHeadMap = new HashMap<>(32);
//        String fileId = treasureFile.getFileId();
//        // 获取transformList中的ruleDict
//        List<Map<String,String>> ruleDictionaries = transformList.stream().map(TreasureRuleTransformEntity::getRuleDict).toList();
//
//        // 只有未处理的文件数据才可以提取
//        if (ObjectUtil.isNotNull(treasureFile)
//                        && ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
//                        && StrUtil.isNotBlank(treasureFile.getFilePath())
//        ) {
//            // 获取文件输入流
//            InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//            try {
//                // 获取要提前表格的表头信息
//                excelHeadMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
//                if (ObjectUtil.isNotNull(excelHeadMap)){
//                    caffeineUtils.put(CaffeineConstants.TABLE_HEAD + fileId , excelHeadMap.keySet());
//                    caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.FIFTEEN);
//                }
//            } catch (Exception e) {
//                caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS,ProgressConstants.HUNDRED);
//                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
//                treasureFile.setRemarks("提取失败");
//                treasureFileService.updateById(treasureFile);
//                e.printStackTrace();
//            }
//        }
//        // 转换规则匹配
//        if (CollUtil.isNotEmpty(excelHeadMap)){
//            boolean isMate=true;
//            String transformId = "";
//            for (TreasureRuleTransformEntity treasureTransform : transformList) {
//                // 主要规则匹配
//                //System.out.println("treasureTransform  ==> name=" + treasureTransform.getName() + ";sort=" + treasureTransform.getSort());
//                Map<String, String> ruleDict = treasureTransform.getRuleDict();
//                isMate = true;
//                if (CollUtil.isNotEmpty(ruleDict)) {
//                    // 校验是否完全匹配
//                    for (String dictKey : ruleDict.keySet()) {
//                        String dictValue = ruleDict.get(dictKey);
//                        String[] dictList = dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
//                        //只有当表头中包含了规则中的全部字段才算转换成功
//                        for (String dictTmp : dictList) {
//                            if (StrUtil.isNotBlank(dictTmp) && !excelHeadMap.containsKey(dictTmp)) {
//                                isMate = false;
//                                break;
//                            }
//                        }
//                        if (!isMate) {
//                            break;
//                        }
//                    }
//                    // 完全匹配 记录规则id
//                    if (isMate) {
//                        transformId = treasureTransform.getId();
//                        break;
//                    }
//                }
//            }
//
//            if (isMate) {
//                // 如果有匹配的规则 更新文件状态
//                treasureFile.setTransformId(transformId);
//                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode());
//                treasureFile.setRemarks("提取中");
//                treasureFileService.updateById(treasureFile);
//                caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, 30);
//            } else {
//                // 固定规则不匹配
//                boolean success = false;
//                try {
//                    //success表示找到了匹配规则
//                    success = filterManager.executeFilters(treasureFile);
//                } catch (Exception e) {
//                    success=true;
//                    e.printStackTrace();
//                }
//                if (success) {
//                    treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
//                    treasureFile.setRemarks("表头匹配失败，请检查该文件是否正确！");
//                    caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
//                    treasureFileService.updateById(treasureFile);
//                } else{
//                    treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
//                    treasureFile.setRemarks("提取成功");
//                }
//            }
//        } else {
//            treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
//            treasureFile.setRemarks("未获取到表头,请检查该文件是否正确！");
//            caffeineUtils.put(fileId + CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
//            treasureFileService.updateById(treasureFile);
//        }
//
//        //开启自动匹配模式
//        if (StrUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())){
//            String tryTransformId = treasureFileService.getMatch(new ArrayList<>(excelHeadMap.keySet()));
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
//                        if (StrUtil.isNotBlank(dictTmp) && !excelHeadMap.containsKey(dictTmp)) {
//                            //获取ruleDicts
//                            List<String> keys = ruleDictionaries.stream().map(item -> item.get(dictKey)).distinct().collect(Collectors.toList());
//                            if (CollUtil.isNotEmpty(keys)){
//                                for (String key : keys) {
//                                    if (ObjectUtil.isNotNull(key)&&excelHeadMap.containsKey(key)){
//                                        matchMap.put(key,dictTmp);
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
//                    treasureFileService.updateById(treasureFile);
//                }
//            }
//
//        }
//    }
//
//    @Override
//    public List<TreasureTransactionEntity> readDate() {
//        return null;
//    }
//
//    @Override
//    public List<TreasureTransactionEntity> supplementaryDate() {
//        return null;
//    }
//
//    @Override
//    public void saveBatch() {
//
//    }
//
//    @Override
//    public void dataDuplicationCalculation() {
//
//    }
//}
