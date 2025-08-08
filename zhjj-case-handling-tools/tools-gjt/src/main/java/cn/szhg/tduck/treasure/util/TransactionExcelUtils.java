package cn.szhg.tduck.treasure.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.dhatim.fastexcel.reader.*;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;




import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * ExcelUtils excel工具类
 *
 * @author WuChaoRun
 * @createTime 2024/1/3 15:30:04
 * @link com.tduck.cloud.excel.util.ExcelUtils *
 */
@Slf4j
@RequiredArgsConstructor
public class TransactionExcelUtils {
    /**
     * 2003- 版本的excel
     */
    public final static String EXCEL_2003L = ".xls";
    /**
     * 2007- 版本的excel
     */
    public final static String EXCEL_2007U = ".xlsx";
//    /**
//     * 数字 0*
//     */
//    private final static String NUMBER_ZERO = "0";
//    /**
//     * 数字 NaN*
//     */
//    private final static String NUMBER_NAN = "NaN";
    /**
     * 字符串 null*
     */
    private final static String OBJECT_NULL = "null";
    /**
     * 借贷标志-进-判断列表
     */

    //todo 代替Enum实现
    private final static List<String> BORROW_FLAG_REVENUE_LIST = CollUtil.newArrayList("收", "入", "C","CREDIT", "+", "贷", "进","1");
    /**
     * 借贷标志-出-判断列表
     */
    private final static List<String> BORROW_FLAG_EXPENSE_LIST = CollUtil.newArrayList("支", "出", "D","DEBIT", "-", "借","出","2","0");
    /**
     * 借贷标志-进-标准值
     */
    private final static String BORROW_FLAG_DEFAULT_REVENUE_STR = "进";
    /**
     * 借贷标志-出-标准值
     */
    private final static String BORROW_FLAG_DEFAULT_EXPENSE_STR = "出";

    private static final DataFormatter FORMATTER = new DataFormatter();

    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("0.00");

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");



//    /**
//     * 已知表头行读取表头
//     * @param excelHeadMap 映射字典
//     * @param rowHead 表头行
//     * @return 映射字典
//     */
//    public static Map<String, Integer> getStringIntegerMap(Map<String, Integer> excelHeadMap, Row rowHead) {
//        if (ObjectUtil.isNotNull(rowHead)) {
//            //列数
//            Cell cell;
//            if (ObjectUtil.isNotNull(rowHead.getFirstCellNum())) {
//                for (int j = rowHead.getFirstCellNum(); j< rowHead.getLastCellNum(); j++) {
//                    cell = rowHead.getCell(j);
//                    if (ObjectUtil.isNotNull(cell)) {
//                        // 正则表达式,去除空白字符串、换行符、制表符
//                        String regex = "\\s*|\t|\r|\n";
//                        Pattern p = Pattern.compile(regex);
//                        Matcher m = p.matcher(cell.getStringCellValue());
//                        String tableHeadStr = m.replaceAll("");
//                        excelHeadMap.put(tableHeadStr, j);
//                    }
//                }
//            }
//            return excelHeadMap;
//        }
//        return null;
//    }

    /**
     * 已知表头行读取表头，返回字段名 -> 列索引 映射
     *
     * @param excelHeadMap 传入的 Map，允许为 null，方法内会新建
     * @param rowHead      表头行对象
     * @return 映射字典，key=字段名，value=列索引
     */
    public static Map<String, Integer> getStringIntegerMap(Map<String, Integer> excelHeadMap, Row rowHead) {
        if (rowHead == null) {
            return null;
        }

        // 自动创建 map
        if (excelHeadMap == null) {
            excelHeadMap = new HashMap<>();
        }

        int firstCellNum = rowHead.iterator().hasNext() ? rowHead.iterator().next().getColumnIndex() : 0;
        int lastCellNum = 0;
        Iterator<Cell> cellIterator = rowHead.iterator();
        while (cellIterator.hasNext()) {
            Cell cell = cellIterator.next();
            if (cell.getColumnIndex() >= lastCellNum) {
                lastCellNum = cell.getColumnIndex() + 1;
            }
        }


        for (int j = firstCellNum; j < lastCellNum; j++) {
            Cell cell = rowHead.getCell(j);
            if (cell != null) {
                String cellValue = getCellValueAsString(cell);
                if (StrUtil.isNotBlank(cellValue)) {
                    String cleanValue = cellValue.replaceAll("\\s+", ""); // 去除所有空白字符
                    excelHeadMap.put(cleanValue, j);
                }
            }
        }

        return excelHeadMap;
    }

    public static Map<String, Integer> getStringIntegerMap(Map<String, Integer> excelHeadMap, org.apache.poi.ss.usermodel.Row rowHead) {
        if (rowHead == null) {
            return null;
        }

        // 自动创建 map
        if (excelHeadMap == null) {
            excelHeadMap = new HashMap<>();
        }

        int firstCellNum = rowHead.getFirstCellNum();
        int lastCellNum = rowHead.getLastCellNum();

        for (int j = firstCellNum; j < lastCellNum; j++) {
            org.apache.poi.ss.usermodel.Cell cell = rowHead.getCell(j);
            if (cell != null) {
                String cellValue = getCellValueAsString(cell);
                if (StrUtil.isNotBlank(cellValue)) {
                    String cleanValue = cellValue.replaceAll("\\s+", ""); // 去除所有空白字符
                    excelHeadMap.put(cleanValue, j);
                }
            }
        }

        return excelHeadMap;
    }


    /**
     * 安全获取单元格字符串值
     */
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getType()) {
            case STRING:
                return cell.asString();
            case NUMBER:
                try{
                    LocalDateTime date=cell.asDate();
                    return DATE_FORMAT.format(date);
                }catch (Exception e){
                    return String.valueOf(cell.asNumber());
                }
            case BOOLEAN:
                return String.valueOf(cell.asBoolean());
            case FORMULA:
                return cell.getFormula();
            case EMPTY:
            default:
                return "";
        }
    }

    private static String getCellValueAsString(org.apache.poi.ss.usermodel.Cell cell){
        if(cell==null){
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
            default:
                return "";
        }
    }






    /**
     * 根据文件后缀，自适应上传文件的版本*
     *
     * @param inStr    文件流
     * @param fileName 文件名称
     * @return 自适应上传文件的版本 Workbook
     * @throws IOException 异常
     */
   /* public static Object getWorkbook(InputStream inStr, String fileName) throws IOException {
        IOUtils.setByteArrayMaxOverride(500000000);
        Object wb = null;
        String fileType = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();
        if (EXCEL_2003L.equals(fileType)) {
            // 2003-
            wb = new HSSFWorkbook(inStr);
        } else if (EXCEL_2007U.equals(fileType)) {
            wb = new ReadableWorkbook(inStr);
        } else {
            log.warn("解析的文件格式有误！不是excel文件");
            throw new RuntimeException("解析的文件格式有误！不是excel文件");

        }
        return wb;
    }*/

    /**
     * 解决excel类型问题，对表格中数值进行格式化,获得数值*
     *
     * @param cell 列
     * @return 数值
     */
    public static String getCellValueStr(Cell cell) {
        String value = "";
        if (null == cell) {
            return value;
        }
        switch (cell.getType()) {
            //数值型
            case NUMBER:
                try{
                    LocalDateTime date=cell.asDate();
                    value = DATE_FORMAT.format(date);
                }catch (Exception e){
                    value = DECIMAL_FORMAT.format(cell.asNumber());
                }
                break;

            // 布尔类型
            case BOOLEAN:
                value = " " + cell.asBoolean();
                break;
            //字符串类型
            case STRING:
                //todo 定义多种匹配规则数组，遍历一下属于那种规则并将其进行格式化对应的日期格式
                value = cell.asString();
                break;
            default:
                value = cell.asString();
        }
        if (ObjectUtil.isNotNull(value)) {
            value = value.trim();
            if (OBJECT_NULL.endsWith(value)) {
                value = "";
            }
        }
        return value;
    }

    public static String getCellValueStr(org.apache.poi.ss.usermodel.Cell cell){
        String value = "";
        if (null == cell) {
            return value;
        }
        switch (cell.getCellType()) {
            //数值型
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    // 如果是日期类型，则获取该单元格的日期值并格式化
                    Date date = cell.getDateCellValue();
                    value= DATE_FORMAT.format(date);
                } else {
                    // 使用DataFormatter保持原始格式，包括所有数字和末尾的0
                    value= FORMATTER.formatCellValue(cell);
                }
                break;

            // 布尔类型
            case BOOLEAN:
                value = " " + cell.getBooleanCellValue();
                break;
            //字符串类型
            case STRING:
                //todo 定义多种匹配规则数组，遍历一下属于那种规则并将其进行格式化对应的日期格式
                value = cell.getStringCellValue();
                break;
            default:
                value = cell.getStringCellValue();
        }
        if (ObjectUtil.isNotNull(value)) {
            value = value.trim();
            if (OBJECT_NULL.endsWith(value)) {
                value = "";
            }
        }
        return value;
    }



                                          /**
     * 获取Excel的表头map
     *
     * @param in       文件流
     * @param treasureFile 文件
     * @return Excel的表头map
     * @throws IOException 异常
     */
    public static Map<String, Integer> getExcelHeadMap(InputStream in, TreasureFileEntity treasureFile)  throws IOException{
        Map<String, Integer> excelHeadMap = new ConcurrentHashMap<>(64);

        // 1.创建Excel工作薄
        //ReadableWorkbook work = getWorkbook(in, treasureFile.getFileName());
        // try-with-resources
        IOUtils.setByteArrayMaxOverride(500000000);
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if(EXCEL_2003L.equals(fileType)){
            try(Workbook work = new HSSFWorkbook(in)) {
                if (ObjectUtil.isNull(work)) {
                    log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
                    return excelHeadMap;
                }
                // 2.读取treasureFile中指定的sheet
                org.apache.poi.ss.usermodel.Sheet sheet = work.getSheetAt(treasureFile.getSheetNum());
                if (ObjectUtil.isNotNull(sheet)) {
                    // 表头字段可能不在第一行中，怎么判断该行有几列
                    // 表头列
                    org.apache.poi.ss.usermodel.Row rowHead = null;
                    Iterator<org.apache.poi.ss.usermodel.Row> rowIterator = sheet.rowIterator();
                    while(rowIterator.hasNext()){
                        org.apache.poi.ss.usermodel.Row row = rowIterator.next();
                        if (row == null){
                            continue;
                        }
                        // 非空单元格大至少要有7个
                        if (countNonEmptyCells(row) >= 7){
                            rowHead = row;
                            // 进行匹配
                            excelHeadMap = getStringIntegerMap(excelHeadMap, rowHead);
                            if(ObjectUtil.isNotNull(excelHeadMap)){
                                List<String> lists = excelHeadMap.keySet().stream().toList();
                                if (lists.getFirst().contains(":")){
                                    continue;
                                }
                            }
                            if (excelHeadMap != null) return excelHeadMap;
                            break;
                        }
                    }
                }
            }
        }
        else if(EXCEL_2007U.equals(fileType)){
            try(ReadableWorkbook work=new ReadableWorkbook(in)){
                if (ObjectUtil.isNull(work)) {
                    log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
                    return excelHeadMap;
                }
                // 2.读取treasureFile中指定的sheet
                Sheet sheet = work.getSheet(treasureFile.getSheetNum()).orElse(null);
                if (ObjectUtil.isNotNull(sheet)) {
                    // 表头字段可能不在第一行中，怎么判断该行有几列
                    // 表头列
                    Row rowHead = null;
                    Iterator<Row> rowIterator = sheet.read().iterator();
                    while(rowIterator.hasNext()){
                        Row row = rowIterator.next();
                        if (row == null){
                            continue;
                        }
                        // 非空单元格大至少要有7个
                        if (countNonEmptyCells(row) >= 7){
                            rowHead = row;
                            // 进行匹配
                            excelHeadMap = getStringIntegerMap(excelHeadMap, rowHead);
                            if(ObjectUtil.isNotNull(excelHeadMap)){
                                List<String> lists = excelHeadMap.keySet().stream().toList();
                                if (lists.getFirst().contains(":")){
                                    continue;
                                }
                            }
                            if (excelHeadMap != null) return excelHeadMap;
                            break;
                        }
                    }
                }
            }
        }else{
            log.error("解析的格式有误！", treasureFile.getFileName());
        }
        return null;
    }




//    /**
//     * 获取映射后的map*
//     *
//     * @param ruleMap      规则map
//     * @param excelHeadMap excel表头map
//     * @return 映射后的map
//     */
//    public static Map<String, Integer> getReflectMap(Map<String, Object> ruleMap, Map<String, Integer> excelHeadMap) {
//        Map<String, Integer> reflectMap = new HashMap<>(16);
//        for (String key : ruleMap.keySet()) {
//            Integer value = -1;
//            String dictRemarkStr = ruleMap.get(key).toString();
//            if (StrUtil.equals(key, TreasureTransformRuleConstants.REMARKS)) {
//                if (StrUtil.isNotBlank(dictRemarkStr)) {
//                    String[] remarkList = dictRemarkStr.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
//                    value = remarkList.length;
//                    for (int i = 0; i < value; i++) {
//                        int remarkValue = excelHeadMap.getOrDefault(remarkList[i], -1);
//                        if (remarkValue > -1) {
//                            reflectMap.put(TreasureTransformRuleConstants.REMARKS + i, remarkValue);
//                        }
//                    }
//                }
//            } else {
//                value = excelHeadMap.getOrDefault(dictRemarkStr, -1);
//            }
//            if (value > -1) {
//                reflectMap.put(key, value);
//            }
//        }
//        return reflectMap;
//    }


    /**
     * 获取映射后的map*
     *
     * @param ruleMap      规则map
     * @param excelHeadMap excel表头map
     * @return 映射后的map
     */
    //todo excel表头中的字段与ruleMap中的值进行映射
    public static Map<String, List<Integer>> getDictReflectMap(Map<String, String> ruleMap, Map<String, Integer> excelHeadMap) {

        Map<String, List<Integer>> reflectMap = new HashMap<>(16);
        for (String key : ruleMap.keySet()) {
            String dictStr = ruleMap.get(key);
            if (StrUtil.isNotBlank(dictStr)) {
                String[] dictStrList = dictStr.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
                List<Integer> dictColList = new ArrayList<>();
                for (String dictItem : dictStrList) {
                    int dictCol = excelHeadMap.getOrDefault(dictItem, -1);
                    if (dictCol > -1) {
                        dictColList.add(dictCol);
                    }
                }

                //todo 这里需要写很多该表头和数据库字段的映射关系
                if (CollUtil.isNotEmpty(dictColList)) {
                    reflectMap.put(key, dictColList);
                }
            }
        }
        return reflectMap;
    }

    /*
     */
///**
//     * 读取excel获取银行流水交易信息对象集合*
//     *
//     * @param in         文件流
//     * @param fileName   文件名称
//     * @param reflectMap 映射后的map
//     * @return 银行流水交易信息对象集合
//     *//*

//    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcel(InputStream in, String fileName, Map<String, Integer> reflectMap) {
//        log.info("==> getTransactionInfoListByReadExcel");
//        // 创建集合，用来储存excel行的对象
//        List<TreasureTransactionEntity> infoList = new ArrayList<>();
//        //创建Excel工作薄
//        try {
//            Workbook work = getWorkbook(in, fileName);
//            if (ObjectUtil.isNull(work)) {
//                log.warn("getTransactionInfoListByReadExcel {}的Excel工作薄为空！", fileName);
//                return infoList;
//            }
//
//            // 在工作簿获取目标工作表
//            Sheet sheetAt = work.getSheetAt(0);
//            // 获取到最后一行
//            int physicalNumberOfRows = sheetAt.getPhysicalNumberOfRows();
////     遍历excel
//            for (int i = 1; i < physicalNumberOfRows; i++) {
//                // 创建对象用来存行数据
//                TreasureTransactionEntity infoEntity = new TreasureTransactionEntity();
//                // 获取当前行数据，不是行数
//                Row rowOne = sheetAt.getRow(i);
//                String feedbackUnit = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.FEEDBACK_UNIT)) {
//                    try {
//                        feedbackUnit = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.FEEDBACK_UNIT)));
//                    } catch (NullPointerException e) {
//                        feedbackUnit = "";
//                    }
//                }
//                String name = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.NAME)) {
//                    try {
//                        name = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.NAME)));
//                    } catch (NullPointerException e) {
//                        name = "";
//                    }
//                }
//                String idCard = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.ID_CARD)) {
//                    try {
//                        idCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.ID_CARD)));
//                    } catch (NullPointerException e) {
//                        idCard = "";
//                    }
//                }
//                String queryCardNumber = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.QUERY_CARD_NUMBER)) {
//                    try {
//                        queryCardNumber = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.QUERY_CARD_NUMBER)));
//                    } catch (NullPointerException e) {
//                        queryCardNumber = "";
//                    }
//                }
//                String currentCount = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENT_COUNT)) {
//                    try {
//                        currentCount = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.CURRENT_COUNT)));
//                    } catch (NullPointerException e) {
//                        currentCount = "";
//                    }
//                }
//                String currentCard = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENT_CARD)) {
//                    try {
//                        currentCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.CURRENT_CARD)));
//                    } catch (NullPointerException e) {
//                        currentCard = "";
//                    }
//                }
//                String borrowFlag = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.BORROW_FLAG)) {
//                    try {
//                        borrowFlag = transferBorrowFlag(getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.BORROW_FLAG))));
//                    } catch (NullPointerException e) {
//                        borrowFlag = "";
//                    }
//                }
//                String currencyType = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENCY_TYPE)) {
//                    try {
//                        currencyType = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.CURRENCY_TYPE)));
//                    } catch (NullPointerException e) {
//                        currencyType = "";
//                    }
//                }
//                BigDecimal amount = null;
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.AMOUNT)) {
//                    String amountStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.AMOUNT)));
//                    amount = getExcelCellNumberValue(amountStr);
//                }
//                BigDecimal balance = null;
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.BALANCE)) {
//                    String balanceStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.BALANCE)));
//                    balance = getExcelCellNumberValue(balanceStr);
//                }
//                String serialNumber = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.SERIAL_NUMBER)) {
//                    try {
//                        serialNumber = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.SERIAL_NUMBER)));
//                    } catch (NullPointerException e) {
//                        serialNumber = "";
//                    }
//                }
//                //todo 日期格式的处理
//                LocalDateTime tradingTime = null;
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_TIME)) {
//                    String tradingTimeStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_TIME)));
//                    tradingTime = getExcelCellLocalDateTimeValue(tradingTimeStr);
//                }
//                String tradingCounterpartyName = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME)) {
//                    try {
//                        tradingCounterpartyName = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME)));
//                    } catch (NullPointerException e) {
//                        tradingCounterpartyName = null;
//                    }
//                }
//                String tradingCounterpartyCount = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT)) {
//                    try {
//                        tradingCounterpartyCount = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT)));
//                    } catch (NullPointerException e) {
//                        tradingCounterpartyCount = null;
//                    }
//                }
//                String tradingCounterpartyCard = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD)) {
//                    try {
//                        tradingCounterpartyCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD)));
//                    } catch (NullPointerException e) {
//                        tradingCounterpartyCard = null;
//                    }
//                }
//                String tradingCounterpartyIdCard = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD)) {
//                    try {
//                        tradingCounterpartyIdCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD)));
//                    } catch (NullPointerException e) {
//                        tradingCounterpartyIdCard = "";
//                    }
//                }
//                BigDecimal tradingCounterpartyBalance = null;
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE)) {
//                    String tradingCounterpartyBalanceStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE)));
//                    tradingCounterpartyBalance = getExcelCellNumberValue(tradingCounterpartyBalanceStr);
//                }
//                String tradingCounterpartyBank = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK)) {
//                    try {
//                        tradingCounterpartyBank = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK)));
//                    } catch (NullPointerException e) {
//                        tradingCounterpartyBank = "";
//                    }
//                }
//                String transactionProxyName = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME)) {
//                    try {
//                        transactionProxyName = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME)));
//                    } catch (NullPointerException e) {
//                        transactionProxyName = "";
//                    }
//                }
//                String transactionAddress = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRANSACTION_ADDRESS)) {
//                    try {
//                        transactionAddress = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRANSACTION_ADDRESS)));
//                    } catch (NullPointerException e) {
//                        transactionAddress = "";
//                    }
//                }
//                String companyName = "";
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.COMPANY_NAME)) {
//                    try {
//                        companyName = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.COMPANY_NAME)));
//                    } catch (NullPointerException e) {
//                        companyName = "";
//                    }
//                }
//                StringBuilder remarks = new StringBuilder();
//                if (reflectMap.containsKey(TreasureTransformRuleConstants.REMARKS)) {
//                    try {
//                        Integer remarkSize = reflectMap.getOrDefault(TreasureTransformRuleConstants.REMARKS, -1);
//                        if (remarkSize > 0) {
//                            for (int j = 0; j < remarkSize; j++) {
//                                String remarkStrTmp = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.REMARKS + j)));
//                                if (StrUtil.isNotBlank(remarkStrTmp)) {
//                                    remarks.append(remarkStrTmp).append(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR);
//                                }
//                            }
//                        }
//                    } catch (NullPointerException e) {
//                        remarks = new StringBuilder();
//                    }
//                }
//
//                // 获取目标单元格的值并存进对象中
//                infoEntity.setFeedbackUnit(feedbackUnit).setName(name)
//                        .setIdCard(idCard).setQueryCardNumber(queryCardNumber)
//                        .setCurrentCount(currentCount).setCurrentCard(currentCard)
//                        .setBorrowFlag(borrowFlag).setCurrencyType(currencyType)
//                        .setAmount(amount).setBalance(balance)
//                        .setTradingTime(tradingTime).setSerialNumber(serialNumber)
//                        .setTradingCounterpartyName(tradingCounterpartyName).setTradingCounterpartyCount(tradingCounterpartyCount)
//                        .setTradingCounterpartyCard(tradingCounterpartyCard).setTradingCounterpartyIdCard(tradingCounterpartyIdCard)
//                        .setTradingCounterpartyBalance(tradingCounterpartyBalance).setTradingCounterpartyBank(tradingCounterpartyBank)
//                        .setTransactionProxyName(transactionProxyName).setTransactionAddress(transactionAddress)
//                        .setCompanyName(companyName).setRemarks(remarks.toString());
//                if (ObjectUtil.isNotNull(infoEntity)) {
//                    // 把对象放到集合里
//                    infoList.add(infoEntity);
//                }
//            }
//        } catch (Exception e) {
//            log.info("getTransactionInfoListByReadExcel Generate Error: {}", e.getMessage());
//        }
//        log.info("==> getTransactionInfoListByReadExcel finish transfer, infoList.size = {}", infoList.size());
//        return infoList;
//    }


    /**
     * 读取excel获取银行流水交易信息对象集合*
     *
     * @param in         文件流
     * @param treasureFile  文件
     * @param reflectMap 映射后的map
     * @return 银行流水交易信息对象集合
     */

    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple(
            InputStream in,
            TreasureFileEntity treasureFile,
            Map<String, List<Integer>> reflectMap,
            Map<String, Integer> excelHeadMap) throws Exception {
        log.info("==> getTransactionInfoListByReadExcelMultiple");
        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        //new ReadableWorkbook(in)

        IOUtils.setByteArrayMaxOverride(500000000);
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if(EXCEL_2003L.equals(fileType)){

            try(Workbook workbook=new HSSFWorkbook(in)){
                if (workbook == null) {
                    log.warn("Excel工作薄为空，文件名: {}", treasureFile.getFileName());
                    return infoList;
                }

                org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
                if (sheet == null) {
                    log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                    return infoList;
                }
                boolean headerSkipped = false;
                for (org.apache.poi.ss.usermodel.Row row : sheet) {
                    // 跳过空行或内容太少的行
                    if (countNonEmptyCells(row) < 7) {
                        continue;
                    }

                    // 跳过表头
                    if (!headerSkipped) {
                        headerSkipped = true;
                        continue;
                    }
                    // 处理当前行
                    try {
                        TreasureTransactionEntity extracted = extracted(reflectMap, infoList,row, excelHeadMap);
                        infoList.add(extracted);
                    } catch (Exception e) {
                        System.out.println("解析Excel行失败，行号:"+row.getRowNum()+"错误"+e.getMessage());
                        System.out.println("解析Excel行失败，行号: "+row.getRowNum()+", 错误: "+ e.getMessage());
                        log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                    }
                }
            }catch (Exception e) {
                System.out.println("读取Excel文件时发生错误，文件名: " + treasureFile.getFileName());
                log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
                throw e;
            }

            log.info("==> getTransactionInfoListByReadExcelMultiple 完成，共解析 {} 条数据", infoList.size());
        }
        else if(EXCEL_2007U.equals(fileType)){
            try (ReadableWorkbook workbook =new ReadableWorkbook(in)) {
                if (workbook == null) {
                    log.warn("Excel工作薄为空，文件名: {}", treasureFile.getFileName());
                    return infoList;
                }

                Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse(null);
                if (sheet == null) {
                    log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                    return infoList;
                }
                boolean headerSkipped = false;
                List<Row> rows=sheet.read();
                for (Row row : rows) {
                    // 跳过空行或内容太少的行
                    if (countNonEmptyCells(row) < 7) {
                        continue;
                    }

                    // 跳过表头
                    if (!headerSkipped) {
                        headerSkipped = true;
                        continue;
                    }
                    // 处理当前行
                    try {
                        TreasureTransactionEntity extracted = extracted(reflectMap, infoList, row, excelHeadMap);
                        infoList.add(extracted);
                    } catch (Exception e) {
                        System.out.println("解析Excel行失败，行号:"+row.getRowNum()+"错误"+e.getMessage());
                        System.out.println("解析Excel行失败，行号: "+row.getRowNum()+", 错误: "+ e.getMessage());
                        log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                    }
                }

            } catch (Exception e) {
                System.out.println("读取Excel文件时发生错误，文件名: " + treasureFile.getFileName());
                log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
                throw e;
            }

            log.info("==> getTransactionInfoListByReadExcelMultiple 完成，共解析 {} 条数据", infoList.size());
        }else{
            log.warn("不支持的文件类型: {}", fileType);
        }
        return infoList;
    }
//    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap,Map<String, Integer> excelHeadMap) throws Exception{
//        log.info("==> getTransactionInfoListByReadExcelMultiple");
//        // 创建集合，用来储存excel行的对象
//        List<TreasureTransactionEntity> infoList = new ArrayList<>();
//        //创建Excel工作薄
//        try {
//            Workbook work = getWorkbook(in, treasureFile.getFileName());
//            if (ObjectUtil.isNull(work)) {
//                log.warn("getTransactionInfoListByReadExcelMultiple {}的Excel工作薄为空！", treasureFile.getFileName());
//                return infoList;
//            }
//            // 在工作簿获取目标工作表
//            Sheet sheetAt = work.getSheetAt(treasureFile.getSheetNum());
//            //如果该sheet是空的，直接continue
//            if (ObjectUtil.isNull(sheetAt)) {
//                return infoList;
//            }
//            // 获取到最后一行
//            //标记是否已跳过表头
//            boolean headerSkipped=false;
//            Iterator<Row> rowIterator = sheetAt.iterator();
//            while (rowIterator.hasNext()) {
//                Row row = rowIterator.next();
//                //如果当前行的单元格数量少于5个
//                if (countNonEmptyCells(row)<5){
//                    continue;
//                }
//                //跳过表头行
//                if (!headerSkipped){
//                    headerSkipped=true;
//                    continue;
//                }
//                extracted(reflectMap, infoList, row,excelHeadMap);
//            }
//
//        } catch (Exception e) {
//            log.info("getTransactionInfoListByReadExcelMultiple Generate Error: {}", e.getMessage());
//        }
//        log.info("==> getTransactionInfoListByReadExcelMultiple finish transfer, infoList.size = {}", infoList.size());
//        return infoList;
//    }


    /**
     * 读取excel特定表头行获取银行流水交易信息对象集合*
     *
     * @param in         文件流
     * @param fileName   文件名称
     * @param reflectMap 映射后的map
     * @return 银行流水交易信息对象集合
     */
    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple1(
            InputStream in,
            String fileName,
            Map<String, List<Integer>> reflectMap,
            Integer startRow, Integer endRow) {

        log.info("==> getTransactionInfoListByReadExcelMultiple");

        if (in == null || fileName == null || reflectMap == null) {
            log.warn("Invalid input parameters for reading Excel file.");
            return Collections.emptyList();
        }

        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        IOUtils.setByteArrayMaxOverride(500000000);
        String fileType = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();
        if(EXCEL_2003L.equals(fileType)){
            try (InputStream is = in;
                 Workbook workbook = new HSSFWorkbook(is)) {
                if (workbook == null) {
                    log.warn("Excel workbook is null for file: {}", fileName);
                    return Collections.emptyList();
                }

                int sheetCount = workbook.getNumberOfSheets();

                for (int sheetIndex = 0; sheetIndex < sheetCount; sheetIndex++) {
                    org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(sheetIndex);
                    if (sheet == null) {
                        continue;
                    }

                    List<TreasureTransactionEntity> sheetData = processSheet(sheet, reflectMap, startRow, endRow);
                    infoList.addAll(sheetData);
                }

            }catch (IOException | IllegalArgumentException e) {
                log.error("Error occurred while reading Excel file: {}", e.getMessage(), e);
                throw new RuntimeException("Failed to read Excel file.", e);
            }
        }
        else if(EXCEL_2007U.equals(fileType)){
            try (InputStream is = in;
                 ReadableWorkbook workbook = new ReadableWorkbook(is)) {

                if (workbook == null) {
                    log.warn("Excel workbook is null for file: {}", fileName);
                    return Collections.emptyList();
                }

                int sheetCount = Math.toIntExact(workbook.getSheets().count());


                for (int sheetIndex = 0; sheetIndex < sheetCount; sheetIndex++) {
                    Sheet sheet = workbook.getSheet(sheetIndex).orElse( null);
                    if (sheet == null) {
                        continue;
                    }

                    List<TreasureTransactionEntity> sheetData = processSheet(sheet, reflectMap, startRow, endRow);
                    infoList.addAll(sheetData);
                }

            } catch (IOException | IllegalArgumentException e) {
                log.error("Error occurred while reading Excel file: {}", e.getMessage(), e);
                throw new RuntimeException("Failed to read Excel file.", e);
            }
        }



        log.info("==> getTransactionInfoListByReadExcelMultiple finish transfer, infoList.size = {}", infoList.size());
        return infoList;
    }

    private static List<TreasureTransactionEntity> processSheet(Sheet sheet, Map<String, List<Integer>> reflectMap,
                                                                Integer startRow, Integer endRow) {

        List<TreasureTransactionEntity> result = new ArrayList<>();
        processXSSF(sheet, result, reflectMap, startRow, endRow);
        return result;
    }

    private static List<TreasureTransactionEntity> processSheet(org.apache.poi.ss.usermodel.Sheet sheet, Map<String, List<Integer>> reflectMap,
                                                                Integer startRow, Integer endRow){
        List<TreasureTransactionEntity> result = new ArrayList<>();
        processHSSF(sheet, result, reflectMap, startRow, endRow);
        return result;
    }

    private static void processHSSF(org.apache.poi.ss.usermodel.Sheet sheet, List<TreasureTransactionEntity> result,
                                    Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow) {

        // 修复点：兼容ReadableWorkbook的Sheet接口，不再调用getPhysicalNumberOfRows()
        int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
        int realEndRow = endRow != null ? Math.min(physicalNumberOfRows, endRow) : physicalNumberOfRows;

        for (int i = startRow + 1; i < realEndRow; i++) {
            org.apache.poi.ss.usermodel.Row row = sheet.getRow(i);
            if (row != null) {
                TreasureTransactionEntity entity=extracted(reflectMap, result, row, null);
                result.add(entity);
            }
        }
    }


    private static void processXSSF(Sheet sheet,
                                    List<TreasureTransactionEntity> result,
                                    Map<String, List<Integer>> reflectMap,
                                    Integer startRow,
                                    Integer endRow) {

        int i = -1;
        List<Row> rows;
        try {
            rows = sheet.read();
        } catch (IOException e) {
            log.error("读取Sheet数据失败: {}", e.getMessage(), e);
            throw new RuntimeException("读取Sheet数据失败", e);
        }
        for (Row row : rows) {
            i++;
            if (i < startRow + 1) {
                continue; // 跳过起始行之前的行（如表头）
            }
            if (endRow != null && i >= endRow) {
                break; // 到达结束行则停止
            }
            if (row != null) {
                TreasureTransactionEntity entity=extracted(reflectMap, result, row, null);
                if(ObjectUtil.isEmpty(entity.getBorrowFlag()) ||
                        ObjectUtil.isEmpty(entity.getAmount()) ||
                        ObjectUtil.isEmpty(entity.getTradingTime()) ||
                        ObjectUtil.isEmpty(entity.getTradingCounterpartyCount()) ||
                        ObjectUtil.isEmpty(entity.getRemarks())){
                    continue;
                }
                result.add(entity);
            }
        }
    }


    /**
     * 读取excel 已知表头行获取银行流水交易信息对象集合*
     * @param reflectMap 映射行字典
     * @param infoList 存储excel行对象集合
     * @param rowOne 读取的行
     */
    public static TreasureTransactionEntity extracted(Map<String, List<Integer>> reflectMap, List<TreasureTransactionEntity> infoList, Row rowOne, Map<String, Integer> excelHeadMap) {
        // 创建对象用来存行数据
        TreasureTransactionEntity infoEntity = new TreasureTransactionEntity();

        // 定义变量来存储是否需要跳过该行
        // boolean skipRow = true;

        // 使用通用方法提取字段
        String feedbackUnit = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.FEEDBACK_UNIT);
        String name = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.NAME);
        String idCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.ID_CARD);
        String queryCardNumber = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.QUERY_CARD_NUMBER);
        String currentCount = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.CURRENT_COUNT);
        String currentCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.CURRENT_CARD);
        String currencyType = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.CURRENCY_TYPE);
        String serialNumber = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.SERIAL_NUMBER);
        String tradingCounterpartyName = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME);
        String tradingCounterpartyCount = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT);
        String tradingCounterpartyCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD);
        String tradingCounterpartyIdCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD);
        String tradingCounterpartyBank = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK);
        String transactionProxyName = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME);
        String transactionAddress = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRANSACTION_ADDRESS);
        String companyName = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.COMPANY_NAME);
        String remarks = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.REMARKS);

        // 处理 borrowFlag 特殊逻辑
        String borrowFlag = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.BORROW_FLAG)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.BORROW_FLAG);
                if (!colList.isEmpty()) {
                    if (ObjectUtil.equals(colList.size(), 2)) {
                        BigDecimal incomeTmpValue = BigDecimal.ZERO;
                        String incomeTmpStr = getCellValueStrSafe(rowOne.getCell(colList.get(0)));
                        if (StrUtil.isNotBlank(incomeTmpStr)) {
                            incomeTmpValue = getExcelCellNumberValue(incomeTmpStr);
                        }
                        if (incomeTmpValue.signum() == 1) {
                            borrowFlag = BORROW_FLAG_DEFAULT_REVENUE_STR;
                        } else {
                            borrowFlag = BORROW_FLAG_DEFAULT_EXPENSE_STR;
                        }
                    } else {
                        List<String> strList = new ArrayList<>();
                        for (Integer col : colList) {
                            strList.add(getCellValueStrSafe(rowOne.getCell(col)));
                        }
                        borrowFlag = transferBorrowFlag(strList.stream()
                                .map(String::valueOf).filter(StrUtil::isNotBlank)
                                .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR)));
                    }
                }
            } catch (Exception e) {
                borrowFlag = "";
            }
        }

        // 使用通用方法提取 BigDecimal 类型字段
        BigDecimal amount = extractBigDecimal(reflectMap, rowOne, TreasureTransformRuleConstants.AMOUNT, excelHeadMap);
        BigDecimal balance = extractBigDecimal(reflectMap, rowOne, TreasureTransformRuleConstants.BALANCE, excelHeadMap);
        BigDecimal tradingCounterpartyBalance = extractBigDecimal(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE, excelHeadMap);

        // 使用通用方法提取 LocalDateTime 类型字段
        LocalDateTime tradingTime = extractLocalDateTime(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_TIME);

        // 获取目标单元格的值并存进对象中
        infoEntity.setFeedbackUnit(feedbackUnit).setName(name)
                .setIdCard(idCard).setQueryCardNumber(queryCardNumber)
                .setCurrentCount(currentCount).setCurrentCard(currentCard)
                .setBorrowFlag(borrowFlag).setCurrencyType(currencyType)
                .setAmount(amount).setBalance(balance)
                .setTradingTime(tradingTime).setSerialNumber(serialNumber)
                .setTradingCounterpartyName(tradingCounterpartyName).setTradingCounterpartyCount(tradingCounterpartyCount)
                .setTradingCounterpartyCard(tradingCounterpartyCard).setTradingCounterpartyIdCard(tradingCounterpartyIdCard)
                .setTradingCounterpartyBalance(tradingCounterpartyBalance).setTradingCounterpartyBank(tradingCounterpartyBank)
                .setTransactionProxyName(transactionProxyName).setTransactionAddress(transactionAddress)
                .setCompanyName(companyName).setRemarks(remarks);
//        if(ObjectUtil.isEmpty(infoEntity.getBorrowFlag()) ||
//                ObjectUtil.isEmpty(infoEntity.getAmount()) ||
//                ObjectUtil.isEmpty(infoEntity.getTradingTime()) ||
//                ObjectUtil.isEmpty(infoEntity.getTradingCounterpartyCount()) ||
//                ObjectUtil.isEmpty(infoEntity.getRemarks())){
//            return null;
//        }
        return infoEntity;
    }


    public static TreasureTransactionEntity extracted(Map<String, List<Integer>> reflectMap, List<TreasureTransactionEntity> infoList, org.apache.poi.ss.usermodel.Row rowOne, Map<String, Integer> excelHeadMap){
        TreasureTransactionEntity infoEntity = new TreasureTransactionEntity();

        // 定义变量来存储是否需要跳过该行
        // boolean skipRow = true;

        // 使用通用方法提取字段
        String feedbackUnit = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.FEEDBACK_UNIT);
        String name = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.NAME);
        String idCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.ID_CARD);
        String queryCardNumber = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.QUERY_CARD_NUMBER);
        String currentCount = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.CURRENT_COUNT);
        String currentCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.CURRENT_CARD);
        String currencyType = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.CURRENCY_TYPE);
        String serialNumber = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.SERIAL_NUMBER);
        String tradingCounterpartyName = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME);
        String tradingCounterpartyCount = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT);
        String tradingCounterpartyCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD);
        String tradingCounterpartyIdCard = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD);
        String tradingCounterpartyBank = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK);
        String transactionProxyName = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME);
        String transactionAddress = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.TRANSACTION_ADDRESS);
        String companyName = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.COMPANY_NAME);
        String remarks = extractField(reflectMap, rowOne, TreasureTransformRuleConstants.REMARKS);

        // 处理 borrowFlag 特殊逻辑
        String borrowFlag = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.BORROW_FLAG)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.BORROW_FLAG);
                if (!colList.isEmpty()) {
                    if (ObjectUtil.equals(colList.size(), 2)) {
                        BigDecimal incomeTmpValue = BigDecimal.ZERO;
                        String incomeTmpStr = getCellValueStrSafe(rowOne.getCell(colList.get(0)));
                        if (StrUtil.isNotBlank(incomeTmpStr)) {
                            incomeTmpValue = getExcelCellNumberValue(incomeTmpStr);
                        }
                        if (incomeTmpValue.signum() == 1) {
                            borrowFlag = BORROW_FLAG_DEFAULT_REVENUE_STR;
                        } else {
                            borrowFlag = BORROW_FLAG_DEFAULT_EXPENSE_STR;
                        }
                    } else {
                        List<String> strList = new ArrayList<>();
                        for (Integer col : colList) {
                            strList.add(getCellValueStrSafe(rowOne.getCell(col)));
                        }
                        borrowFlag = transferBorrowFlag(strList.stream()
                                .map(String::valueOf).filter(StrUtil::isNotBlank)
                                .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR)));
                    }
                }
            } catch (Exception e) {
                borrowFlag = "";
            }
        }

        // 使用通用方法提取 BigDecimal 类型字段
        BigDecimal amount = extractBigDecimal(reflectMap, rowOne, TreasureTransformRuleConstants.AMOUNT, excelHeadMap);
        BigDecimal balance = extractBigDecimal(reflectMap, rowOne, TreasureTransformRuleConstants.BALANCE, excelHeadMap);
        BigDecimal tradingCounterpartyBalance = extractBigDecimal(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE, excelHeadMap);

        // 使用通用方法提取 LocalDateTime 类型字段
        LocalDateTime tradingTime = extractLocalDateTime(reflectMap, rowOne, TreasureTransformRuleConstants.TRADING_TIME);

        // 获取目标单元格的值并存进对象中
        infoEntity.setFeedbackUnit(feedbackUnit).setName(name)
                .setIdCard(idCard).setQueryCardNumber(queryCardNumber)
                .setCurrentCount(currentCount).setCurrentCard(currentCard)
                .setBorrowFlag(borrowFlag).setCurrencyType(currencyType)
                .setAmount(amount).setBalance(balance)
                .setTradingTime(tradingTime).setSerialNumber(serialNumber)
                .setTradingCounterpartyName(tradingCounterpartyName).setTradingCounterpartyCount(tradingCounterpartyCount)
                .setTradingCounterpartyCard(tradingCounterpartyCard).setTradingCounterpartyIdCard(tradingCounterpartyIdCard)
                .setTradingCounterpartyBalance(tradingCounterpartyBalance).setTradingCounterpartyBank(tradingCounterpartyBank)
                .setTransactionProxyName(transactionProxyName).setTransactionAddress(transactionAddress)
                .setCompanyName(companyName).setRemarks(remarks);
//        if(ObjectUtil.isEmpty(infoEntity.getBorrowFlag()) ||
//                ObjectUtil.isEmpty(infoEntity.getAmount()) ||
//                ObjectUtil.isEmpty(infoEntity.getTradingTime()) ||
//                ObjectUtil.isEmpty(infoEntity.getTradingCounterpartyCount()) ||
//                ObjectUtil.isEmpty(infoEntity.getRemarks())){
//            return null;
//        }
        return infoEntity;
    }


    /**
     * 获取excel表格的数字值(保留小数点后两位)*
     *
     * @param numberStr 数字字符串
     * @return number 数字对应的值
     */
    public static BigDecimal getExcelCellNumberValue(String numberStr) {
        BigDecimal number;
        try {
            number = new BigDecimal(numberStr);
            number = number.setScale(2, BigDecimal.ROUND_HALF_UP);
        } catch (NumberFormatException e) {
            number = new BigDecimal("0.00");
        }
        return number;
    }

    /**
     * 获取excel表格的时间*
     * 使用cn.hutool.core.date.DateUtil.parse方法会自动识别一些常用格式，将日期字符串转换为{@link DateTime}对象，格式：<br>
     * <ol>
     * <li>yyyy-MM-dd HH:mm:ss</li>
     * <li>yyyy/MM/dd HH:mm:ss</li>
     * <li>yyyy.MM.dd HH:mm:ss</li>
     * <li>yyyy年MM月dd日 HH时mm分ss秒</li>
     * <li>yyyy-MM-dd</li>
     * <li>yyyy/MM/dd</li>
     * <li>yyyy.MM.dd</li>
     * <li>HH:mm:ss</li>
     * <li>HH时mm分ss秒</li>
     * <li>yyyy-MM-dd HH:mm</li>
     * <li>yyyy-MM-dd HH:mm:ss.SSS</li>
     * <li>yyyy-MM-dd HH:mm:ss.SSSSSS</li>
     * <li>yyyyMMddHHmmss</li>
     * <li>yyyyMMddHHmmssSSS</li>
     * <li>yyyyMMdd</li>
     * <li>EEE, dd MMM yyyy HH:mm:ss z</li>
     * <li>EEE MMM dd HH:mm:ss zzz yyyy</li>
     * <li>yyyy-MM-dd'T'HH:mm:ss'Z'</li>
     * <li>yyyy-MM-dd'T'HH:mm:ss.SSS'Z'</li>
     * <li>yyyy-MM-dd'T'HH:mm:ssZ</li>
     * <li>yyyy-MM-dd'T'HH:mm:ss.SSSZ</li>
     * </ol>
     *
     * @param timeStr 时间字符串
     * @return 时间
     */
    public static LocalDateTime getExcelCellLocalDateTimeValue(String timeStr) {
        if (StrUtil.isBlank(timeStr)) {
            return null;
        }
        try {
            //对日期格式进行统一
            timeStr = timeStr.replace("年", "-").replace("月", "-").replace("日", "");
            timeStr = timeStr.replace("时", ":").replace("分", ":").replace("秒", "");
            timeStr =timeStr.replace(":","")
                    .replace("-", "")
                    .replace(".","")
                    .replace("/", "")
                    .replace(" ", "");
            return LocalDateTimeUtil.of(cn.hutool.core.date.DateUtil.parse(timeStr));
        } catch (Exception e) {
            log.warn("getExcelCellLocalDateTimeValue 【ERROR】: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 转换借贷标志为标准值*
     *
     * @param value 获取值
     * @return 标准值
     */
    private static String transferBorrowFlag(String value) {

        for (String str : BORROW_FLAG_REVENUE_LIST) {
            if (value.contains(str)) {
                return BORROW_FLAG_DEFAULT_REVENUE_STR;
            }
        }
        for (String str : BORROW_FLAG_EXPENSE_LIST) {
            if (value.contains(str)) {
                return BORROW_FLAG_DEFAULT_EXPENSE_STR;
            }
        }
        return value;
    }

    /**
     * 替换字符串
     *
     * @param str             源字符串
     * @param oldChar         替换的旧字符
     * @param newChar         替换后显示的内容
     * @param maxReplacements 最大替换数量
     * @return 替换后的字符串
     */
    public static String replaceCharLimited(String str, char oldChar, char newChar, int maxReplacements) {
        if (maxReplacements < 1) {
            return str;
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == oldChar) {
                if (count < maxReplacements) {
                    sb.append(newChar);
                    count++;
                } else {
                    sb.append(c);
                }
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    /**
     * 获取非空单元格数量
     * @param row
     * @return
     */

    private static int countNonEmptyCells(Row row) {
        int nonEmptyCount = 0;
        for (Cell cell : row) {
            if (cell == null) continue;
            if (isCellNonEmpty(cell)) {
                nonEmptyCount++;
            }
        }
        return nonEmptyCount;
    }

    private static int countNonEmptyCells(org.apache.poi.ss.usermodel.Row row){
        int nonEmptyCount = 0;
        for (org.apache.poi.ss.usermodel.Cell cell : row) {
            if (cell == null) continue;
            if (isCellNonEmpty(cell)) {
                nonEmptyCount++;
            }
        }
        return nonEmptyCount;
    }

    private static boolean isCellNonEmpty(Cell cell) {
        if (cell == null) return false;
        switch (cell.getType()) {
            case STRING:
                return !cell.asString().trim().isEmpty();
            case NUMBER:
                return true; // 数值型单元格视为非空
            case BOOLEAN:
                return true; // 布尔型单元格视为非空
            case FORMULA:
                return !cell.getFormula().trim().isEmpty();
            case EMPTY:
                return false;
            default:
                return false;
        }
    }

    private static boolean isCellNonEmpty(org.apache.poi.ss.usermodel.Cell cell) {
        if (cell == null) return false;
        switch (cell.getCellType()) {
            case STRING:
                return !cell.getStringCellValue().trim().isEmpty();
            case NUMERIC:
                return true; // 数值型单元格视为非空
            case BOOLEAN:
                return true; // 布尔型单元格视为非空
            case FORMULA:
                return !cell.getCellFormula().trim().isEmpty();
            case BLANK:
                return false;
            default:
                return false;
        }
    }



    public static boolean isRowEmpty(Row row) {
        if (row == null) {
            return true;
        }
        int lastCellNum = row.stream().mapToInt(cell -> cell.getColumnIndex() + 1).max().orElse(0);
        for (int c = 0; c <lastCellNum; c++) {
            Cell cell = row.getCell(c);
            if (cell != null && !"".equals(cell.asString())) {
                return false;
            }
        }
        return true;
    }

    public static boolean isRowEmpty(org.apache.poi.ss.usermodel.Row  row){
        if (row == null) {
            return true;
        }

        for (int c = 0; c <row.getLastCellNum(); c++) {
            org.apache.poi.ss.usermodel.Cell cell=row.getCell(c);
            if (cell != null && !"".equals(cell.getStringCellValue())) {
                return false;
            }
        }
        return true;
    }

    public static int countRow(Row row) {
        if (row == null) {
            return 0;
        }
        int count=0;
        int lastCellNum = row.stream().mapToInt(cell -> cell.getColumnIndex() + 1).max().orElse(0);
        for (int c = 0; c <lastCellNum; c++) {
            Cell cell = row.getCell(c);
            if (cell != null && !"".equals(cell.asString())) {
                count++;
            }
        }
        return count;
    }

    public static int countRow(org.apache.poi.ss.usermodel.Row  row) {
        if (row == null) {
            return 0;
        }
        int count=0;

        for (int c = 0; c <row.getLastCellNum(); c++) {
            org.apache.poi.ss.usermodel.Cell cell=row.getCell(c);
            if (cell != null && !"".equals(cell.getStringCellValue())) {
                count++;
            }
        }
        return count;
    }

    private static String extractField(Map<String, List<Integer>> reflectMap, Row rowOne, String fieldKey) {
        if (!reflectMap.containsKey(fieldKey)) {
            return "";
        }
        try {
            List<Integer> colList = reflectMap.get(fieldKey);
            if (colList.isEmpty()) {
                return "";
            }
            List<String> strList = new ArrayList<>();
            for (Integer col : colList) {
                strList.add(getCellValueStrSafe(rowOne.getCell(col)));
            }
            return strList.stream()
                    .map(String::valueOf).filter(StrUtil::isNotBlank)
                    .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
        } catch (Exception e) {
            return "";
        }
    }

    private static String extractField(Map<String, List<Integer>> reflectMap, org.apache.poi.ss.usermodel.Row rowOne, String fieldKey){
        if (!reflectMap.containsKey(fieldKey)) {
            return "";
        }
        try {
            List<Integer> colList = reflectMap.get(fieldKey);
            if (colList.isEmpty()) {
                return "";
            }
            List<String> strList = new ArrayList<>();
            for (Integer col : colList) {
                strList.add(getCellValueStrSafe(rowOne.getCell(col)));
            }
            return strList.stream()
                    .map(String::valueOf).filter(StrUtil::isNotBlank)
                    .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
        } catch (Exception e) {
            return "";
        }
    }

    private static BigDecimal extractBigDecimal(Map<String, List<Integer>> reflectMap, Row rowOne, String fieldKey, Map<String, Integer> excelHeadMap) {
        if (!reflectMap.containsKey(fieldKey)) {
            return null;
        }
        List<Integer> colList = reflectMap.get(fieldKey);
        if (colList.isEmpty()) {
            return null;
        }
        BigDecimal result = BigDecimal.ZERO;
        for (Integer col : colList) {
            String tmpStr = getCellValueStrSafe(rowOne.getCell(col));
            if (ObjectUtil.isNotNull(tmpStr) && tmpStr.contains("额")) {
                return null; // 设置 skipRow
            }
            String tmpStr1 = tmpStr.replace(",", "");
            if (StrUtil.isNotBlank(tmpStr1)) {
                BigDecimal excelCellNumberValue = getExcelCellNumberValue(tmpStr1);
                if (ObjectUtil.isNotNull(excelHeadMap)) {
                    for (Map.Entry<String, Integer> entry : excelHeadMap.entrySet()) {
                        if (ObjectUtil.equals(entry.getValue(), col)) {
                            String key = entry.getKey();
                            if (StrUtil.isNotBlank(key) && key.contains("分")) {
                                excelCellNumberValue = excelCellNumberValue.divide(new BigDecimal(100));
                            }
                        }
                    }
                }
                result = result.add(excelCellNumberValue);
            }
        }
        return result;
    }

    private static BigDecimal extractBigDecimal(Map<String, List<Integer>> reflectMap, org.apache.poi.ss.usermodel.Row rowOne, String fieldKey, Map<String, Integer> excelHeadMap) {
        if (!reflectMap.containsKey(fieldKey)) {
            return null;
        }
        List<Integer> colList = reflectMap.get(fieldKey);
        if (colList.isEmpty()) {
            return null;
        }
        BigDecimal result = BigDecimal.ZERO;
        for (Integer col : colList) {
            String tmpStr = getCellValueStrSafe(rowOne.getCell(col));
            if (ObjectUtil.isNotNull(tmpStr) && tmpStr.contains("额")) {
                return null; // 设置 skipRow
            }
            String tmpStr1 = tmpStr.replace(",", "");
            if (StrUtil.isNotBlank(tmpStr1)) {
                BigDecimal excelCellNumberValue = getExcelCellNumberValue(tmpStr1);
                if (ObjectUtil.isNotNull(excelHeadMap)) {
                    for (Map.Entry<String, Integer> entry : excelHeadMap.entrySet()) {
                        if (ObjectUtil.equals(entry.getValue(), col)) {
                            String key = entry.getKey();
                            if (StrUtil.isNotBlank(key) && key.contains("分")) {
                                excelCellNumberValue = excelCellNumberValue.divide(new BigDecimal(100));
                            }
                        }
                    }
                }
                result = result.add(excelCellNumberValue);
            }
        }
        return result;
    }

    private static LocalDateTime extractLocalDateTime(Map<String, List<Integer>> reflectMap, Row rowOne, String fieldKey) {
        if (!reflectMap.containsKey(fieldKey)) {
            return null;
        }
        List<Integer> colList = reflectMap.get(fieldKey);
        if (colList.isEmpty()) {
            return null;
        }
        String tradingTimeStr = "";
        if (colList.size() == 1) {
            tradingTimeStr = getCellValueStrSafe(rowOne.getCell(colList.get(0)));
        } else if (colList.size() == 2) {
            String tmpDateStr = getCellValueStrSafe(rowOne.getCell(colList.get(0)));
            String tmpTimeStr = replaceCharLimited(getCellValueStrSafe(rowOne.getCell(colList.get(1))), '.', ':', 3);
            if (StrUtil.isNumeric(tmpDateStr) && StrUtil.isNumeric(tmpTimeStr)) {
                if (tmpTimeStr.length() != 6) {
                    tmpTimeStr = StrUtil.padAfter(tmpTimeStr, 6, '0');
                }
                tradingTimeStr = tmpDateStr + tmpTimeStr;
            } else {
                tradingTimeStr = tmpDateStr + " " + tmpTimeStr;
            }
        }
        return getExcelCellLocalDateTimeValue(tradingTimeStr);
    }


    private static LocalDateTime extractLocalDateTime(Map<String, List<Integer>> reflectMap, org.apache.poi.ss.usermodel.Row rowOne, String fieldKey) {
        if (!reflectMap.containsKey(fieldKey)) {
            return null;
        }
        List<Integer> colList = reflectMap.get(fieldKey);
        if (colList.isEmpty()) {
            return null;
        }
        String tradingTimeStr = "";
        if (colList.size() == 1) {
            tradingTimeStr = getCellValueStrSafe(rowOne.getCell(colList.get(0)));
        } else if (colList.size() == 2) {
            String tmpDateStr = getCellValueStrSafe(rowOne.getCell(colList.get(0)));
            String tmpTimeStr = replaceCharLimited(getCellValueStrSafe(rowOne.getCell(colList.get(1))), '.', ':', 3);
            if (StrUtil.isNumeric(tmpDateStr) && StrUtil.isNumeric(tmpTimeStr)) {
                if (tmpTimeStr.length() != 6) {
                    tmpTimeStr = StrUtil.padAfter(tmpTimeStr, 6, '0');
                }
                tradingTimeStr = tmpDateStr + tmpTimeStr;
            } else {
                tradingTimeStr = tmpDateStr + " " + tmpTimeStr;
            }
        }
        return getExcelCellLocalDateTimeValue(tradingTimeStr);
    }

    private static String getCellValueStrSafe(Cell cell) {
        try {
            return getCellValueStr(cell);
        } catch (Exception e) {
            return "";
        }
    }

    private static String getCellValueStrSafe(org.apache.poi.ss.usermodel.Cell cell){
        try {
            return getCellValueStr(cell);
        } catch (Exception e) {
            return "";
        }
    }



    public static <T> List<T> getTreasureRelationListByReadExcel(
            InputStream in, TreasureFileEntity treasureFile,
            Map<String, List<Integer>> reflectMap, Map<String, Integer> excelHeadMap,Class<T> clazz) throws Exception {
        log.info("==> getTransactionInfoListByReadExcel");
        List<T> infoList = new ArrayList<>();
        IOUtils.setByteArrayMaxOverride(500000000);
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if(EXCEL_2003L.equals(fileType)){
            try(Workbook workbook=new HSSFWorkbook(in)){
                if(workbook==null){
                    log.warn("getTransactionInfoListByReadExcel {}的Excel工作薄为空！", treasureFile.getFileName());
                    return infoList;
                }
                org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
                if (sheet == null) {
                    log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                    return infoList;
                }

                boolean headerSkipped = false;
                for (org.apache.poi.ss.usermodel.Row row : sheet) {
                    // 跳过空行或内容太少的行
                    if (countNonEmptyCells(row) < 4) {
                        continue;
                    }

                    // 跳过表头
                    if (!headerSkipped) {
                        headerSkipped = true;
                        continue;
                    }

                    // 处理当前行
                    try {
                        extracted2(reflectMap, infoList, row, excelHeadMap,clazz);
                    } catch (Exception e) {
                        log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                    }
                }
            }catch (Exception e) {
                log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
                throw e;
            }
        }
        else if(EXCEL_2007U.equals(fileType)){
            try(ReadableWorkbook workbook=new ReadableWorkbook(in)){
                if(workbook==null){
                    log.warn("getTransactionInfoListByReadExcel {}的Excel工作薄为空！", treasureFile.getFileName());
                    return infoList;
                }

               Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse(null);

                if (sheet == null) {
                    log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                    return infoList;
                }

                boolean headerSkipped = false;
                List<Row> rows=sheet.read();
                for (Row row : rows) {
                    // 跳过空行或内容太少的行
                    if (countNonEmptyCells(row) < 4) {
                        continue;
                    }

                    // 跳过表头
                    if (!headerSkipped) {
                        headerSkipped = true;
                        continue;
                    }

                    // 处理当前行
                    try {
                        extracted2(reflectMap, infoList, row, excelHeadMap,clazz);
                    } catch (Exception e) {
                        log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                    }
                }
            }catch (Exception e) {
                log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
                throw e;
            }
        }

        log.info("==> getTransactionInfoListByReadExcelMultiple 完成，共解析 {} 条数据", infoList.size());
        return infoList;
    }

    private static <T> void extracted2(Map<String, List<Integer>> reflectMap, List<T> infoList, Row row, Map<String, Integer> excelHeadMap, Class<T> clazz) throws Exception {
        T infoEntity=clazz.getConstructor().newInstance();
        Field[]fields=clazz.getDeclaredFields();
        for(Field field:fields){
            if(field.getType().equals(String.class)){
                field.setAccessible(true);
                field.set(infoEntity,extractField(reflectMap,row,field.getName()));
            }
            if(field.getType().equals(Long.class)){
                field.setAccessible(true);
                field.set(infoEntity,extractLong(reflectMap,row,field.getName()));
            }
            if(field.getType().equals(LocalDateTime.class)){
                field.setAccessible(true);
                field.set(infoEntity,extractLocalDateTime(reflectMap,row,field.getName()));
            }
        }
        infoList.add(infoEntity);
    }

    private static <T> void extracted2(Map<String, List<Integer>> reflectMap, List<T> infoList, org.apache.poi.ss.usermodel.Row row, Map<String, Integer> excelHeadMap, Class<T> clazz) throws Exception {
        T infoEntity=clazz.getConstructor().newInstance();
        Field[]fields=clazz.getDeclaredFields();
        for(Field field:fields){
            if(field.getType().equals(String.class)){
                field.setAccessible(true);
                field.set(infoEntity,extractField(reflectMap,row,field.getName()));
            }
            if(field.getType().equals(Long.class)){
                field.setAccessible(true);
                field.set(infoEntity,extractLong(reflectMap,row,field.getName()));
            }
            if(field.getType().equals(LocalDateTime.class)){
                field.setAccessible(true);
                field.set(infoEntity,extractLocalDateTime(reflectMap,row,field.getName()));
            }
        }
        infoList.add(infoEntity);
    }


    private static Long extractLong(Map<String, List<Integer>> reflectMap, Row row, String name) {
        if (!reflectMap.containsKey(name)) {
            return null;
        }
        try {
            List<Integer> colList = reflectMap.get(name);
            if (colList.isEmpty()) {
                return null;
            }
            Long strList=null;
            for (Integer col : colList) {
                Cell cell = row.getCell(col);
                String cellValue = getCellValueStr(cell); // 假设已有此工具方法
                if (StrUtil.isNotBlank(cellValue)) {
                    strList = Long.parseLong(cellValue.trim());
                }
            }
            return strList;
        } catch (Exception e) {
            return null;
        }
    }

    private static Long extractLong(Map<String, List<Integer>> reflectMap, org.apache.poi.ss.usermodel.Row row, String name) {
        if (!reflectMap.containsKey(name)) {
            return null;
        }
        try {
            List<Integer> colList = reflectMap.get(name);
            if (colList.isEmpty()) {
                return null;
            }
            Long strList=null;
            for (Integer col : colList) {
                org.apache.poi.ss.usermodel.Cell cell = row.getCell(col);
                String cellValue = getCellValueStr(cell); // 假设已有此工具方法
                if (StrUtil.isNotBlank(cellValue)) {
                    strList = Long.parseLong(cellValue.trim());
                }
            }
            return strList;
        } catch (Exception e) {
            return null;
        }
    }
}
