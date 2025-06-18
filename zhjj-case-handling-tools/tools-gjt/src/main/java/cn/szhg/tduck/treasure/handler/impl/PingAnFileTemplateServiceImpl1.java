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
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;


/**
 * 平安银行文件解析
 */
@Order(5)
@Service

public class PingAnFileTemplateServiceImpl1 implements FileTemplateService {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;

    /**
     * 获取表头
     * @param treasureFile
     * @return
     * @throws IOException
     */

    private ExcelHeadDto sniffing(TreasureFileEntity treasureFile) throws IOException {
        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
        // 1.读取到 excel表格
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
        Workbook workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
        Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
        List<TreasureRuleTransformEntity> fileTransformList =
                treasureRuleTransformService.list().stream().filter(item -> item.getName().contains("地方-平安")).collect(Collectors.toList());

        //怎么读取rule json字符串的key value
        for (TreasureRuleTransformEntity treasureRuleTransformEntity : fileTransformList) {
             Map<String, String> ruleDict = treasureRuleTransformEntity.getRuleDict();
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
                int i= row.getRowNum();
                if(TransactionExcelUtils.isRowEmpty(row)){
                    continue; // 跳过本次循环，不执行以下代码
                }
                List<String> rowList = new ArrayList<>();
                for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++){
                    if (ObjectUtil.isNotNull(row.getCell(cellNum))) {
                        String stringCellValue = row.getCell(cellNum).getStringCellValue();
                        //去掉":"
                        if (stringCellValue.contains("：")){
                            stringCellValue=stringCellValue.replace("：","");
                        }
                        rowList.add(stringCellValue);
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
                if(matchingDegree > 0.4){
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
                    caffeineUtils.put("head"+treasureFile.getFileId(),excelHeadMap1.keySet());
                    if (number+1==needHeader.size()||number==needHeader.size()){
                        excelHeadDto.setExcelHeadMap(excelHeadMap);
                        excelHeadDto.setConstantHeadMap(constants);
                        excelHeadDto.setStartCell(startCell);
                        excelHeadDto.setIsMatch(true);
                        excelHeadDto.setRuleName(treasureRuleTransformEntity.getName());
                        return excelHeadDto;

                    }
                    return null;
                }
                if(matchingDegree > 0&&matchingDegree<0.4){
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
        }

        return null;
    }

    /**
     * 导出模板
     * @param treasureFile
     * @return
     * @throws IOException
     */
    @Override
    public List<TreasureTransactionEntity> exportTemplate(TreasureFileEntity treasureFile) throws Exception {
        ExcelHeadDto excelHeadDto = sniffing(treasureFile);
        if (ObjectUtil.isNull(excelHeadDto)){
            return null;
        }
        //获取ruleMap
        List<TreasureRuleTransformEntity> fileTransformList =
                treasureRuleTransformService.list().stream().filter(item -> item.getName().equals(excelHeadDto.getRuleName())).collect(Collectors.toList());
        Map<String, String> ruleMap = fileTransformList.get(0).getRuleDict();

        Map<String, List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());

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
        for (TreasureTransactionEntity item : transactionInfoList){
            System.out.println(item);
        }
        return transactionInfoList;
    }
}
