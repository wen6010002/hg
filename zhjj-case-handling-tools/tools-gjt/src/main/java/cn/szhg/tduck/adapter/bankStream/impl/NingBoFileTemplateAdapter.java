//package cn.szhg.tduck.adapter.bankStream.impl;
//
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.adapter.bankStream.BankStreamTemplateAdapter;
//import cn.szhg.tduck.common.util.CaffeineUtils;
//import cn.szhg.tduck.storage.cloud.OssStorageFactory;
//import cn.szhg.tduck.treasure.annotation.Order;
//import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
//import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
//import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
//import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
//import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
//import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
//import jakarta.annotation.Resource;
//import lombok.val;
//import org.apache.poi.hssf.usermodel.HSSFWorkbook;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Order(8)
//@Component
//public class NingBoFileTemplateAdapter extends BankStreamTemplateAdapter {
//
//    @Resource
//    private TreasureRuleTransformService treasureRuleTransformService;
//
//    @Resource
//    private CaffeineUtils caffeineUtils;
//
//    public ExcelHeadDto sniffing(TreasureFileEntity treasureFileParent) throws IOException {
//        ExcelHeadDto excelHeadDto=new ExcelHeadDto();
//        InputStream inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFileParent.getUrl());
//        Workbook workbook=TransactionExcelUtils.getWorkbook(inputStream,treasureFileParent.getFileName());
//        int num=workbook.getNumberOfSheets();
//        List<TreasureRuleTransformEntity> fileTransformList =treasureRuleTransformService.list().stream()
//                .filter(item -> item.getName().contains("地方-宁波"))
//                .toList();
//        for(TreasureRuleTransformEntity transformEntity : fileTransformList){
//            Map<String, String> ruleDict = transformEntity.getRuleDict();
//            Map<String, Integer> excelHeadMap = new HashMap<>();
//            List<String> needHeader = ruleDict.values().stream()
//                    .filter(item -> !item.isEmpty())
//                    .collect(Collectors.toList());
//            List<String> excelHeader = new ArrayList<>();
//            int startCell = -1;
//            boolean isStart = false;
//            int number = 0;
//            Map<String, String> constants = new HashMap<>();
//
//            for(int k=0;k<num;k++){
//
//                Sheet sheet=workbook.getSheetAt(k);
//
//                Iterator<Row> rowIterator;
//                if (workbook instanceof HSSFWorkbook) {
//                    int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
//                    rowIterator = new Iterator<Row>() {
//                        private int currentIndex = 0;
//
//                        @Override
//                        public boolean hasNext() {
//                            return currentIndex < physicalNumberOfRows;
//                        }
//
//                        @Override
//                        public Row next() {
//                            return sheet.getRow(currentIndex++);
//                        }
//                    };
//                } else {
//                    rowIterator = sheet.iterator();
//                }
//
//                while(rowIterator.hasNext()){
//                    Row row = rowIterator.next();
//                    int i=row.getRowNum();
//
//                    if(TransactionExcelUtils.isRowEmpty(row)){
//                        continue;
//                    }
//                    List<String> rowList = new ArrayList<>();
//                    for(int cellNum=0;cellNum<row.getLastCellNum();cellNum++){
//                        Cell cell = row.getCell(cellNum);
//                        if(cell != null){
//                            rowList.add(cell.getStringCellValue());
//                        }
//                    }
//                    rowList=rowList.stream().filter(item->!item.isEmpty()).toList();
//                    if(isStart){
//                        if(excelHeader.size() != rowList.size()){
//                            break;//跳出循环，重新匹配规则
//                        }
//                        for(int j=0;j<rowList.size();j++){
//                            constants.put(excelHeader.get(j), rowList.get(j));
//                        }
//                        isStart=false;
//                    }
//
//                    List<String> difference = rowList.stream()
//                            .filter(needHeader::contains)
//                            .toList();
//
//                    number += difference.size();
//                    double matchingDegree = (double) difference.size() / needHeader.size();
//                    if(startCell > -1 && matchingDegree > 0){
//                        startCell = k;
//                        excelHeadMap=TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);
//
//                        Map<String, Integer> excelHeadMap1 = excelHeadMap;
//                        int j = 100;
//                        for (Map.Entry<String, String> entry : constants.entrySet()) {
//                            excelHeadMap1.put(entry.getKey(), j++);
//                        }
//
//                        caffeineUtils.put("head" + treasureFileParent.getId(), excelHeadMap1.keySet());
//                        if(number+3==needHeader.size()||number==needHeader.size()){
//                            excelHeadDto.setExcelHeadMap(excelHeadMap);
//                            excelHeadDto.setConstantHeadMap(constants);
//                            excelHeadDto.setStartCell(startCell);
//                            excelHeadDto.setIsMatch(true);
//                            excelHeadDto.setRuleName(transformEntity.getName());
//                            inputStream.close();
//                            return excelHeadDto;
//                        }
//                    }
//
//                    if(startCell==-1&&matchingDegree>0){
//                        startCell=i;
//                        excelHeader=rowList;
//                        isStart=true;
//                    }
//                }
//
//            }
//        }
//        inputStream.close();
//        return null;
//    }
//
//
//    @Override
//    public List<TreasureTransactionEntity> matchTemplate(TreasureFileEntity treasureFile) throws Exception {
//        ExcelHeadDto excelHeadDto=sniffing(treasureFile);
//        if(ObjectUtil.isNull(excelHeadDto)){
//            return null;
//        }
//
//        TreasureRuleTransformEntity matchedRule=getMatchedRule(treasureFile, excelHeadDto);
//        if(matchedRule==null){
//            return null;
//        }
//
//        Map<String, String> ruleMap=matchedRule.getRuleDict();
//        Map<String, List<Integer>> dictReflectMap=TransactionExcelUtils.getDictReflectMap(
//                ruleMap,
//                excelHeadDto.getExcelHeadMap()
//        );
//
//        try(InputStream inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())){
//           List<TreasureTransactionEntity> transactionList=TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple2(
//                   inputStream,
//                   treasureFile.getFileName(),
//                   dictReflectMap,
//                   excelHeadDto.getStartCell(),
//                   null
//           );
//
//           fillAcountInfo(transactionList,ruleMap,excelHeadDto.getConstantHeadMap());
//
//            return transactionList;
//        }
//    }
//
//    private void fillAcountInfo(List<TreasureTransactionEntity> transactionList, Map<String, String> ruleMap, Map<String, String> constantHeadMap) {
//        String currentCount=ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT);
//        String currentCard=ruleMap.get(TreasureTransformRuleConstants.CURRENT_CARD);
//        String tradingCountBank=ruleMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK);
//
//        String currentCountValue=ObjectUtil.isNotEmpty(currentCount)?constantHeadMap.get(currentCount):null;
//        String currentCardValue=ObjectUtil.isNotEmpty(currentCard)?constantHeadMap.get(currentCard):null;
//        String tradingCountBankValue=ObjectUtil.isNotEmpty(tradingCountBank)?constantHeadMap.get(tradingCountBank):null;
//
//        transactionList.forEach(item->{
//            item.setCurrentCount(currentCountValue);
//            item.setCurrentCard(currentCardValue);
//            item.setTradingCounterpartyBank(tradingCountBankValue);
//        });
//    }
//
//    private TreasureRuleTransformEntity getMatchedRule(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto) {
//        return treasureRuleTransformService.list().stream()
//                .filter(item -> item.getName().contains("地方-宁波") &&
//                        item.getName().equals(excelHeadDto.getRuleName()))
//                .findFirst()
//                .orElse(null);
//    }
//}
