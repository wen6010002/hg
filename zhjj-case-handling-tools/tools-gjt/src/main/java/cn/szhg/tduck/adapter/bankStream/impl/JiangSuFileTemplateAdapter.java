package cn.szhg.tduck.adapter.bankStream.impl;

import cn.hutool.core.util.ObjectUtil;

import cn.szhg.tduck.adapter.bankStream.BankStreamTemplateAdapter;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.annotation.Order;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;

import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import jakarta.annotation.Resource;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2003L;
import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2007U;

/**
 * 江苏银行模板
 */
@Order(1)
@Service
public class JiangSuFileTemplateAdapter extends BankStreamTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;


   /* public ExcelHeadDto sniffing2(TreasureFileEntity treasureFile) throws IOException {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        // 1.读取到 excel表格
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
        IOUtils.setByteArrayMaxOverride(500000000);
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if(EXCEL_2003L.equals(fileType)){
            try(Workbook workbook = new HSSFWorkbook(inputStream)) {
//                Sheet sheet = StringUtils.isNotBlank(sheetName) ? workbook.getSheet(sheetName) : workbook.getSheetAt(0);
                Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
                // ??? 读取江苏相关的？
                List<TreasureRuleTransformEntity> fileTransformList =
                        treasureRuleTransformService.list().stream().filter(item -> {
                            System.out.println(item);
                            return item.getName().contains("江苏");
                        }).collect(Collectors.toList());
                //怎么读取rule json字符串的key value
                //遍历fileTransformList 多个模版进行遍历
                for (int k = 0; k < fileTransformList.size(); k++) {
                    // 逐个符合的特殊规则进行匹配
                    Map<String, String> ruleDict = fileTransformList.get(k).getRuleDict();

                    //获取所有的value 然后与读取的excel进行匹配
                    Map<String, Integer> excelHeadMap = new HashMap<>();
                    //
                    List<String> needHeader = ruleDict.values().stream().filter(item -> !item.equals("")).collect(Collectors.toList());
                    List<String> excelHeader = new ArrayList<>();
                    int startCell = -1;
                    boolean isStart = false;
                    //记录匹配个数
                    int number = 0;
                    Map<String, String> constants = new HashMap<>();
                    //判断2003还是2007
                    if (workbook instanceof HSSFWorkbook) {
                        int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
                        for (int i = 0; i < physicalNumberOfRows; i++) {
                            // 向下遍历行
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
                                //
                                if (excelHeader.size() != rowList.size()) {
                                    break;
                                }
                                // 当前行和数据constants<中文值,常量值>
                                for (int j = 0; j < rowList.size(); j++) {
                                    constants.put(excelHeader.get(j), rowList.get(j));
                                }
                                isStart = false;
                            }
                            // 取交集
                            List<String> difference = rowList.stream()
                                    .filter(header -> needHeader.contains(header))
                                    .toList();
                            //1 + 8
                            number += difference.size();
                            // 判断匹配度
                            // 3. 对每行进行逐个匹配
                            double matchingDegree = (double) difference.size() / needHeader.size();
                            // 4. 匹配度大于xx% 获取该行的行数 存储起来
                            if (startCell > -1 && matchingDegree > 0) {
                                // 获取最后一行 ？？为什么是等于i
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
                                caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1.keySet());
                                // number + 1 z
                                if (number + 1 == needHeader.size() || number == needHeader.size()) {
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
            }
        }else if(EXCEL_2007U.equals(fileType)){
            try(ReadableWorkbook workbook = new ReadableWorkbook(inputStream)){
                org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse(null);
                // ??? 读取江苏相关的？
                List<TreasureRuleTransformEntity> fileTransformList =
                        treasureRuleTransformService.list().stream().filter(item -> {
                            System.out.println(item);
                            return item.getName().contains("江苏");
                        }).collect(Collectors.toList());
                //怎么读取rule json字符串的key value
                //遍历fileTransformList 多个模版进行遍历
                for (int k = 0; k < fileTransformList.size(); k++) {
                    // 逐个符合的特殊规则进行匹配
                    Map<String, String> ruleDict = fileTransformList.get(k).getRuleDict();

                    //获取所有的value 然后与读取的excel进行匹配
                    Map<String, Integer> excelHeadMap = new HashMap<>();
                    //
                    List<String> needHeader = ruleDict.values().stream().filter(item -> !item.equals("")).collect(Collectors.toList());
                    List<String> excelHeader = new ArrayList<>();
                    int startCell = -1;
                    boolean isStart = false;
                    //记录匹配个数
                    int number = 0;
                    Map<String, String> constants = new HashMap<>();
                        Iterator<org.dhatim.fastexcel.reader.Row> iterator = sheet.read().iterator();
                        while (iterator.hasNext()) {
                            org.dhatim.fastexcel.reader.Row row = iterator.next();
                            int i = row.getRowNum();
                            if (TransactionExcelUtils.isRowEmpty(row)) {
                                continue; // 跳过本次循环，不执行以下代码
                            }
                            List<String> rowList = new ArrayList<>();

                            for (int cellNum = 0; cellNum <row.getCellCount(); cellNum++) {
                                if (ObjectUtil.isNotNull(row.getCell(cellNum)))
                                    rowList.add(row.getCell(cellNum).asString());

                            }
                            if (isStart) {
                                if (excelHeader.size() != rowList.size()) {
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
                                caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1.keySet());
                                if (number + 1 == needHeader.size() || number == needHeader.size()) {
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
        }

//


        return null;

    }*/

    private ExcelHeadDto sniffing2003L(InputStream inputStream,TreasureFileEntity treasureFile){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(Workbook workbook = new HSSFWorkbook(inputStream)) {
            Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());

            List<TreasureRuleTransformEntity> fileTransformList = super.queryRules( "江苏");

            for (TreasureRuleTransformEntity treasureRuleTransformEntity : fileTransformList) {
                Map<String, String> ruleDict = treasureRuleTransformEntity.getRuleDict();
                List<String> needHeader = ruleDict.values().stream()
                        .filter(item -> !item.isEmpty())
                        .toList();

                Map<String, Integer> excelHeadMap = new HashMap<>();
                List<String> excelHeader = new ArrayList<>();
                int startCell = -1;
                boolean isStart = false;
                int number = 0;
                Map<String, String> constants = new HashMap<>();

                // 3. 统一处理HSSF/XSSF的行遍历
                Iterator<Row> rowIterator;

                int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
                rowIterator = new Iterator<Row>() {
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


                while (rowIterator.hasNext()) {
                    Row row = rowIterator.next();
                    int i = row.getRowNum();

                    if (TransactionExcelUtils.isRowEmpty(row)) {
                        continue;
                    }

                    // 4. 读取当前行的单元格值
                    List<String> rowList = new ArrayList<>();
                    for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
                        Cell cell = row.getCell(cellNum);
                        if (cell != null) {
                            rowList.add(cell.getStringCellValue());
                        }
                    }

                    if (isStart) {
                        if (excelHeader.size() != rowList.size()) {
                            break;
                        }
                        for (int j = 0; j < rowList.size(); j++) {
                            constants.put(excelHeader.get(j), rowList.get(j));
                        }
                        isStart = false;
                    }

                    // 5. 匹配当前行与规则中的列名
                    List<String> difference = rowList.stream()
                            .filter(needHeader::contains)
                            .toList();
                    number += difference.size();

                    double matchingDegree = (double) difference.size() / needHeader.size();

                    if (startCell > -1 && matchingDegree > 0) {
                        startCell = i;
                        excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                        Map<String, Integer> excelHeadMap1 = excelHeadMap;
                        int j = 100;
                        for (Map.Entry<String, String> entry : constants.entrySet()) {
                            excelHeadMap1.put(entry.getKey(), j++);
                        }

                        caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1);

                        if (number + 1 == needHeader.size() || number == needHeader.size()) {
                            excelHeadDto.setExcelHeadMap(excelHeadMap);
                            excelHeadDto.setConstantHeadMap(constants);
                            excelHeadDto.setStartCell(startCell);
                            excelHeadDto.setIsMatch(true);
                            excelHeadDto.setRuleName(treasureRuleTransformEntity.getName());
                            caffeineUtils.put(CaffeineConstants.ADAPTER +treasureFile.getId(),CaffeineConstants.JIANGSU);
                            caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                            inputStream.close(); // 手动关闭资源
                            return excelHeadDto;
                        }
                        inputStream.close(); // 手动关闭资源
                        return null;
                    }

                    if (startCell == -1 && matchingDegree > 0) {
                        startCell = i;
                        excelHeader = rowList;
                        isStart = true;
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    private ExcelHeadDto sniffing2007U(InputStream inputStream,TreasureFileEntity treasureFile){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(ReadableWorkbook workbook=new ReadableWorkbook(inputStream)){
            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse(null);

            List<TreasureRuleTransformEntity> fileTransformList = super.queryRules( "江苏");

            for (TreasureRuleTransformEntity treasureRuleTransformEntity : fileTransformList) {
                Map<String, String> ruleDict = treasureRuleTransformEntity.getRuleDict();
                List<String> needHeader = ruleDict.values().stream()
                        .filter(item -> !item.isEmpty())
                        .toList();

                Map<String, Integer> excelHeadMap = new HashMap<>();
                List<String> excelHeader = new ArrayList<>();
                int startCell = -1;
                boolean isStart = false;
                int number = 0;
                Map<String, String> constants = new HashMap<>();

                // 3. 统一处理HSSF/XSSF的行遍历
                Iterator<org.dhatim.fastexcel.reader.Row> rowIterator=sheet.read().iterator();




                while (rowIterator.hasNext()) {
                    org.dhatim.fastexcel.reader.Row row = rowIterator.next();
                    int i = row.getRowNum();

                    if (TransactionExcelUtils.isRowEmpty(row)) {
                        continue;
                    }

                    // 4. 读取当前行的单元格值
                    // 4. 读取当前行的单元格值
                    List<String> rowList = new ArrayList<>();
                    for (int cellNum = 0; cellNum < row.getCellCount(); cellNum++) {
                        org.dhatim.fastexcel.reader.Cell cell = row.getCell(cellNum);
                        if (cell != null) {
                            // 修复：安全地处理不同类型的单元格
                            rowList.add(cell.getText());
                        } else {
                            rowList.add("");
                        }
                    }


                    if (isStart) {
                        if (excelHeader.size() != rowList.size()) {
                            break;
                        }
                        for (int j = 0; j < rowList.size(); j++) {
                            constants.put(excelHeader.get(j), rowList.get(j));
                        }
                        isStart = false;
                    }

                    // 5. 匹配当前行与规则中的列名
                    List<String> difference = rowList.stream()
                            .filter(needHeader::contains)
                            .toList();
                    number += difference.size();

                    double matchingDegree = (double) difference.size() / needHeader.size();

                    if (startCell > -1 && matchingDegree > 0) {
                        startCell = i;
                        excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                        Map<String, Integer> excelHeadMap1 = excelHeadMap;
                        int j = 100;
                        for (Map.Entry<String, String> entry : constants.entrySet()) {
                            excelHeadMap1.put(entry.getKey(), j++);
                        }

                        caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1);

                        if (number + 1 == needHeader.size() || number == needHeader.size()) {
                            excelHeadDto.setExcelHeadMap(excelHeadMap);
                            excelHeadDto.setConstantHeadMap(constants);
                            excelHeadDto.setStartCell(startCell);
                            excelHeadDto.setIsMatch(true);
                            excelHeadDto.setRuleName(treasureRuleTransformEntity.getName());
                            caffeineUtils.put(CaffeineConstants.ADAPTER +treasureFile.getId(),CaffeineConstants.JIANGSU);
                            caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                            inputStream.close(); // 手动关闭资源
                            return excelHeadDto;
                        }
                        inputStream.close(); // 手动关闭资源
                        return null;
                    }

                    if (startCell == -1 && matchingDegree > 0) {
                        startCell = i;
                        excelHeader = rowList;
                        isStart = true;
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }


    public ExcelHeadDto sniffing(TreasureFileEntity treasureFile) throws IOException {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        // 1. 读取Excel文件
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();

        if(EXCEL_2003L.equals(fileType)){
          excelHeadDto=sniffing2003L(inputStream,treasureFile);
        }else if(EXCEL_2007U.equals(fileType)){
            excelHeadDto=sniffing2007U(inputStream,treasureFile);
        }
        inputStream.close(); // 确保资源释放
        return excelHeadDto;
    }


    @Override
    public boolean matchTemplate(TreasureFileEntity treasureFile) throws IOException {
        // 1. 获取Excel头信息
        ExcelHeadDto excelHeadDto = sniffing(treasureFile);
        if (ObjectUtil.isNull(excelHeadDto)) {
            return false;
        }
        return true;

//        // 2. 获取匹配的规则配置
//        TreasureRuleTransformEntity matchedRule = super.getMatchedRule(excelHeadDto, "江苏");
//        if (matchedRule == null) {
//            return null;
//        }
//
//        // 3. 构建列映射关系
//        Map<String, String> ruleMap = matchedRule.getRuleDict();
//        Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(
//                ruleMap,
//                excelHeadDto.getExcelHeadMap()
//        );
//
//        // 4. 读取Excel数据并转换
//        try (InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())) {
//            List<TreasureTransactionEntity> transactionList = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(
//                    inputStream,
//                    treasureFile.getFileName(),
//                    dictReflectMap,
//                    excelHeadDto.getStartCell(),
//                    null
//            );
//
//            // 5. 填充账户信息
//            fillAccountInfo(transactionList, ruleMap, excelHeadDto.getConstantHeadMap());
//
//            return transactionList;
    }


    /**
     * 填充账户信息到交易数据中
     */
    public void fillAccountInfo(
            List<TreasureTransactionEntity> transactionList,
            Map<String, String> ruleMap,
            Map<String, String> constantMap
    ) {
        String nameKey = ruleMap.get(TreasureTransformRuleConstants.NAME);
        String countKey = ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT);

        String accountName = ObjectUtil.isNotEmpty(nameKey) ? constantMap.get(nameKey) : null;
        String accountNumber = ObjectUtil.isNotEmpty(countKey) ? constantMap.get(countKey) : null;

        transactionList.forEach(item -> {
            item.setName(accountName);
            item.setCurrentCount(accountNumber);
        });
    }

}
