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
 * 江苏银行模板
 */
@Order(1)
@Service
public class JiangSuFileTemplateServiceImpl implements FileTemplateService {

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
                    return  item.getName().contains("江苏");}).collect(Collectors.toList());
        //怎么读取rule json字符串的key value
        //遍历fileTransformList
        for (int k =0; k< fileTransformList.size(); k++) {
            Map<String, String> ruleDict = fileTransformList.get(k).getRuleDict();

            //获取所有的value 然后与读取的excel进行匹配
            Map<String,Integer> excelHeadMap=new HashMap<>();
            List<String> needHeader = ruleDict.values().stream().filter(item->!item.equals("")).collect(Collectors.toList());
            List<String> excelHeader = new ArrayList<>();
            int startCell = -1;
            boolean isStart=false;
            //记录匹配个数
            int number=0;
            Map<String,String> constants = new HashMap<>();
            //判断2003还是2007
            if (workbook instanceof HSSFWorkbook){
                int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
                for (int i=0;i<physicalNumberOfRows;i++) {
                    Row row = sheet.getRow(i);

                    if (TransactionExcelUtils.isRowEmpty(row)) {
                        continue; // 跳过本次循环，不执行以下代码
                    }
                    List<String> rowList = new ArrayList<>();
                    for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
                        if (ObjectUtil.isNotNull(row.getCell(cellNum)))
                            rowList.add(row.getCell(cellNum).getStringCellValue());

                    }
                    if (isStart) {
                        if(excelHeader.size()!=rowList.size()){
                            return null;
                        }
                        for (int j = 0; j < rowList.size(); j++) {
                            constants.put(excelHeader.get(j), rowList.get(j));
                        }
                        isStart = false;
                    }
                    // 取交集
                    List<String> difference = rowList.stream()
                            .filter(header -> needHeader.contains(header))
                            .collect(Collectors.toList());
                    number += difference.size();
                    // 判断匹配度
                    // 3. 对每行进行逐个匹配
                    double matchingDegree = (double) difference.size() / needHeader.size();
                    // 4. 匹配度大于xx% 获取该行的行数 存储起来
                    if (startCell > -1 && matchingDegree > 0) {
                        // 获取最后一行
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
                        if (number + 1 == needHeader.size()||number==needHeader.size()) {
                            excelHeadDto.setExcelHeadMap(excelHeadMap);
                            excelHeadDto.setConstantHeadMap(constants);
                            excelHeadDto.setStartCell(startCell);
                            excelHeadDto.setIsMatch(true);
                            excelHeadDto.setRuleName(fileTransformList.get(k).getName());

                            return excelHeadDto;
                        }
                        return null;


                    }
                    if (startCell == -1 && matchingDegree > 0) {
                        // 记录开始行号
                        startCell = i;
                        //将rowLists赋值给excelHeader
                        excelHeader = rowList;
                        isStart = true;
                    }
                }
            }
            else{
                Iterator<Row> iterator = sheet.iterator();
                while (iterator.hasNext()) {
                    Row row = iterator.next();
                    int i = row.getRowNum();
                    if (TransactionExcelUtils.isRowEmpty(row)) {
                        continue; // 跳过本次循环，不执行以下代码
                    }
                    List<String> rowList = new ArrayList<>();
                    for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
                        if (ObjectUtil.isNotNull(row.getCell(cellNum)))
                            rowList.add(row.getCell(cellNum).getStringCellValue());

                    }
                    if (isStart) {
                        if(excelHeader.size()!=rowList.size()){
                            return null;
                        }
                        for (int j = 0; j < rowList.size(); j++) {
                            constants.put(excelHeader.get(j), rowList.get(j));
                        }
                        isStart = false;
                    }
                    // 取交集
                    List<String> difference = rowList.stream()
                            .filter(header -> needHeader.contains(header))
                            .collect(Collectors.toList());
                    number += difference.size();
                    // 判断匹配度
                    // 3. 对每行进行逐个匹配
                    double matchingDegree = (double) difference.size() / needHeader.size();
                    // 4. 匹配度大于xx% 获取该行的行数 存储起来
                    if (startCell > -1 && matchingDegree > 0) {
                        // 获取最后一行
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
                        if (number + 1 == needHeader.size()||number==needHeader.size()) {
                            excelHeadDto.setExcelHeadMap(excelHeadMap);
                            excelHeadDto.setConstantHeadMap(constants);
                            excelHeadDto.setStartCell(startCell);
                            excelHeadDto.setIsMatch(true);
                            excelHeadDto.setRuleName(fileTransformList.get(k).getName());
                            return excelHeadDto;
                        }
                        return null;


                    }
                    if (startCell == -1 && matchingDegree > 0) {
                        // 记录开始行号
                        startCell = i;
                        //将rowLists赋值给excelHeader
                        excelHeader = rowList;
                        isStart = true;
                    }
                }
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
                treasureRuleTransformService.list().stream().filter(item -> item.getName().contains("江苏")).collect(Collectors.toList());
//        Map<String, Object> ruleMap = JsonUtils.jsonToMap(fileTransformList.get(0).getRule());

        fileTransformList= fileTransformList.stream().filter(item -> item.getName().equals(excelHeadDto.getRuleName())).collect(Collectors.toList());
        Map<String, String> ruleMap = fileTransformList.get(0).getRuleDict();
        Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());
            //将江苏银行的file传进去classpath
            InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
            List<TreasureTransactionEntity> transactionInfoList = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream, treasureFile.getFileName(), dictReflectMap, excelHeadDto.getStartCell(),null);
            //取出账户名和当前账号
            String name = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
            String currentCount = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));

            //将name和currentCount进行批量填充

            transactionInfoList.forEach(item -> {
                item.setName(name);
                item.setCurrentCount(currentCount);
            });
            return transactionInfoList;

    }


}
