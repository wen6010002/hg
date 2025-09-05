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
 * 深圳农商银行
 */
@Order(2)
@Service
public class ShenZhenNongShangFileTemplateAdapter extends BankStreamTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;


    public ExcelHeadDto sniffing2003L(TreasureFileEntity treasureFile,InputStream inputStream)  {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(Workbook workbook = new HSSFWorkbook(inputStream)){
            Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
            List<TreasureRuleTransformEntity> fileTransformList =
                    treasureRuleTransformService.list().stream().filter(item -> item.getName().equals("地方-深圳农商银行")).collect(Collectors.toList());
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
                    caffeineUtils.put("head"+treasureFile.getId(),excelHeadMap1);
                    if (number+1==needHeader.size()){
                        excelHeadDto.setExcelHeadMap(excelHeadMap);
                        excelHeadDto.setConstantHeadMap(constants);
                        excelHeadDto.setStartCell(startCell);
                        excelHeadDto.setIsMatch(true);
                        caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.SHENZHEN_NONGSHANG);
                        caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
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
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public ExcelHeadDto sniffing2007U(TreasureFileEntity treasureFile,InputStream inputStream)  {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        try(ReadableWorkbook workbook = new ReadableWorkbook(inputStream)){
            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse( null);
            List<TreasureRuleTransformEntity> fileTransformList =
                    treasureRuleTransformService.list().stream().filter(item -> item.getName().equals("地方-深圳农商银行")).collect(Collectors.toList());
            //怎么读取rule json字符串的key value
            Map<String, String> ruleDict = fileTransformList.get(0).getRuleDict();
            //获取所有的value 然后与读取的excel进行匹配
            Map<String,Integer> excelHeadMap=new HashMap<>();
            List<String> needHeader = ruleDict.values().stream().filter(item->!item.equals("")).collect(Collectors.toList());
            int startCell = -1;
            //记录匹配个数
            int number=0;

            Iterator<org.dhatim.fastexcel.reader.Row> iterator = sheet.read().iterator();
            Map<String,String> constants = new HashMap<>();
            while(iterator.hasNext()){
                org.dhatim.fastexcel.reader.Row row = iterator.next();
                int i=row.getRowNum();
                if(TransactionExcelUtils.isRowEmpty(row)){
                    continue; // 跳过本次循环，不执行以下代码
                }
                List<String> rowList = new ArrayList<>();
                for (int cellNum = 0; cellNum < row.getCellCount(); cellNum++){
                    if (ObjectUtil.isNotNull(row.getCell(cellNum))){
                        String[] splits = row.getCell(cellNum).getText().split("：");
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
                    caffeineUtils.put("head"+treasureFile.getId(),excelHeadMap1);
                    if (number+1==needHeader.size()){
                        excelHeadDto.setExcelHeadMap(excelHeadMap);
                        excelHeadDto.setConstantHeadMap(constants);
                        excelHeadDto.setStartCell(startCell);
                        excelHeadDto.setIsMatch(true);
                        caffeineUtils.put(CaffeineConstants.ADAPTER+treasureFile.getId(),CaffeineConstants.SHENZHEN_NONGSHANG);
                        caffeineUtils.put(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId(),excelHeadDto);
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
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    private ExcelHeadDto sniffing(TreasureFileEntity treasureFile) throws IOException {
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

    @Override
    public boolean matchTemplate(TreasureFileEntity treasureFile) throws Exception {
        ExcelHeadDto excelHeadDto = sniffing(treasureFile);
        if (ObjectUtil.isNull(excelHeadDto)){
            return false;
        }
        return true;
        //获取ruleMap
//        List<TreasureRuleTransformEntity> fileTransformList =
//                treasureRuleTransformService.list().stream().filter(item -> item.getName().equals("地方-深圳农商银行")).toList();
////        Map<String, Object> ruleMap = JsonUtils.jsonToMap(fileTransformList.get(0).getRule());
//
//         Map<String, String> ruleMap = fileTransformList.getFirst().getRuleDict();
//
//        Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());
//        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//        List<TreasureTransactionEntity> transactionInfoList = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream, treasureFile.getFileName(), dictReflectMap, excelHeadDto.getStartCell(),null);
//
//        //取出账户名和当前账号
//        String name = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
//        String currentCount = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));
//
//        //将name和currentCount进行批量填充
//        transactionInfoList.forEach(item -> {
//            item.setName(name);
//            item.setCurrentCount(currentCount);
//        });
//        return transactionInfoList;
    }
}
