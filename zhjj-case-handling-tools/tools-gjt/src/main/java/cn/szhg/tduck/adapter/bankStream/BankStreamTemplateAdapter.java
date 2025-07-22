package cn.szhg.tduck.adapter.bankStream;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.adapter.ExcelTemplateAdapter;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import jakarta.annotation.Resource;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public abstract class BankStreamTemplateAdapter implements ExcelTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;


//    public ExcelHeadDto sniffing(String  name,TreasureFileEntity treasureFile) throws IOException {
//        ExcelHeadDto excelHeadDto = new ExcelHeadDto();
//
//        List<String> excelHeader = new ArrayList<>();
//        // 1. 读取Excel文件
//        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//        Workbook workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
//        Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
//
//        // 1. 获取匹配的规则列表 特殊规则基本都是两层模版以上
//        List<TreasureRuleTransformEntity> fileTransformList = queryRules( "江苏");
//        // 2.进行匹配
//        for (TreasureRuleTransformEntity ruleTransform : fileTransformList) {
//            // 规则表头
//            Map<String, String> ruleDict = ruleTransform.getRuleDict();
//            List<String> ruleHeader = ruleDict.values().stream()
//                    .filter(item -> !item.isEmpty())
//                    .toList();
//            // 常量表头 todo 配置一个常量或枚举list 判断这个模版是否需要常量匹配
//            Map<String,String> constants = new HashMap<>();
//
//            int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
//            int startCell = -1;
//            // 遍历整个的 sheet 读取表头信息
//            for (int i=0; i < physicalNumberOfRows;i++) {
//                Row row = sheet.getRow(i);
//
//                if (TransactionExcelUtils.isRowEmpty(row)) {
//                    continue; // 跳过本次循环，不执行以下代码
//                }
//                // 读取表头信息
//                List<String> rowList = new ArrayList<>();
//
//
//                for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
//                    if (ObjectUtil.isNotNull(row.getCell(cellNum)))
//                        rowList.add(row.getCell(cellNum).getStringCellValue());
//
//                }
//
//                // 获取符合的表头
//                List<String> conform = rowList.stream()
//                        .filter(ruleHeader::contains)
//                        .toList();
//                // 匹配率
//                double matchingDegree = (double) conform.size() / ruleHeader.size();
//                // 第一个规则并且匹配率大于0
////                if (startCell == -1 && matchingDegree > 0) {
////                    // 记录开始行号
////                    startCell = i;
////                    //将rowLists赋值给excelHeader
////                    excelHeader = rowList;
////                    isStart = true;
////                }
//        }
//
//
//
//
//
//
//
//            // 判断是否和需要的标题匹配
//            return null;
//        }
//
//
//        // 3.构建列映射关系
//
//        return null;
//    }



    public List<TreasureRuleTransformEntity> queryRules(String  name) throws IOException {
        // 获取匹配的规则列表
        return treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().contains(name))
                .toList();
    }

    /**
     * 获取匹配的规则配置
     */
    public TreasureRuleTransformEntity getMatchedRule(ExcelHeadDto excelHeadDto,String modelName) {
        return treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().contains(modelName) &&
                        item.getName().equals(excelHeadDto.getRuleName()))
                .findFirst()
                .orElse(null);
    }


    public Map<String, List<Integer>> getDictReflectMap(String modelName,ExcelHeadDto excelHeadDto){
        // 2. 获取匹配的规则配置
        TreasureRuleTransformEntity matchedRule = getMatchedRule(excelHeadDto,modelName);
        if (matchedRule == null) {
            return null;
        }

        // 3. 构建列映射关系
        Map<String, String> ruleMap = matchedRule.getRuleDict();
        return TransactionExcelUtils.getDictReflectMap(
                ruleMap,
                excelHeadDto.getExcelHeadMap()
        );
    }



}
