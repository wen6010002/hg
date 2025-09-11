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
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2003L;
import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2007U;


/**
 * 地方-广东南粤银行
 */
@Order(7)
@Service
public class NanYueAdapter extends BankStreamTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;

    public ExcelHeadDto sniffing2003L(TreasureFileEntity treasureFile,InputStream inputStream){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(Workbook workbook = new HSSFWorkbook(inputStream)){
            Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());

            // 获取匹配的规则列表
            List<TreasureRuleTransformEntity> fileTransformList = treasureRuleTransformService.list().stream()
                    .filter(item -> item.getName().equals("地方-广东南粤银行"))
                    .collect(Collectors.toList());

            if (fileTransformList.isEmpty()) {
                return null; // 没有找到匹配的规则
            }

            Map<String, String> ruleDict = fileTransformList.get(0).getRuleDict();
            Map<String, Integer> excelHeadMap = new HashMap<>();
            List<String> needHeader = ruleDict.values().stream()
                    .filter(item -> !item.equals(""))
                    .collect(Collectors.toList());
            int startCell = -1;
            int number = 0;
            Map<String, String> constants = new HashMap<>();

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
                if (TransactionExcelUtils.isRowEmpty(row)) {
                    continue; // 跳过空行
                }

                List<String> rowList = processRow(row);
                List<String> difference = getDifference(rowList, needHeader);
                number += difference.size();

                double matchingDegree = calculateMatchingDegree(difference, needHeader);

                if (matchingDegree > 0.5) {
                    startCell = row.getRowNum();
                    excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                    updateExcelHeadMapWithConstants(excelHeadMap, constants);

                    caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap);

                    if (number + 3 == needHeader.size()) {
                        excelHeadDto.setExcelHeadMap(excelHeadMap);
                        excelHeadDto.setConstantHeadMap(constants);
                        excelHeadDto.setStartCell(startCell);
                        excelHeadDto.setIsMatch(true);
                        caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.NANYUE);
                        caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                        return excelHeadDto;
                    } else {
                        return null;
                    }
                }

                if (matchingDegree > 0 && matchingDegree < 0.5) {
                    startCell = row.getRowNum();
                    matchHeadersAndConstants(difference, rowList, constants);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }


    public ExcelHeadDto sniffing2007U(TreasureFileEntity treasureFile,InputStream inputStream){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(ReadableWorkbook workbook = new ReadableWorkbook(inputStream)){
            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse( null);

            // 获取匹配的规则列表
            List<TreasureRuleTransformEntity> fileTransformList = treasureRuleTransformService.list().stream()
                    .filter(item -> item.getName().equals("地方-广东南粤银行"))
                    .collect(Collectors.toList());

            if (fileTransformList.isEmpty()) {
                return null; // 没有找到匹配的规则
            }

            Map<String, String> ruleDict = fileTransformList.get(0).getRuleDict();
            Map<String, Integer> excelHeadMap = new HashMap<>();
            List<String> needHeader = ruleDict.values().stream()
                    .filter(item -> !item.equals(""))
                    .collect(Collectors.toList());
            int startCell = -1;
            int number = 0;
            Map<String, String> constants = new HashMap<>();

            Iterator<org.dhatim.fastexcel.reader.Row> iterator = sheet.read().iterator();
            while (iterator.hasNext()) {
                org.dhatim.fastexcel.reader.Row row = iterator.next();
                if (TransactionExcelUtils.isRowEmpty(row)) {
                    continue; // 跳过空行
                }

                List<String> rowList = processRow(row);
                List<String> difference = getDifference(rowList, needHeader);
                number += difference.size();

                double matchingDegree = calculateMatchingDegree(difference, needHeader);

                if (matchingDegree > 0.5) {
                    startCell = row.getRowNum();
                    excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                    updateExcelHeadMapWithConstants(excelHeadMap, constants);

                    caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap);

                    if (number + 3 == needHeader.size()) {
                        excelHeadDto.setExcelHeadMap(excelHeadMap);
                        excelHeadDto.setConstantHeadMap(constants);
                        excelHeadDto.setStartCell(startCell);
                        excelHeadDto.setIsMatch(true);
                        caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.NANYUE);
                        caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                        return excelHeadDto;
                    } else {
                        return null;
                    }
                }

                if (matchingDegree > 0 && matchingDegree < 0.5) {
                    startCell = row.getRowNum();
                    matchHeadersAndConstants(difference, rowList, constants);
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
            excelHeadDto=sniffing2003L(treasureFile,inputStream);
        }else if(EXCEL_2007U.equals(fileType)){
            excelHeadDto=sniffing2007U(treasureFile,inputStream);
        }
        inputStream.close(); // 确保资源释放
        return excelHeadDto;
    }

    private List<String> processRow(Row row) {
        List<String> rowList = new ArrayList<>();
        for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
            Cell cell = row.getCell(cellNum);
            if (ObjectUtil.isNotNull(cell)) {
                String[] splits = cell.getStringCellValue().split("：");
                Collections.addAll(rowList, splits);
            }
        }
        return rowList;
    }

    private List<String> processRow(org.dhatim.fastexcel.reader.Row row) {
        List<String> rowList = new ArrayList<>();
        for (int cellNum = 0; cellNum < row.getCellCount(); cellNum++) {
            org.dhatim.fastexcel.reader.Cell cell = row.getCell(cellNum);
            if (ObjectUtil.isNotNull(cell)) {
                String[] splits = cell.getText().split("：");
                Collections.addAll(rowList, splits);
            }
        }
        return rowList;
    }

    private List<String> getDifference(List<String> rowList, List<String> needHeader) {
        return rowList.stream()
                .filter(needHeader::contains)
                .collect(Collectors.toList());
    }

    private double calculateMatchingDegree(List<String> difference, List<String> needHeader) {
        return (double) difference.size() / needHeader.size();
    }

    private void updateExcelHeadMapWithConstants(Map<String, Integer> excelHeadMap, Map<String, String> constants) {
        int j = 100;
        for (Map.Entry<String, String> entry : constants.entrySet()) {
            excelHeadMap.put(entry.getKey(), j++);
        }
    }

    private void matchHeadersAndConstants(List<String> difference, List<String> rowList, Map<String, String> constants) {
        for (String constant : difference) {
            for (int j = 0; j < rowList.size() - 1; j++) {
                if (constant.equals(rowList.get(j))) {
                    constants.put(constant, rowList.get(j + 1));
                    break;
                }
            }
        }
    }

   /* private ExcelHeadDto sniffing2(TreasureFileEntity treasureFile) throws IOException {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        // 1.读取到 excel表格
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());

        Workbook workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
        Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
        List<TreasureRuleTransformEntity> fileTransformList =
                treasureRuleTransformService.list().stream().filter(item -> item.getName().equals("地方-广东南粤银行")).collect(Collectors.toList());
        //怎么读取rule json字符串的key value
        Map<String, String> ruleDict = fileTransformList.get(0).getRuleDict();
        //获取所有的value 然后与读取的excel进行匹配
        Map<String,Integer> excelHeadMap=new HashMap<>();
        List<String> needHeader = ruleDict.values().stream().filter(item->!item.equals("")).collect(Collectors.toList());
        int startCell = -1;
        //记录匹配个数
        int number=0;

        Iterator<Row> iterator = sheet.iterator();
        Map<String,String> constants = new HashMap<>();
        while(iterator.hasNext()){
            Row row = iterator.next();
            int i=row.getRowNum();
            if(TransactionExcelUtils.isRowEmpty(row)){
                continue; // 跳过本次循环，不执行以下代码
            }
            List<String> rowList = new ArrayList<>();
            for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++){
                if (ObjectUtil.isNotNull(row.getCell(cellNum))){
                    String[] splits = row.getCell(cellNum).getStringCellValue().split("：");
                    for (String split: splits) {
                        rowList.add(split);
                    }
                }
            }
            // 取交集
            List<String> difference = rowList.stream()
                    .filter(header -> needHeader.contains(header))
                    .collect(Collectors.toList());
            number+=difference.size();
            // 判断匹配度
            // 3. 对每行进行逐个匹配
            double matchingDegree =  (double) difference.size() / needHeader.size();
            // 4. 匹配度大于xx% 获取该行的行数 存储起来
            if(matchingDegree > 0.5){
                // 获取最后一行
                startCell=i;
                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);
                //将constants拼接到excelHeadMap中
                //将excelHead赋值给excelHeadMap1
                Map<String,Integer> excelHeadMap1=excelHeadMap;
                int j=100;
                for (Map.Entry<String, String> stringStringEntry : constants.entrySet()) {
                    excelHeadMap1.put(stringStringEntry.getKey(),j++);
                }
                //存到本地缓存里面
                caffeineUtils.put("head"+treasureFile.getId(),excelHeadMap1.keySet());
                if (number+3==needHeader.size()){
                    excelHeadDto.setExcelHeadMap(excelHeadMap);
                    excelHeadDto.setConstantHeadMap(constants);
                    excelHeadDto.setStartCell(startCell);
                    excelHeadDto.setIsMatch(true);
                    return excelHeadDto;
                }
                return null;


            }
            if(matchingDegree>0&&matchingDegree<0.5){
                // 记录开始行号
                startCell = i;
                for (String constant : difference) {
                    for (int j = 0; j < rowList.size()-1; j++){
                        if(constant.equals(rowList.get(j))){
                            constants.put(constant,rowList.get(j+1));
                            break;
                        }
                    }
                }
            }

        }
        return null;

    }
*/
    @Override
    public boolean matchTemplate(TreasureFileEntity treasureFile) throws Exception {
        ExcelHeadDto excelHeadDto = sniffing(treasureFile);
//        System.out.println(excelHeadDto);
        if (ObjectUtil.isNull(excelHeadDto)) {
            return false;
        }
        return true;

//        Map<String, String> ruleMap = getRuleMap(treasureFile);
//
//        Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());
//        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//        List<TreasureTransactionEntity> transactionInfoList = readTransactionInfoList(inputStream, treasureFile.getFileName(), dictReflectMap, excelHeadDto.getStartCell());
//
//        // 取出账户名和当前账号
//        String name = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
//        String currentCount = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));
//
//        // 将name和currentCount进行批量填充
//        populateTransactionInfo(transactionInfoList, name, currentCount);
//
//        return transactionInfoList;
    }

    private Map<String, String> getRuleMap(TreasureFileEntity treasureFile) {
        List<TreasureRuleTransformEntity> fileTransformList = treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().equals("地方-广东南粤银行"))
                .toList();

        if (fileTransformList.isEmpty()) {
            throw new RuntimeException("No matching rule found for '地方-广东南粤银行'");
        }

        return fileTransformList.get(0).getRuleDict();
    }

   /* private List<TreasureTransactionEntity> readTransactionInfoList(InputStream inputStream, String fileName, Map<String, List<Integer>> dictReflectMap, int startCell) throws IOException {
        return TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream, fileName, dictReflectMap, startCell, null,);
    }
*/
    private void populateTransactionInfo(List<TreasureTransactionEntity> transactionInfoList, String name, String currentCount) {
        transactionInfoList.forEach(item -> {
            item.setName(name);
            item.setCurrentCount(currentCount);
        });
    }
}
