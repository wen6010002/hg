package cn.szhg.tduck.treasure.handler.impl;

import cn.hutool.core.util.ObjectUtil;

import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.annotation.Order;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.handler.FileTemplateService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import jakarta.annotation.Resource;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 建设银行模板
 */
@Order(7)
@Service
public class JiansheTemplateServiceImpl implements FileTemplateService {

    @Resource
     private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
     private CaffeineUtils caffeineUtils;


    public ExcelHeadDto sniffing(TreasureFileEntity treasureFile) throws IOException {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        // 1.读取到 excel表格
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
        Workbook workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
//        Sheet sheet = StringUtils.isNotBlank(sheetName) ? workbook.getSheet(sheetName) : workbook.getSheetAt(0);
         Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
        System.out.println(treasureRuleTransformService);
        List<TreasureRuleTransformEntity> fileTransformList =
                treasureRuleTransformService.list().stream().filter(item -> {
                    System.out.println(item);
                    return  item.getName().contains("地方-建设");}).collect(Collectors.toList());
        //怎么读取rule json字符串的key value
        //遍历fileTransformList
        for (int k =0; k< fileTransformList.size(); k++) {
            Map<String, String> ruleDict = fileTransformList.get(k).getRuleDict();

            //获取所有的value 然后与读取的excel进行匹配
            Map<String,Integer> excelHeadMap=new HashMap<>();
            List<String> needHeader = ruleDict.values().stream().filter(item->!item.equals("")).collect(Collectors.toList());
            List<String> excelHeader = new ArrayList<>();
            List<Map<String,String>> constantsList=new ArrayList<>();
            int startCell = -1;
            boolean isStart=false;
            //记录匹配个数
            int number=0;
            List<Integer> startCellList = new ArrayList<>();
            //判断2003还是2007
            if (workbook instanceof HSSFWorkbook){
                int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
                int i;
                for ( i=0;i<physicalNumberOfRows;i++) {
                    Row row = sheet.getRow(i);

                    if (TransactionExcelUtils.isRowEmpty(row)) {
                        continue; // 跳过本次循环，不执行以下代码
                    }
                    //当一行只有一个单元格有内容也要continue；
                    if(TransactionExcelUtils.countRow(row)==1){

                        String str = row.getCell(0).getStringCellValue();
                        if (!str.contains("：")||(str.contains(":")&&str.split(":").length<4)){
                            continue;
                        }
                        Map<String,String> constants = new HashMap<>();
                        List<String> constantsLists=new ArrayList<>();
                        String[] split1 = str.split("，");
                        for (String s : split1) {
                            String[] split2 = s.split(":");
                            for (String s1 : split2){
                                constantsLists.add(s1);
                            }
                        }
                        // 取交集
                        List<String> difference = constantsLists.stream()
                                .filter(header -> needHeader.contains(header))
                                .collect(Collectors.toList());
                        if (difference.size()>0){
                            number+=difference.size();
                            for (String constant : difference) {
                                for (int j = 0; j < constantsLists.size() - 1; j++) {
                                    if (constant.equals(constantsLists.get(j))) {
                                        //判断
                                        constants.put(constant, constantsLists.get(j + 1));
                                        break;
                                    }
                                }
                            }
                        }
                        boolean flag=false;
                        while(i<physicalNumberOfRows){
                            i++;
                            List<String> rowList = new ArrayList<>();
                            row = sheet.getRow(i);
                            if (TransactionExcelUtils.countRow(row)<=1){
                                continue;
                            }
                            for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
                                if (ObjectUtil.isNotNull(row.getCell(cellNum)))
                                    rowList.add(row.getCell(cellNum).getStringCellValue());
                            }
                            if (!flag){
                                // 取交集
                                difference = rowList.stream()
                                        .filter(header -> needHeader.contains(header))
                                        .collect(Collectors.toList());
                                number += difference.size();
                                flag=true;
                            }
                            if(number+1==needHeader.size()){
                                startCell = i;
                                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);
                                //将constants拼接到excelHeadMap中
                                //将excelHead赋值给excelHeadMap1
                                Map<String, Integer> excelHeadMap1 = excelHeadMap;
                                int j = 100;
                                for (Map.Entry<String, String> stringStringEntry : constants.entrySet()) {
                                    excelHeadMap1.put(stringStringEntry.getKey(), j++);
                                }
                                //存到本地缓存里面
                                caffeineUtils.put("head" + treasureFile.getFileId(), excelHeadMap1.keySet());
                                excelHeadDto.setExcelHeadMap(excelHeadMap);
                                constantsList.add(constants);
                                startCellList.add(startCell);
                                excelHeadDto.setConstantHeadList(constantsList);
                                excelHeadDto.setStartCellList(startCellList);
                                excelHeadDto.setIsMatch(true);
                                excelHeadDto.setRuleName(fileTransformList.get(k).getName());
                                break;
                            }
                            else{
                                return null;
                            }

                        }

                    }

                }
            }
            else{
                int i=-1;
                Iterator<Row> iterator = sheet.iterator();
                while(iterator.hasNext()){
                    Row row = iterator.next();
                    i++;
                    if (TransactionExcelUtils.isRowEmpty(row)) {
                        continue; // 跳过本次循环，不执行以下代码
                    }

                    //当一行只有一个单元格有内容也要continue；
                    if(TransactionExcelUtils.countRow(row)==1){

                        String str = row.getCell(0).getStringCellValue();
                        if (!str.contains(":")||(str.contains(":")&&str.split(":").length<4)){
                            continue;
                        }
                        List<String> constantsLists=new ArrayList<>();
                        Map<String, String> constants = new HashMap<>();
                        number=0;
                        String[] split1 = str.split("，");
                        for (String s : split1) {
                            String[] split2 = s.split(":");
                            for(String s1 : split2){
                                constantsLists.add(s1);
                            }
                        }
                        // 取交集
                        List<String> difference = constantsLists.stream()
                                .filter(header -> needHeader.contains(header))
                                .collect(Collectors.toList());
                        if (difference.size()>0){
                            number+=difference.size();
                            for (String constant : difference) {
                                for (int j = 0; j < constantsLists.size() - 1; j++) {
                                    if (constant.equals(constantsLists.get(j))) {
                                        //判断
                                        constants.put(constant, constantsLists.get(j + 1));
                                        break;
                                    }
                                }
                            }
                        }
                        boolean flag=false;
                        while(iterator.hasNext()){
                            i++;
                            List<String> rowList = new ArrayList<>();
                            row=iterator.next();
                            if (TransactionExcelUtils.countRow(row)<=1){
                                continue;
                            }
                            for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
                                if (ObjectUtil.isNotNull(row.getCell(cellNum)))
                                    rowList.add(row.getCell(cellNum).getStringCellValue());
                            }
                            if (!flag){
                                // 取交集
                                difference = rowList.stream()
                                        .filter(header -> needHeader.contains(header))
                                        .collect(Collectors.toList());
                                number += difference.size();
                                flag=true;
                            }
                            if(number+4==needHeader.size()){
                                startCell = i;
                                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);
                                //将constants拼接到excelHeadMap中
                                //将excelHead赋值给excelHeadMap1
                                Map<String, Integer> excelHeadMap1 = excelHeadMap;
                                int j = 100;
                                for (Map.Entry<String, String> stringStringEntry : constants.entrySet()) {
                                    excelHeadMap1.put(stringStringEntry.getKey(), j++);
                                }
                                //存到本地缓存里面
                                caffeineUtils.put("head" + treasureFile.getFileId(), excelHeadMap1.keySet());
                                excelHeadDto.setExcelHeadMap(excelHeadMap);
                                constantsList.add(constants);
                                startCellList.add(startCell);
                                excelHeadDto.setConstantHeadList(constantsList);
                                excelHeadDto.setStartCellList(startCellList);
                                excelHeadDto.setIsMatch(true);
                                excelHeadDto.setRuleName(fileTransformList.get(k).getName());
                                break;

                            }else{
                                return null;
                            }


                        }

                    }

                }

            }
            if (ObjectUtil.isNotNull(excelHeadDto)){
                return excelHeadDto;
            }

        }
        return null;

    }

    @Override
    public List<TreasureTransactionEntity> exportTemplate(TreasureFileEntity treasureFile) throws IOException {
             ExcelHeadDto excelHeadDto =sniffing(treasureFile);
             if (ObjectUtil.isNull(excelHeadDto)){
                 return null;
             }
             //获取ruleMap
             List<TreasureRuleTransformEntity> fileTransformList =
                     treasureRuleTransformService.list().stream().filter(item -> item.getName().equals(excelHeadDto.getRuleName())).collect(Collectors.toList());
             if (ObjectUtil.isNull(fileTransformList)||fileTransformList.size()==0){
                 return null;
             }
             Map<String, String> ruleMap = fileTransformList.get(0).getRuleDict();
             Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());

             InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
             List<TreasureTransactionEntity> transactionEntityLists=new ArrayList<>();
             Integer startCell = excelHeadDto.getStartCellList().get(0);
             List<TreasureTransactionEntity> transactionInfoList;
             transactionInfoList= TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream, treasureFile.getFileName(), dictReflectMap, startCell,null);
             int size=transactionEntityLists.size();
             int len=transactionInfoList.size();
             for (int i = 0; i < excelHeadDto.getStartCellList().size(); i++){
                 startCell=excelHeadDto.getStartCellList().get(i);
                 Integer endCell=null;
                 if (i<excelHeadDto.getConstantHeadList().size()-1){
                     endCell=excelHeadDto.getStartCellList().get(i+1);

                 }else{
                     endCell=len;
                 }
                 //取出账户名和当前账号
                 String name = excelHeadDto.getConstantHeadList().get(i).get(ruleMap.get(TreasureTransformRuleConstants.NAME));
                 String currentCount = excelHeadDto.getConstantHeadList().get(i).get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));
                 String currentCard= excelHeadDto.getConstantHeadList().get(i).get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_CARD));
                 if (currentCard.length()<5){
                     currentCard="";
                 }
                 for(int j=size;j<size+endCell-startCell;j++){
                     if(ObjectUtil.isNull(transactionInfoList.get(j).getAmount())){
                         continue;
                     }
                     TreasureTransactionEntity treasureTransactionEntity = transactionInfoList.get(j);
                     treasureTransactionEntity.setName(name);
                     treasureTransactionEntity.setCurrentCount(currentCount);
                     treasureTransactionEntity.setCurrentCard(currentCard);
                     transactionEntityLists.add(treasureTransactionEntity);
                 }
                 size+=endCell-startCell;
             }
             return transactionEntityLists;
    }


}
