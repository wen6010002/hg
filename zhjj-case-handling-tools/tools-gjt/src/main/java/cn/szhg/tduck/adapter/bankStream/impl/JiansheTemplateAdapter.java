package cn.szhg.tduck.adapter.bankStream.impl;

import cn.hutool.core.util.ObjectUtil;

import cn.szhg.tduck.adapter.FileTemplateAdapter;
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
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2003L;
import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.EXCEL_2007U;

/**
 * 建设银行模板
 */
@Slf4j
@Order(7)
@Service
public class JiansheTemplateAdapter extends BankStreamTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;

    public ExcelHeadDto sniffing2003L(TreasureFileEntity treasureFile,InputStream inputStream){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        excelHeadDto.setSheetNum(-1);
        try(Workbook workbook = new HSSFWorkbook(inputStream)){
            Sheet sheet=workbook.getSheetAt(treasureFile.getSheetNum());

            // 获取匹配的规则列表
            List<TreasureRuleTransformEntity> fileTransformList = treasureRuleTransformService.list().stream()
                    .filter(item -> item.getName().contains("地方-建设"))
                    .toList();

            for (TreasureRuleTransformEntity transformEntity : fileTransformList) {


                    Map<String, String> ruleDict = transformEntity.getRuleDict();

                    Map<String, Integer> excelHeadMap = new HashMap<>();
                    List<String> needHeader = ruleDict.values().stream()
                            .filter(item -> !item.isEmpty())
                            .collect(Collectors.toList());
                    List<Map<String, String>> constantsList = new ArrayList<>();
                    int startCell = -1;
                    int number = 0;
                    List<Integer> startCellList = new ArrayList<>();

                    if (!(workbook instanceof HSSFWorkbook || workbook instanceof XSSFWorkbook)) {
                        continue; // 不支持的文件类型
                    }

                    Iterator<Row> iterator = sheet.iterator();
                    while (iterator.hasNext()) {
                        Row row = iterator.next();
                        if (TransactionExcelUtils.isRowEmpty(row) || TransactionExcelUtils.countRow(row) != 1) {
                            continue; // 跳过空行或非单单元格行
                        }

                        Map<String, String> constants = processRowForConstants(row, needHeader);
                        if (constants.isEmpty()) {
                            continue; // 没有匹配的头部
                        }

                        number += constants.size();

                        boolean flag = false;
                        while (iterator.hasNext()) {
                            row = iterator.next();
                            if (TransactionExcelUtils.countRow(row) <= 1) {
                                continue; // 跳过空行或非单单元格行
                            }

                            List<String> rowList = getRowValues(row);
                            if (!flag) {
                                List<String> difference = rowList.stream()
                                        .filter(needHeader::contains)
                                        .toList();
                                number += difference.size();
                                flag = true;
                            }

                            if (number + 4 == needHeader.size()) {
                                startCell = row.getRowNum();
                                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                                updateExcelHeadMapWithConstants(excelHeadMap, constants);

                                caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap);
                                excelHeadDto.setExcelHeadMap(excelHeadMap);
                                constantsList.add(constants);
                                startCellList.add(startCell);
                                excelHeadDto.setConstantHeadList(constantsList);
                                excelHeadDto.setStartCellList(startCellList);
                                excelHeadDto.setIsMatch(true);
                                excelHeadDto.setRuleName(transformEntity.getName());
                                caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.JIANGSHE);
                                return excelHeadDto;
                            } else {
                                return null; // 匹配失败
                            }
                        }
                    }

            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }


    public ExcelHeadDto sniffing2007U(TreasureFileEntity treasureFile,InputStream inputStream){
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        excelHeadDto.setSheetNum(-1);
        try(ReadableWorkbook workbook=new ReadableWorkbook(inputStream)){
            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse( null);
            // 获取匹配的规则列表
            List<TreasureRuleTransformEntity> fileTransformList = treasureRuleTransformService.list().stream()
                    .filter(item -> item.getName().contains("地方-建设"))
                    .toList();

            for (TreasureRuleTransformEntity transformEntity : fileTransformList) {
                    Map<String, String> ruleDict = transformEntity.getRuleDict();

                    Map<String, Integer> excelHeadMap = new HashMap<>();
                    List<String> needHeader = ruleDict.values().stream()
                            .filter(item -> !item.isEmpty())
                            .collect(Collectors.toList());
                    List<Map<String, String>> constantsList = new ArrayList<>();
                    int startCell = -1;
                    int number = 0;
                    List<Integer> startCellList = new ArrayList<>();

                    if (!(workbook instanceof ReadableWorkbook)) {
                        continue; // 不支持的文件类型
                    }

                    Iterator<org.dhatim.fastexcel.reader.Row> iterator = sheet.read().iterator();
                    while (iterator.hasNext()) {
                        org.dhatim.fastexcel.reader.Row row = iterator.next();
                        if(!iterator.hasNext()&&excelHeadDto!=null&&excelHeadDto.getSheetNum()!=-1){
                            caffeineUtils.put("head" + treasureFile.getId(),excelHeadMap);
                            caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.JIANGSHE);
                            caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
                            return excelHeadDto;
                        }
                        if (TransactionExcelUtils.isRowEmpty(row) || TransactionExcelUtils.countRow(row) != 1) {
                            continue; // 跳过空行或非单单元格行
                        }

                        Map<String, String> constants = processRowForConstants(row, needHeader);
                        if (constants.isEmpty()) {
                            continue; // 没有匹配的头部
                        }



                        number += constants.size();

                        boolean flag = false;
                        while (iterator.hasNext()) {
                            row = iterator.next();
                            if (TransactionExcelUtils.countRow(row) <= 1) {
                                continue; // 跳过空行或非单单元格行
                            }

                            List<String> rowList = getRowValues(row);
                            if (!flag) {
                                List<String> difference = rowList.stream()
                                        .filter(needHeader::contains)
                                        .toList();
                                number += difference.size();
                                flag = true;
                            }

                            if(number + 4 == needHeader.size()){
                                startCell = row.getRowNum();
                                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);

                                updateExcelHeadMapWithConstants(excelHeadMap, constants);

                                caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap);
                                excelHeadDto.setExcelHeadMap(excelHeadMap);
                                constantsList.add(constants);
                                startCellList.add(startCell);
                                excelHeadDto.setConstantHeadList(constantsList);
                                excelHeadDto.setStartCellList(startCellList);
                                excelHeadDto.setSheetNum(treasureFile.getSheetNum());
                                excelHeadDto.setIsMatch(true);
                                excelHeadDto.setRuleName(transformEntity.getName());
                            }else{
                                if(excelHeadDto!=null){
                                    break;
                                }
                                return null;
                            }

                            if(iterator.hasNext()){
                                number=0;
                                break;
                            }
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
            excelHeadDto=sniffing2003L(treasureFile,inputStream);
        }else if(EXCEL_2007U.equals(fileType)){
            excelHeadDto=sniffing2007U(treasureFile,inputStream);
        }
        inputStream.close(); // 确保资源释放
        return excelHeadDto;
    }

    /**
     * 处理Excel行数据，提取常量信息到Map中。
     *
     * @param row 行数据对象，包含需要处理的单元格
     * @param needHeader 需要匹配的头部名称列表
     * @return 包含常量键值对的Map，如果没有匹配项则返回空Map
     */
    private Map<String, String> processRowForConstants(Row row, List<String> needHeader) {
        // 1. 初始化常量Map和获取单元格值
        // 从第一列获取字符串值，用于后续解析
        Map<String, String> constants = new HashMap<>();
        String str = row.getCell(0).getStringCellValue();
        if (!str.contains(":") || (str.contains(":") && str.split(":").length < 4)) {
            return constants; // 跳过不符合条件的字符串
        }

        // 2. 拆分字符串并转换为列表
        // 将字符串按中文逗号和冒号分隔，转换为字符串列表
        List<String> constantsLists = new ArrayList<>();
        String[] split1 = str.split("，");
        for (String s : split1) {
            String[] split2 = s.split(":");
            constantsLists.addAll(Arrays.asList(split2));
        }

        // 3. 过滤出需要的头部信息
        // 从列表中筛选出在needHeader中存在的项
        List<String> difference = constantsLists.stream()
                .filter(needHeader::contains)
                .toList();
        if (difference.isEmpty()) {
            return constants; // 没有匹配的头部
        }

        // 4. 构建最终的常量Map
        // 根据匹配的头部和后续值构建键值对
        for (String constant : difference) {
            for (int j = 0; j < constantsLists.size() - 1; j++) {
                if (constant.equals(constantsLists.get(j))) {
                    constants.put(constant, constantsLists.get(j + 1));
                    break;
                }
            }
        }

        return constants;
    }

    private Map<String, String> processRowForConstants(org.dhatim.fastexcel.reader.Row row, List<String> needHeader) {
        // 1. 初始化常量Map和获取单元格值
        // 从第一列获取字符串值，用于后续解析
        Map<String, String> constants = new HashMap<>();
        String str = row.getCell(0).getText();
        if (!str.contains(":") || (str.contains(":") && str.split(":").length < 4)) {
            return constants; // 跳过不符合条件的字符串
        }

        // 2. 拆分字符串并转换为列表
        // 将字符串按中文逗号和冒号分隔，转换为字符串列表
        List<String> constantsLists = new ArrayList<>();
        String[] split1 = str.split("，");
        for (String s : split1) {
            String[] split2 = s.split(":");
            constantsLists.addAll(Arrays.asList(split2));
        }

        // 3. 过滤出需要的头部信息
        // 从列表中筛选出在needHeader中存在的项
        List<String> difference = constantsLists.stream()
                .filter(needHeader::contains)
                .toList();
        if (difference.isEmpty()) {
            return constants; // 没有匹配的头部
        }

        // 4. 构建最终的常量Map
        // 根据匹配的头部和后续值构建键值对
        for (String constant : difference) {
            for (int j = 0; j < constantsLists.size() - 1; j++) {
                if (constant.equals(constantsLists.get(j))) {
                    constants.put(constant, constantsLists.get(j + 1));
                    break;
                }
            }
        }

        return constants;
    }

    private void updateExcelHeadMapWithConstants(Map<String, Integer> excelHeadMap, Map<String, String> constants) {
        int j = 100;
        for (Map.Entry<String, String> entry : constants.entrySet()) {
            excelHeadMap.put(entry.getKey(), j++);
        }
    }

    private List<String> getRowValues(org.dhatim.fastexcel.reader.Row row) {
        List<String> rowList = new ArrayList<>();
        for (int cellNum = 0; cellNum < row.getCellCount(); cellNum++) {
            org.dhatim.fastexcel.reader.Cell cell = row.getCell(cellNum);
            if (cell != null) {
                rowList.add(cell.getText());
            }
        }
        return rowList;
    }

    private List<String> getRowValues(Row row) {
        List<String> rowList = new ArrayList<>();
        for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
            Cell cell = row.getCell(cellNum);
            if (cell != null) {
                rowList.add(cell.getStringCellValue());
            }
        }
        return rowList;
    }
//    public ExcelHeadDto sniffing2(TreasureFileEntity treasureFile) throws IOException {
//        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
//        // 1.读取到 excel表格
//        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//        Workbook workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
////        Sheet sheet = StringUtils.isNotBlank(sheetName) ? workbook.getSheet(sheetName) : workbook.getSheetAt(0);
//        Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
//        System.out.println(treasureRuleTransformService);
//        List<TreasureRuleTransformEntity> fileTransformList =
//                treasureRuleTransformService.list().stream().filter(item -> {
//                    System.out.println(item);
//                    return  item.getName().contains("地方-建设");}).collect(Collectors.toList());
//        //怎么读取rule json字符串的key value
//        //遍历fileTransformList
//        for (int k =0; k< fileTransformList.size(); k++) {
//            Map<String, String> ruleDict = fileTransformList.get(k).getRuleDict();
//
//            //获取所有的value 然后与读取的excel进行匹配
//            Map<String,Integer> excelHeadMap=new HashMap<>();
//            List<String> needHeader = ruleDict.values().stream().filter(item->!item.equals("")).collect(Collectors.toList());
//            List<String> excelHeader = new ArrayList<>();
//            List<Map<String,String>> constantsList=new ArrayList<>();
//            int startCell = -1;
//            boolean isStart=false;
//            //记录匹配个数
//            int number=0;
//            List<Integer> startCellList = new ArrayList<>();
//            //判断2003还是2007
//            if (workbook instanceof HSSFWorkbook){
//                int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
//                int i;
//                for ( i=0;i<physicalNumberOfRows;i++) {
//                    Row row = sheet.getRow(i);
//
//                    if (TransactionExcelUtils.isRowEmpty(row)) {
//                        continue; // 跳过本次循环，不执行以下代码
//                    }
//                    //当一行只有一个单元格有内容也要continue；
//                    if(TransactionExcelUtils.countRow(row)==1){
//
//                        String str = row.getCell(0).getStringCellValue();
//                        if (!str.contains("：")||(str.contains(":")&&str.split(":").length<4)){
//                            continue;
//                        }
//                        Map<String,String> constants = new HashMap<>();
//                        List<String> constantsLists=new ArrayList<>();
//                        String[] split1 = str.split("，");
//                        for (String s : split1) {
//                            String[] split2 = s.split(":");
//                            for (String s1 : split2){
//                                constantsLists.add(s1);
//                            }
//                        }
//                        // 取交集
//                        List<String> difference = constantsLists.stream()
//                                .filter(header -> needHeader.contains(header))
//                                .collect(Collectors.toList());
//                        if (difference.size()>0){
//                            number+=difference.size();
//                            for (String constant : difference) {
//                                for (int j = 0; j < constantsLists.size() - 1; j++) {
//                                    if (constant.equals(constantsLists.get(j))) {
//                                        //判断
//                                        constants.put(constant, constantsLists.get(j + 1));
//                                        break;
//                                    }
//                                }
//                            }
//                        }
//                        boolean flag=false;
//                        while(i<physicalNumberOfRows){
//                            i++;
//                            List<String> rowList = new ArrayList<>();
//                            row = sheet.getRow(i);
//                            if (TransactionExcelUtils.countRow(row)<=1){
//                                continue;
//                            }
//                            for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
//                                if (ObjectUtil.isNotNull(row.getCell(cellNum)))
//                                    rowList.add(row.getCell(cellNum).getStringCellValue());
//                            }
//                            if (!flag){
//                                // 取交集
//                                difference = rowList.stream()
//                                        .filter(header -> needHeader.contains(header))
//                                        .collect(Collectors.toList());
//                                number += difference.size();
//                                flag=true;
//                            }
//                            if(number+1==needHeader.size()){
//                                startCell = i;
//                                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);
//                                //将constants拼接到excelHeadMap中
//                                //将excelHead赋值给excelHeadMap1
//                                Map<String, Integer> excelHeadMap1 = excelHeadMap;
//                                int j = 100;
//                                for (Map.Entry<String, String> stringStringEntry : constants.entrySet()) {
//                                    excelHeadMap1.put(stringStringEntry.getKey(), j++);
//                                }
//                                //存到本地缓存里面
//                                caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1.keySet());
//                                excelHeadDto.setExcelHeadMap(excelHeadMap);
//                                constantsList.add(constants);
//                                startCellList.add(startCell);
//                                excelHeadDto.setConstantHeadList(constantsList);
//                                excelHeadDto.setStartCellList(startCellList);
//
//                                excelHeadDto.setIsMatch(true);
//                                excelHeadDto.setRuleName(fileTransformList.get(k).getName());
//                                break;
//                            }
//                            else{
//                                return null;
//                            }
//
//                        }
//
//                    }
//
//                }
//            }
//            else{
//                int i=-1;
//                Iterator<Row> iterator = sheet.iterator();
//                while(iterator.hasNext()){
//                    Row row = iterator.next();
//                    i++;
//                    if (TransactionExcelUtils.isRowEmpty(row)) {
//                        continue; // 跳过本次循环，不执行以下代码
//                    }
//
//                    //当一行只有一个单元格有内容也要continue；
//                    if(TransactionExcelUtils.countRow(row)==1){
//
//                        String str = row.getCell(0).getStringCellValue();
//                        if (!str.contains(":")||(str.contains(":")&&str.split(":").length<4)){
//                            continue;
//                        }
//                        List<String> constantsLists=new ArrayList<>();
//                        Map<String, String> constants = new HashMap<>();
//                        number=0;
//                        String[] split1 = str.split("，");
//                        for (String s : split1) {
//                            String[] split2 = s.split(":");
//                            for(String s1 : split2){
//                                constantsLists.add(s1);
//                            }
//                        }
//                        // 取交集
//                        List<String> difference = constantsLists.stream()
//                                .filter(header -> needHeader.contains(header))
//                                .collect(Collectors.toList());
//                        if (difference.size()>0){
//                            number+=difference.size();
//                            for (String constant : difference) {
//                                for (int j = 0; j < constantsLists.size() - 1; j++) {
//                                    if (constant.equals(constantsLists.get(j))) {
//                                        //判断
//                                        constants.put(constant, constantsLists.get(j + 1));
//                                        break;
//                                    }
//                                }
//                            }
//                        }
//                        boolean flag=false;
//                        while(iterator.hasNext()){
//                            i++;
//                            List<String> rowList = new ArrayList<>();
//                            row=iterator.next();
//                            if (TransactionExcelUtils.countRow(row)<=1){
//                                continue;
//                            }
//                            for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
//                                if (ObjectUtil.isNotNull(row.getCell(cellNum)))
//                                    rowList.add(row.getCell(cellNum).getStringCellValue());
//                            }
//                            if (!flag){
//                                // 取交集
//                                difference = rowList.stream()
//                                        .filter(header -> needHeader.contains(header))
//                                        .collect(Collectors.toList());
//                                number += difference.size();
//                                flag=true;
//                            }
//                            if(number+4==needHeader.size()){
//                                startCell = i;
//                                excelHeadMap = TransactionExcelUtils.getStringIntegerMap(excelHeadMap, row);
//                                //将constants拼接到excelHeadMap中
//                                //将excelHead赋值给excelHeadMap1
//                                Map<String, Integer> excelHeadMap1 = excelHeadMap;
//                                int j = 100;
//                                for (Map.Entry<String, String> stringStringEntry : constants.entrySet()) {
//                                    excelHeadMap1.put(stringStringEntry.getKey(), j++);
//                                }
//                                //存到本地缓存里面
//                                caffeineUtils.put("head" + treasureFile.getId(), excelHeadMap1.keySet());
//                                excelHeadDto.setExcelHeadMap(excelHeadMap);
//                                constantsList.add(constants);
//                                startCellList.add(startCell);
//                                excelHeadDto.setConstantHeadList(constantsList);
//                                excelHeadDto.setStartCellList(startCellList);
//                                excelHeadDto.setIsMatch(true);
//                                excelHeadDto.setRuleName(fileTransformList.get(k).getName());
//                                break;
//
//                            }else{
//                                return null;
//                            }
//
//
//                        }
//
//                    }
//
//                }
//
//            }
//            if (ObjectUtil.isNotNull(excelHeadDto)){
//                return excelHeadDto;
//            }
//
//        }
//        return null;
//
//    }

//    @Override
//    public List<TreasureTransactionEntity> exportTemplate(TreasureFileEntity treasureFile) throws IOException {
//             ExcelHeadDto excelHeadDto =sniffing(treasureFile);
//             if (ObjectUtil.isNull(excelHeadDto)){
//                 return null;
//             }
//             //获取ruleMap
//             List<TreasureRuleTransformEntity> fileTransformList =
//                     treasureRuleTransformService.list().stream().filter(item -> item.getName().equals(excelHeadDto.getRuleName())).collect(Collectors.toList());
//             if (ObjectUtil.isNull(fileTransformList)||fileTransformList.size()==0){
//                 return null;
//             }
//             Map<String, String> ruleMap = fileTransformList.get(0).getRuleDict();
//             Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());
//
//             InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//             List<TreasureTransactionEntity> transactionEntityLists=new ArrayList<>();
//             Integer startCell = excelHeadDto.getStartCellList().get(0);
//             List<TreasureTransactionEntity> transactionInfoList;
//             transactionInfoList= TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream, treasureFile.getFileName(), dictReflectMap, startCell,null);
//             int size=transactionEntityLists.size();
//             int len=transactionInfoList.size();
//             for (int i = 0; i < excelHeadDto.getStartCellList().size(); i++){
//                 startCell=excelHeadDto.getStartCellList().get(i);
//                 Integer endCell=null;
//                 if (i<excelHeadDto.getConstantHeadList().size()-1){
//                     endCell=excelHeadDto.getStartCellList().get(i+1);
//
//                 }else{
//                     endCell=len;
//                 }
//                 //取出账户名和当前账号
//                 String name = excelHeadDto.getConstantHeadList().get(i).get(ruleMap.get(TreasureTransformRuleConstants.NAME));
//                 String currentCount = excelHeadDto.getConstantHeadList().get(i).get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));
//                 String currentCard= excelHeadDto.getConstantHeadList().get(i).get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_CARD));
//                 if (currentCard.length()<5){
//                     currentCard="";
//                 }
//                 for(int j=size;j<size+endCell-startCell;j++){
//                     if(ObjectUtil.isNull(transactionInfoList.get(j).getAmount())){
//                         continue;
//                     }
//                     TreasureTransactionEntity treasureTransactionEntity = transactionInfoList.get(j);
//                     treasureTransactionEntity.setName(name);
//                     treasureTransactionEntity.setCurrentCount(currentCount);
//                     treasureTransactionEntity.setCurrentCard(currentCard);
//                     transactionEntityLists.add(treasureTransactionEntity);
//                 }
//                 size+=endCell-startCell;
//             }
//             return transactionEntityLists;
//    }




    @Override
    public boolean matchTemplate(TreasureFileEntity treasureFile) throws IOException {
        // 1. 获取Excel头信息
        ExcelHeadDto excelHeadDto = sniffing(treasureFile);
//        System.out.println(excelHeadDto);
//        System.out.println(1);
        if(excelHeadDto!=null){
            System.out.println(excelHeadDto);
        }
        if (excelHeadDto == null) {
            System.out.println("匹配模版失败");
            return false;
        }
        return true;

//        // 2. 获取规则映射关系
//        List<TreasureRuleTransformEntity> fileTransformList = treasureRuleTransformService.list()
//                .stream()
//                .filter(item -> item.getName().equals(excelHeadDto.getRuleName()))
//                .toList();
//
//        if (fileTransformList.isEmpty()) {
//            return Collections.emptyList();
//        }
//
//        TreasureRuleTransformEntity ruleTransform = fileTransformList.getFirst();
//        Map<String, String> ruleMap = ruleTransform.getRuleDict();
//        Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());
//        List<TreasureTransactionEntity> result = new ArrayList<>();
//        List<TreasureTransactionEntity> transactionInfoLists=new ArrayList<>();
//
//        // 3. 获取输入流并确保关闭
//        try (InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())) {
//            // 4. 读取Excel数据
//            List<TreasureTransactionEntity> transactionInfoList= TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(
//                    inputStream,
//                    treasureFile.getFileName(),
//                    dictReflectMap,
//                    excelHeadDto.getStartCellList().getFirst(),
//                    null
//            );
//
//            if (transactionInfoList.isEmpty()) {
//                return Collections.emptyList();
//            }
//
//            transactionInfoLists.addAll(transactionInfoList);
//
//            // 5. 构建最终结果
//
//            int currentIndex = 0; // 当前处理的交易记录索引
//            List<Map<String, String>> constantHeads = excelHeadDto.getConstantHeadList();
//            List<Integer> startCells = excelHeadDto.getStartCellList();
//
//            for (int i = 0; i < startCells.size(); i++) {
//                Integer startCell = startCells.get(i);
//                Integer endCell = (i < startCells.size() - 1) ? startCells.get(i + 1) : transactionInfoList.size();
//
//                // 处理账户信息（避免重复调用 get(i)）
//                String name = getSafeValue(constantHeads.get(i), ruleMap, TreasureTransformRuleConstants.NAME);
//                String currentCount = getSafeValue(constantHeads.get(i), ruleMap, TreasureTransformRuleConstants.CURRENT_COUNT);
//                String currentCard = getSafeValue(constantHeads.get(i), ruleMap, TreasureTransformRuleConstants.CURRENT_CARD);
//                currentCard = currentCard.length() < 5 ? "" : currentCard;
//
//                // 添加交易记录到结果列表
//                for (int j = currentIndex; j < currentIndex + (endCell - startCell); j++) {
//                    TreasureTransactionEntity entity = transactionInfoList.get(j);
//                    if (entity.getAmount() == null) {
//                        continue; // 跳过金额为空的记录
//                    }
//                    entity.setName(name);
//                    entity.setCurrentCount(currentCount);
//                    entity.setCurrentCard(currentCard);
//                    result.add(entity);
//                }
//                currentIndex += (endCell - startCell);
//            }
//            return result;
//        } catch (IOException e) {
//            log.error("导出模板失败，文件路径：{}", treasureFile.getFilePath(), e);
//            throw e;
//        }
    }

    // 辅助方法：安全获取映射值（避免空指针）
    private String getSafeValue(Map<String, String> head, Map<String, String> ruleMap, String key) {
        String mapKey = ruleMap.get(key);
        return mapKey != null && head.containsKey(mapKey) ? head.get(mapKey) : "";
    }


}
