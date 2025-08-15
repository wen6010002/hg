package cn.szhg.tduck.adapter.bankStream.impl;


import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.adapter.bankStream.BankStreamTemplateAdapter;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.annotation.Order;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import jakarta.annotation.Resource;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2003L;
import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2007U;

@Order(8)
@Component
public class
NingBoFileTemplateAdapter extends BankStreamTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;


    public ExcelHeadDto sniffing2003L(TreasureFileEntity treasureFile,InputStream inputStream){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(Workbook workbook = new HSSFWorkbook(inputStream)){
            int num=workbook.getNumberOfSheets();
            List<TreasureRuleTransformEntity> fileTransformList =treasureRuleTransformService.list().stream()
                    .filter(item -> item.getName().contains("地方-宁波"))
                    .toList();
            for(TreasureRuleTransformEntity transformEntity : fileTransformList){
                Map<String, String> ruleDict = transformEntity.getRuleDict();
                Map<String, Integer> excelHeadMap = new HashMap<>();
                List<String> needHeader = ruleDict.values().stream()
                        .filter(item -> !item.isEmpty())
                        .toList();
                List<String> excelHeader = new ArrayList<>();
                int startCell = -1;
                boolean isStart = false;
                int number = 0;
                Map<String, String> constants = new HashMap<>();

                for(int k=0;k<num;k++){

                    Sheet sheet=workbook.getSheetAt(k);

                    int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
                    Iterator<Row> rowIterator = new Iterator<Row>() {
                        private int currentIndex = 0;

                        @Override
                        public boolean hasNext() {
                            return currentIndex < physicalNumberOfRows;
                        }

                        @Override
                        public Row next() {
                            return sheet.getRow(currentIndex++);
                        }
                    };


                    while(rowIterator.hasNext()){
                        Row row = rowIterator.next();
                        int i=row.getRowNum();

                        if(TransactionExcelUtils.isRowEmpty(row)){
                            continue;
                        }
                        List<String> rowList = new ArrayList<>();
                        for(int cellNum=0;cellNum<row.getLastCellNum();cellNum++){
                            Cell cell = row.getCell(cellNum);
                            if(cell != null){
                                rowList.add(cell.getStringCellValue());
                            }
                        }
                        rowList=rowList.stream().filter(item->!item.isEmpty()).toList();
                        if(isStart){
                            if(excelHeader.size() != rowList.size()){
                                break;//跳出循环，重新匹配规则
                            }
                            for(int j=0;j<rowList.size();j++){
                                constants.put(excelHeader.get(j), rowList.get(j));
                            }
                            if(treasureFile.getSheetName().equals(sheet.getSheetName())){
                                caffeineUtils.put(CaffeineConstants.MODEL+treasureFile.getId(), treasureFile.getFileName());
                            }
                            isStart=false;
                        }

                        List<String> difference = rowList.stream()
                                .filter(needHeader::contains)
                                .toList();

                        number += difference.size();
                        double matchingDegree = (double) difference.size() / needHeader.size();
                        if(startCell > -1 && matchingDegree > 0){
                            startCell = i;
                            excelHeadMap=TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                            Map<String, Integer> excelHeadMap1 = excelHeadMap;
                            int j = 100;
                            for (Map.Entry<String, String> entry : constants.entrySet()) {
                                excelHeadMap1.put(entry.getKey(), j++);
                            }

                            caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1);
                            if(number+2==needHeader.size()||number==needHeader.size()){
                                excelHeadDto.setExcelHeadMap(excelHeadMap);
                                excelHeadDto.setConstantHeadMap(constants);
                                excelHeadDto.setStartCell(startCell);
                                excelHeadDto.setIsMatch(true);
                                excelHeadDto.setRuleName(transformEntity.getName());
                                if(treasureFile.getSheetName().equals(sheet.getSheetName())){
                                    caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.NINGBO);
                                    caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                                }
                                inputStream.close();
                                return excelHeadDto;
                            }
                        }

                        if(startCell==-1&&matchingDegree>0){
                            startCell=i;
                            excelHeader=rowList;
                            isStart=true;
                        }
                    }

                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return excelHeadDto;
    }

    public ExcelHeadDto sniffing2007U(TreasureFileEntity treasureFile,InputStream inputStream){
        ExcelHeadDto excelHeadDto=new ExcelHeadDto();
        try(ReadableWorkbook workbook=new ReadableWorkbook(inputStream)){
            int num=workbook.getSheets().collect(Collectors.toList()).size();
            List<TreasureRuleTransformEntity> fileTransformList =treasureRuleTransformService.list().stream()
                    .filter(item -> item.getName().contains("地方-宁波"))
                    .toList();
            for(TreasureRuleTransformEntity transformEntity : fileTransformList){
                Map<String, String> ruleDict = transformEntity.getRuleDict();
                Map<String, Integer> excelHeadMap = new HashMap<>();
                List<String> needHeader = ruleDict.values().stream()
                        .filter(item -> !item.isEmpty())
                        .toList();
                List<String> excelHeader = new ArrayList<>();
                int startCell = -1;
                boolean isStart = false;
                int number = 0;
                Map<String, String> constants = new HashMap<>();



                for(int k=0;k<num;k++){

                    org.dhatim.fastexcel.reader.Sheet sheet=workbook.getSheet(k).orElse(null);

                    Iterator<org.dhatim.fastexcel.reader.Row> rowIterator=sheet.read().iterator();

                    while(rowIterator.hasNext()){
                        org.dhatim.fastexcel.reader.Row row = rowIterator.next();
                        int i=row.getRowNum();

                        if(TransactionExcelUtils.isRowEmpty(row)){
                            continue;
                        }
                        List<String> rowList = new ArrayList<>();
                        for(int cellNum=0;cellNum<row.getCellCount();cellNum++){
                            org.dhatim.fastexcel.reader.Cell cell = row.getCell(cellNum);
                            if(cell != null){
                                rowList.add(cell.getText());
                            }
                        }
                        rowList=rowList.stream().filter(item->!item.isEmpty()).toList();
                        if(isStart){
                            if(excelHeader.size() != rowList.size()){
                                break;//跳出循环，重新匹配规则
                            }
                            for(int j=0;j<rowList.size();j++){
                                constants.put(excelHeader.get(j), rowList.get(j));
                            }
                            if(treasureFile.getSheetName().equals(sheet.getName())){
                                caffeineUtils.put(CaffeineConstants.PANDUAN+treasureFile.getId(),true);
                                caffeineUtils.put(CaffeineConstants.MODEL+treasureFile.getId(), treasureFile.getFileName());
                            }
                            isStart=false;
                        }

                        List<String> difference = rowList.stream()
                                .filter(needHeader::contains)
                                .toList();

                        number += difference.size();
                        double matchingDegree = (double) difference.size() / needHeader.size();
                        if(startCell > -1 && matchingDegree > 0){
                            startCell = i;
                            excelHeadMap=TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                            Map<String, Integer> excelHeadMap1 = excelHeadMap;
                            int j = 100;
                            for (Map.Entry<String, String> entry : constants.entrySet()) {
                                excelHeadMap1.put(entry.getKey(), j++);
                            }

                            caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1);
                            if(number+2==needHeader.size()||number==needHeader.size()){
                                excelHeadDto.setExcelHeadMap(excelHeadMap);
                                excelHeadDto.setConstantHeadMap(constants);
                                excelHeadDto.setStartCell(startCell);
                                excelHeadDto.setIsMatch(true);
                                excelHeadDto.setRuleName(transformEntity.getName());
                                if(treasureFile.getSheetName().equals(sheet.getName())){
                                    caffeineUtils.put(CaffeineConstants.PANDUAN+treasureFile.getId(),true);
                                    caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.NINGBO);
                                    caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                                }
                                inputStream.close();
                                return excelHeadDto;
                            }
                        }

                        if(startCell==-1&&matchingDegree>0){
                            startCell=i;
                            excelHeader=rowList;
                            isStart=true;
                        }
                    }

                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public ExcelHeadDto sniffing(TreasureFileEntity treasureFileParent) throws IOException {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        // 1. 读取Excel文件
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFileParent.getFilePath());
        String fileType = treasureFileParent.getFileName().substring(treasureFileParent.getFileName().lastIndexOf(".")).toLowerCase();

        if(EXCEL_2003L.equals(fileType)){
            excelHeadDto=sniffing2003L(treasureFileParent,inputStream);
        }else if(EXCEL_2007U.equals(fileType)){
            excelHeadDto=sniffing2007U(treasureFileParent,inputStream);
        }
        inputStream.close(); // 确保资源释放
        return excelHeadDto;
    }


    @Override
    public boolean matchTemplate(TreasureFileEntity treasureFile) throws Exception {
        ExcelHeadDto excelHeadDto=sniffing(treasureFile);
//        System.out.println(excelHeadDto);
//        System.out.println(excelHeadDto);
        if(ObjectUtil.isNull(excelHeadDto)||caffeineUtils.get(CaffeineConstants.PANDUAN+treasureFile.getId())==null){
            return false;
        }
//        else{
//            System.out.println(excelHeadDto);
//        }
        return true;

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
//            List<TreasureTransactionEntity> transactionList=TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(
//                    inputStream,
//                    treasureFile.getFileName(),
//                    dictReflectMap,
//                    excelHeadDto.getStartCell(),
//                    null
//            );
//
//            fillAcountInfo(transactionList,ruleMap,excelHeadDto.getConstantHeadMap());
//
//            return transactionList;
//        }
    }

    private void fillAcountInfo(List<TreasureTransactionEntity> transactionList, Map<String, String> ruleMap, Map<String, String> constantHeadMap) {
        String currentCount=ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT);
        String currentCard=ruleMap.get(TreasureTransformRuleConstants.CURRENT_CARD);
        String transactionProxyName=ruleMap.get(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME);
        String tradingCountIdCard=ruleMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD);

        String currentCountValue=ObjectUtil.isNotEmpty(currentCount)?constantHeadMap.get(currentCount):null;
        String currentCardValue=ObjectUtil.isNotEmpty(currentCard)?constantHeadMap.get(currentCard):null;
        String transactionProxyNameValue=ObjectUtil.isNotEmpty(transactionProxyName)?constantHeadMap.get(transactionProxyName):null;
        String tradingCountIdCardValue=ObjectUtil.isNotEmpty(tradingCountIdCard)?constantHeadMap.get(tradingCountIdCard):null;

        transactionList.forEach(item->{
            item.setCurrentCount(currentCountValue);
            item.setCurrentCard(currentCardValue);
            item.setTransactionProxyName(transactionProxyNameValue);
            item.setTradingCounterpartyIdCard(tradingCountIdCardValue);
        });
    }

    private TreasureRuleTransformEntity getMatchedRule(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto) {
        return treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().contains("地方-宁波") &&
                        item.getName().equals(excelHeadDto.getRuleName()))
                .findFirst()
                .orElse(null);
    }
}
