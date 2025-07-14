package cn.szhg.tduck.treasure.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import com.github.pjfanning.xlsx.StreamingReader;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.util.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * ExcelUtils excel工具类
 *
 * @author WuChaoRun
 * @createTime 2024/1/3 15:30:04
 * @link com.tduck.cloud.excel.util.ExcelUtils *
 */
@Slf4j
public class TransactionExcelUtils {
    /**
     * 2003- 版本的excel
     */
    private final static String EXCEL_2003L = ".xls";
    /**
     * 2007- 版本的excel
     */
    private final static String EXCEL_2007U = ".xlsx";
    /**
     * 数字 0*
     */
    private final static String NUMBER_ZERO = "0";
    /**
     * 数字 NaN*
     */
    private final static String NUMBER_NAN = "NaN";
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

        int firstCellNum = rowHead.getFirstCellNum();
        int lastCellNum = rowHead.getLastCellNum();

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
    /**
     * 安全获取单元格字符串值
     */
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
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



//
//    /**
//     * 获取IO流中的数据，组装成List<List<Object>>对象
//     *
//     * @param in       文件流
//     * @param fileName 文件名称
//     * @return 获取IO流中的数据，组装成List<List<Object>>对象
//     * @throws Exception 异常
//     */
//    public static List<List<Object>> getListByExcel(InputStream in, String fileName) throws Exception {
//        // 创建Excel工作薄
//        Workbook work = getWorkbook(in, fileName);
//        if (ObjectUtil.isNull(work)) {
//            log.warn("getListByExcel {}的Excel工作薄为空！", fileName);
//            return null;
////            throw new Exception("创建Excel工作薄为空！");
//        }
////         excel的数据list
//        List<List<Object>> list = new ArrayList<>();
//        // 页数
//        Sheet sheet;
//        //行数
//        Row row;
//        //列数
//        Cell cell;
//        //遍历Excel中所有的sheet
//        for (int i = 0; i < work.getNumberOfSheets(); i++) {
//            sheet = work.getSheetAt(i);
//            if (sheet == null) {
//                continue;
//            }
//            //遍历当前sheet中的所有行
//            for (int j = sheet.getFirstRowNum(); j <= sheet.getLastRowNum(); j++) {
//                row = sheet.getRow(j);
//                if (row == null) {
//                    continue;
//                }
//                //遍历所有的列
//                List<Object> li = new ArrayList<>();
//                for (int y = row.getFirstCellNum(); y < row.getLastCellNum(); y++) {
//                    cell = row.getCell(y);
//                    li.add(getCellValueStr(cell));
//                }
//                list.add(li);
//            }
//        }
//        return list;
//    }

//    /**
//     * 获取IO流中的数据，组装成List<List<Object>>对象,获取前20行数据
//     *
//     * @param in       文件流
//     * @param fileName 文件名称
//     * @return 获取IO流中的数据，组装成List<List<Object>>对象
//     * @throws Exception 异常
//     */
//    public static List<List<Object>> getListByExcelRowOf20(InputStream in, String fileName) throws Exception {
//        // 创建Excel工作薄
//        Workbook work = getWorkbook(in, fileName);
//        if (ObjectUtil.isNull(work)) {
//            log.warn("getListByExcel {}的Excel工作薄为空！", fileName);
//            return null;
////            throw new Exception("创建Excel工作薄为空！");
//        }
////         excel的数据list
//        List<List<Object>> list = new ArrayList<>();
//        // 页数
//        Sheet sheet;
//        //行数
//        Row row;
//        //列数
//        Cell cell;
//        //遍历Excel中所有的sheet
//        for (int i = 0; i < work.getNumberOfSheets(); i++) {
//            sheet = work.getSheetAt(i);
//            if (sheet == null) {
//                continue;
//            }
//            //遍历当前sheet中的所有行
//            for (int j = sheet.getFirstRowNum(); j <= sheet.getFirstRowNum()+20; j++) {
//                row = sheet.getRow(j);
//                //遍历所有的列
//                List<Object> li = new ArrayList<>();
//                for (int y = row.getFirstCellNum(); y < row.getLastCellNum(); y++) {
//                    cell = row.getCell(y);
//                    li.add(getCellValueStr(cell));
//                }
//                list.add(li);
//            }
//        }
//        return list;
//    }


//
//    public static List<List<Object>> getExcelHeadByRules(InputStream in, String fileName) throws Exception {
//        List<List<Object>> excelLists= getListByExcelRowOf20(in, fileName);
//        //根据该行判断是否有表头关键字来判断其是否是表头行
//        List<List<Object>> resLists=new ArrayList<>();
//
//
//        for (int i = 0; i <excelLists.size(); i++) {
//            if (excelLists.get(i).stream().anyMatch(item -> item.toString().contains("名称") || item.toString().contains("账号")|| item.toString().contains("交易时间"))) {
//                //将行数加上
//                excelLists.get(i).add(i);
//                resLists.add(excelLists.get(i));
//            }
//        }
//        return resLists;
//
//    }


    /**
     * 根据文件后缀，自适应上传文件的版本*
     *
     * @param inStr    文件流
     * @param fileName 文件名称
     * @return 自适应上传文件的版本 Workbook
     * @throws IOException 异常
     */
    public static Workbook getWorkbook(InputStream inStr, String fileName) throws IOException {
        IOUtils.setByteArrayMaxOverride(500000000);
        Workbook wb = null;
        String fileType = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();
        if (EXCEL_2003L.equals(fileType)) {
            // 2003-
            wb = new HSSFWorkbook(inStr);
        } else if (EXCEL_2007U.equals(fileType)) {
            wb = StreamingReader.builder()
                    .rowCacheSize(10000)
                    .bufferSize(2048)
                    .open(inStr);
        } else {
            log.warn("解析的文件格式有误！不是excel文件");
            throw new RuntimeException("解析的文件格式有误！不是excel文件");

        }
        return wb;
    }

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
        switch (cell.getCellType()) {
            //数值型
            case NUMERIC:
                //todo 时间转换
//                if (DateUtil.isCellDateFormatted(cell)) {
//                    //如果是date类型则 ，获取该cell的date值
//                    Date date = DateUtil.getJavaDate(cell.getNumericCellValue());
//                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
//                    value = format.format(date);
//                } else {// 纯数字
//                    BigDecimal big = BigDecimal.valueOf(cell.getNumericCellValue());
//                    value = big.toString();
//                    //解决1234.0  去掉后面的.0
//                    if (ObjectUtil.isNotNull(value) && StrUtil.isNotEmpty(value.trim())) {
//                        String[] item = value.split("[.]");
//                        if (1 < item.length && NUMBER_ZERO.equals(item[1])) {
//                            value = item[0];
//                        }
//                    }
//                }
                if (DateUtil.isCellDateFormatted(cell)) {
                    // 如果是日期类型，则获取该单元格的日期值并格式化
                    Date date = cell.getDateCellValue();
                    value= DATE_FORMAT.format(date);
                } else {
                    // 使用DataFormatter保持原始格式，包括所有数字和末尾的0
                    value= FORMATTER.formatCellValue(cell);
                }
                break;

//            // 公式类型
//            case FORMULA:
//                //读公式计算值
//                //判断一下会出现Illegal
//                value = String.valueOf(cell.getNumericCellValue());
//                // 如果获取的数据值为非法值,则转换为获取字符串
//                if (NUMBER_NAN.equals(value)) {
//                    value = cell.getStringCellValue();
//                }
//                break;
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
        Workbook work = getWorkbook(in, treasureFile.getFileName());
        if (ObjectUtil.isNull(work)) {
            log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
            return excelHeadMap;
        }
        // 2.读取treasureFile中指定的sheet
        Sheet sheet = work.getSheetAt(treasureFile.getSheetNum());
        if (ObjectUtil.isNotNull(sheet)) {
            // 表头字段可能不在第一行中，怎么判断该行有几列
            // 表头列
            Row rowHead = null;
            Iterator<Row> rowIterator = sheet.rowIterator();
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
        return null;
    }




    /**
     * 获取映射后的map*
     *
     * @param ruleMap      规则map
     * @param excelHeadMap excel表头map
     * @return 映射后的map
     */
    public static Map<String, Integer> getReflectMap(Map<String, Object> ruleMap, Map<String, Integer> excelHeadMap) {
        Map<String, Integer> reflectMap = new HashMap<>(16);
        for (String key : ruleMap.keySet()) {
            Integer value = -1;
            String dictRemarkStr = ruleMap.get(key).toString();
            if (StrUtil.equals(key, TreasureTransformRuleConstants.REMARKS)) {
                if (StrUtil.isNotBlank(dictRemarkStr)) {
                    String[] remarkList = dictRemarkStr.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
                    value = remarkList.length;
                    for (int i = 0; i < value; i++) {
                        int remarkValue = excelHeadMap.getOrDefault(remarkList[i], -1);
                        if (remarkValue > -1) {
                            reflectMap.put(TreasureTransformRuleConstants.REMARKS + i, remarkValue);
                        }
                    }
                }
            } else {
                value = excelHeadMap.getOrDefault(dictRemarkStr, -1);
            }
            if (value > -1) {
                reflectMap.put(key, value);
            }
        }
        return reflectMap;
    }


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

    /**
     * 读取excel获取银行流水交易信息对象集合*
     *
     * @param in         文件流
     * @param fileName   文件名称
     * @param reflectMap 映射后的map
     * @return 银行流水交易信息对象集合
     */
    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcel(InputStream in, String fileName, Map<String, Integer> reflectMap) {
        log.info("==> getTransactionInfoListByReadExcel");
        // 创建集合，用来储存excel行的对象
        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        //创建Excel工作薄
        try {
            Workbook work = getWorkbook(in, fileName);
            if (ObjectUtil.isNull(work)) {
                log.warn("getTransactionInfoListByReadExcel {}的Excel工作薄为空！", fileName);
                return infoList;
            }

            // 在工作簿获取目标工作表
            Sheet sheetAt = work.getSheetAt(0);
            // 获取到最后一行
            int physicalNumberOfRows = sheetAt.getPhysicalNumberOfRows();
//     遍历excel
            for (int i = 1; i < physicalNumberOfRows; i++) {
                // 创建对象用来存行数据
                TreasureTransactionEntity infoEntity = new TreasureTransactionEntity();
                // 获取当前行数据，不是行数
                Row rowOne = sheetAt.getRow(i);
                String feedbackUnit = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.FEEDBACK_UNIT)) {
                    try {
                        feedbackUnit = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.FEEDBACK_UNIT)));
                    } catch (NullPointerException e) {
                        feedbackUnit = "";
                    }
                }
                String name = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.NAME)) {
                    try {
                        name = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.NAME)));
                    } catch (NullPointerException e) {
                        name = "";
                    }
                }
                String idCard = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.ID_CARD)) {
                    try {
                        idCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.ID_CARD)));
                    } catch (NullPointerException e) {
                        idCard = "";
                    }
                }
                String queryCardNumber = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.QUERY_CARD_NUMBER)) {
                    try {
                        queryCardNumber = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.QUERY_CARD_NUMBER)));
                    } catch (NullPointerException e) {
                        queryCardNumber = "";
                    }
                }
                String currentCount = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENT_COUNT)) {
                    try {
                        currentCount = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.CURRENT_COUNT)));
                    } catch (NullPointerException e) {
                        currentCount = "";
                    }
                }
                String currentCard = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENT_CARD)) {
                    try {
                        currentCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.CURRENT_CARD)));
                    } catch (NullPointerException e) {
                        currentCard = "";
                    }
                }
                String borrowFlag = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.BORROW_FLAG)) {
                    try {
                        borrowFlag = transferBorrowFlag(getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.BORROW_FLAG))));
                    } catch (NullPointerException e) {
                        borrowFlag = "";
                    }
                }
                String currencyType = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENCY_TYPE)) {
                    try {
                        currencyType = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.CURRENCY_TYPE)));
                    } catch (NullPointerException e) {
                        currencyType = "";
                    }
                }
                BigDecimal amount = null;
                if (reflectMap.containsKey(TreasureTransformRuleConstants.AMOUNT)) {
                    String amountStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.AMOUNT)));
                    amount = getExcelCellNumberValue(amountStr);
                }
                BigDecimal balance = null;
                if (reflectMap.containsKey(TreasureTransformRuleConstants.BALANCE)) {
                    String balanceStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.BALANCE)));
                    balance = getExcelCellNumberValue(balanceStr);
                }
                String serialNumber = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.SERIAL_NUMBER)) {
                    try {
                        serialNumber = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.SERIAL_NUMBER)));
                    } catch (NullPointerException e) {
                        serialNumber = "";
                    }
                }
                //todo 日期格式的处理
                LocalDateTime tradingTime = null;
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_TIME)) {
                    String tradingTimeStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_TIME)));
                    tradingTime = getExcelCellLocalDateTimeValue(tradingTimeStr);
                }
                String tradingCounterpartyName = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME)) {
                    try {
                        tradingCounterpartyName = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME)));
                    } catch (NullPointerException e) {
                        tradingCounterpartyName = null;
                    }
                }
                String tradingCounterpartyCount = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT)) {
                    try {
                        tradingCounterpartyCount = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT)));
                    } catch (NullPointerException e) {
                        tradingCounterpartyCount = null;
                    }
                }
                String tradingCounterpartyCard = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD)) {
                    try {
                        tradingCounterpartyCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD)));
                    } catch (NullPointerException e) {
                        tradingCounterpartyCard = null;
                    }
                }
                String tradingCounterpartyIdCard = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD)) {
                    try {
                        tradingCounterpartyIdCard = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD)));
                    } catch (NullPointerException e) {
                        tradingCounterpartyIdCard = "";
                    }
                }
                BigDecimal tradingCounterpartyBalance = null;
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE)) {
                    String tradingCounterpartyBalanceStr = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE)));
                    tradingCounterpartyBalance = getExcelCellNumberValue(tradingCounterpartyBalanceStr);
                }
                String tradingCounterpartyBank = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK)) {
                    try {
                        tradingCounterpartyBank = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK)));
                    } catch (NullPointerException e) {
                        tradingCounterpartyBank = "";
                    }
                }
                String transactionProxyName = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME)) {
                    try {
                        transactionProxyName = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME)));
                    } catch (NullPointerException e) {
                        transactionProxyName = "";
                    }
                }
                String transactionAddress = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.TRANSACTION_ADDRESS)) {
                    try {
                        transactionAddress = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.TRANSACTION_ADDRESS)));
                    } catch (NullPointerException e) {
                        transactionAddress = "";
                    }
                }
                String companyName = "";
                if (reflectMap.containsKey(TreasureTransformRuleConstants.COMPANY_NAME)) {
                    try {
                        companyName = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.COMPANY_NAME)));
                    } catch (NullPointerException e) {
                        companyName = "";
                    }
                }
                StringBuilder remarks = new StringBuilder();
                if (reflectMap.containsKey(TreasureTransformRuleConstants.REMARKS)) {
                    try {
                        Integer remarkSize = reflectMap.getOrDefault(TreasureTransformRuleConstants.REMARKS, -1);
                        if (remarkSize > 0) {
                            for (int j = 0; j < remarkSize; j++) {
                                String remarkStrTmp = getCellValueStr(rowOne.getCell(reflectMap.get(TreasureTransformRuleConstants.REMARKS + j)));
                                if (StrUtil.isNotBlank(remarkStrTmp)) {
                                    remarks.append(remarkStrTmp).append(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR);
                                }
                            }
                        }
                    } catch (NullPointerException e) {
                        remarks = new StringBuilder();
                    }
                }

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
                        .setCompanyName(companyName).setRemarks(remarks.toString());
                if (ObjectUtil.isNotNull(infoEntity)) {
                    // 把对象放到集合里
                    infoList.add(infoEntity);
                }
            }
        } catch (Exception e) {
            log.info("getTransactionInfoListByReadExcel Generate Error: {}", e.getMessage());
        }
        log.info("==> getTransactionInfoListByReadExcel finish transfer, infoList.size = {}", infoList.size());
        return infoList;
    }

    /**
     * 读取excel获取银行流水交易信息对象集合*
     *
     * @param in         文件流
     * @param treasureFile  文件
     * @param reflectMap 映射后的map
     * @return 银行流水交易信息对象集合
     */
    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap,Map<String, Integer> excelHeadMap) throws Exception{
        log.info("==> getTransactionInfoListByReadExcelMultiple");
        // 创建集合，用来储存excel行的对象
        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        //创建Excel工作薄
        try {
            Workbook work = getWorkbook(in, treasureFile.getFileName());
            if (ObjectUtil.isNull(work)) {
                log.warn("getTransactionInfoListByReadExcelMultiple {}的Excel工作薄为空！", treasureFile.getFileName());
                return infoList;
            }
            // 在工作簿获取目标工作表
            Sheet sheetAt = work.getSheetAt(treasureFile.getSheetNum());
            //如果该sheet是空的，直接continue
            if (ObjectUtil.isNull(sheetAt)) {
                return infoList;
            }
            // 获取到最后一行
            //标记是否已跳过表头
            boolean headerSkipped=false;
//            Iterator<Row> rowIterator = sheet.rowIterator();
//            while(rowIterator.hasNext()){
//                Row row = rowIterator.next();
//                if (row==null){
//                    continue;
//                }
//                //判断该行是否有特定的信息足以判断其为标头字段
//                if (countNonEmptyCells(row)>=7){
//                    rowHead=row;
//                    break;
//                }
//            }
            Iterator<Row> rowIterator = sheetAt.iterator();
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                //如果当前行的单元格数量少于5个
                if (countNonEmptyCells(row)<5){
                    continue;
                }
                //跳过表头行
                if (!headerSkipped){
                    headerSkipped=true;
                    continue;
                }
                extracted(reflectMap, infoList, row,excelHeadMap);
            }

//            // 遍历excel
//                //todo 可以抽取一下遍历excel的重复代码
//                for (int i = 1; i < physicalNumberOfRows; i++) {
//                    // 获取当前行数据，不是行数
//                    Row rowOne = sheetAt.getRow(i);
//                   //如果当前行的单元格数量少于5个
//                    if (countNonEmptyCells(rowOne)<5){
//                      continue;
//                    }
//                    //跳过表头行
//                    if (!headerSkipped){
//                        headerSkipped=true;
//                        continue;
//                    }
//
//                    extracted(reflectMap, infoList, rowOne,excelHeadMap);
//                }

        } catch (Exception e) {
            log.info("getTransactionInfoListByReadExcelMultiple Generate Error: {}", e.getMessage());
        }
        log.info("==> getTransactionInfoListByReadExcelMultiple finish transfer, infoList.size = {}", infoList.size());
        return infoList;
    }


    /**
     * 读取excel特定表头行获取银行流水交易信息对象集合*
     *
     * @param in         文件流
     * @param fileName   文件名称
     * @param reflectMap 映射后的map
     * @return 银行流水交易信息对象集合
     */
    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple1(InputStream in, String fileName, Map<String, List<Integer>> reflectMap,Integer startRow,Integer endRow) {
        log.info("==> getTransactionInfoListByReadExcelMultiple");
        // 创建集合，用来储存excel行的对象
        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        Workbook workbook = null;
        //创建Excel工作薄
        try {
            Workbook work = getWorkbook(in, fileName);
            //判断是2003还是2007，根据work类型判断

            if (ObjectUtil.isNull(work)) {
                log.warn("getTransactionInfoListByReadExcelMultiple {}的Excel工作薄为空！", fileName);
                return infoList;
            }
            //遍历sheet读取里面的数据
            int number = work.getNumberOfSheets();

            for(int j=0;j<number;j++){
                // 在工作簿获取目标工作表
                Sheet sheetAt = work.getSheetAt(j);
                //如果该sheet是空的，直接continue
                if (ObjectUtil.isNull(sheetAt)) {
                    continue;
                }
                if (work instanceof HSSFWorkbook){
                    // 获取到最后一行
                    int physicalNumberOfRows=sheetAt.getPhysicalNumberOfRows();
                    if (ObjectUtil.isNotNull(endRow)){
                        physicalNumberOfRows=endRow;
                    }

                    // 遍历excel
                    //todo 可以抽取一下遍历excel的重复代码
                    for (int i = startRow+1; i < physicalNumberOfRows; i++) {
                        // 获取当前行数据，不是行数
                        Row rowOne = sheetAt.getRow(i);
                        extracted(reflectMap, infoList, rowOne,null);
                    }
                }else{
                    int i=-1;
                    Iterator<Row> rowIterator = sheetAt.iterator();
                    while(rowIterator.hasNext()){
                        i++;
                        //怎么跳过i行
                        Row row = rowIterator.next();
                        if (i<startRow+1){
                            continue;
                        }
                        if(ObjectUtil.isNotNull(endRow)&&i>=endRow-1){
                            return infoList;
                        }
                        extracted(reflectMap, infoList, row,null);

                    }
                }
            }
        } catch (Exception e) {
            log.info("getTransactionInfoListByReadExcelMultiple Generate Error: {}", e.getMessage());
        }finally{
            try{
                in.close();
                workbook.close();
            }catch(Exception e){
                log.info("getTransactionInfoListByReadExcelMultiple finally error: {}", e.getMessage());
            }

        }
        log.info("==> getTransactionInfoListByReadExcelMultiple finish transfer, infoList.size = {}", infoList.size());
        return infoList;
    }

    /**
     * 读取excel 已知表头行获取银行流水交易信息对象集合*
     * @param reflectMap
     * @param infoList
     * @param rowOne
     */
    public static void extracted(Map<String, List<Integer>> reflectMap, List<TreasureTransactionEntity> infoList, Row rowOne, Map<String, Integer> excelHeadMap) {
        // 创建对象用来存行数据
        TreasureTransactionEntity infoEntity = new TreasureTransactionEntity();

        //定义flag来判断是否需要跳过该行
        boolean flag=true;

        //todo 根据特定规则来决定要读取哪一行的数据
        String feedbackUnit = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.FEEDBACK_UNIT)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.FEEDBACK_UNIT);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    feedbackUnit = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                feedbackUnit = "";
            }
        }
        String name = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.NAME)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.NAME);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    name = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                name = "";
            }
        }
        String idCard = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.ID_CARD)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.ID_CARD);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    idCard = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                idCard = "";
            }
        }
        String queryCardNumber = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.QUERY_CARD_NUMBER)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.QUERY_CARD_NUMBER);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    queryCardNumber = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                queryCardNumber = "";
            }
        }
        String currentCount = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENT_COUNT)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.CURRENT_COUNT);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    currentCount = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                currentCount = "";
            }
        }
        String currentCard = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENT_CARD)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.CURRENT_CARD);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    currentCard = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                currentCard = "";
            }
        }
        String borrowFlag = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.BORROW_FLAG)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.BORROW_FLAG);
                if (!colList.isEmpty()) {
                    if (ObjectUtil.equals(colList.size(), 2)) {
                        //  两个的话是要对两个值进行判断，默认第一个为【贷、收、进、入】，第二个为【借、支、出】哪个有值是哪一个
                        BigDecimal incomeTmpValue = BigDecimal.ZERO;
                        String incomeTmpStr = getCellValueStr(rowOne.getCell(colList.get(0)));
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
                            strList.add(getCellValueStr(rowOne.getCell(col)));
                        }
                        borrowFlag = transferBorrowFlag(strList.stream()
                                .map(String::valueOf).filter(StrUtil::isNotBlank)
                                .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR)));
                    }
                }
            } catch (NullPointerException e) {
                borrowFlag = "";
            }
        }
        String currencyType = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.CURRENCY_TYPE)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.CURRENCY_TYPE);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    currencyType = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                currencyType = "";
            }
        }

        BigDecimal amount = null;
        if (reflectMap.containsKey(TreasureTransformRuleConstants.AMOUNT)) {
            List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.AMOUNT);
            if (!colList.isEmpty()) {
                amount = BigDecimal.ZERO;
                for (Integer col : colList) {
                    String tmpStr = getCellValueStr(rowOne.getCell(col));
                    if (ObjectUtil.isNotNull(tmpStr)&&tmpStr.contains("额")){
                        flag=false;
                        break;
                    }
                    String tmpStr1 = tmpStr.replace(",", "");
                    if (StrUtil.isNotBlank(tmpStr1)) {
                        BigDecimal excelCellNumberValue = getExcelCellNumberValue(tmpStr1);
                        if (ObjectUtil.isNotNull(excelHeadMap)){
                            //遍历excel头，如果有value，则使用对应的单位换算
                            for (Map.Entry<String, Integer> entry : excelHeadMap.entrySet()) {
                                if (ObjectUtil.equals(entry.getValue(), col)){
                                    String key = entry.getKey();
                                    if (StrUtil.isNotBlank(key)&& key.contains("分")){
                                        excelCellNumberValue = excelCellNumberValue.divide(new BigDecimal(100));
                                    }
                                }
                            }

                        }
                        amount = amount.add(excelCellNumberValue);
                    }
                }
            }
        }
        BigDecimal balance = null;
        if (reflectMap.containsKey(TreasureTransformRuleConstants.BALANCE)) {
            List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.BALANCE);
            if (!colList.isEmpty()) {
                balance = BigDecimal.ZERO;
                for (Integer col : colList) {
                    String tmpStr = getCellValueStr(rowOne.getCell(col));
                    String tmpStr1 = tmpStr.replace(",", "");
                    if (StrUtil.isNotBlank(tmpStr1)) {
                        BigDecimal excelCellNumberValue = getExcelCellNumberValue(tmpStr1);
                        if (ObjectUtil.isNotNull(excelHeadMap)){
                            //遍历excel头，如果有value，则使用对应的单位换算
                            for (Map.Entry<String, Integer> entry : excelHeadMap.entrySet()) {
                                if (ObjectUtil.equals(entry.getValue(), col)){
                                    String key = entry.getKey();
                                    if (StrUtil.isNotBlank(key)&& key.contains("分")){
                                        excelCellNumberValue = excelCellNumberValue.divide(new BigDecimal(100));
                                    }
                                }
                            }

                        }
                        balance = balance.add(excelCellNumberValue);
                    }
                }
            }
        }
        String serialNumber = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.SERIAL_NUMBER)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.SERIAL_NUMBER);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    serialNumber = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                serialNumber = "";
            }
        }
        String tradingTimeStr = "";
        LocalDateTime tradingTime = null;
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_TIME)) {
            List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_TIME);
            if (!colList.isEmpty()) {
                if (colList.size() == 1) {
                    // 交易时间的可能格式：2009/12/21 15:05:23、2009-12-21 15:05:23
                    tradingTimeStr = getCellValueStr(rowOne.getCell(colList.get(0)));
                } else if (colList.size() == 2) {
                    // 交易日期的可能格式：2016-01-15、20160815、
                    String tmpDateStr = getCellValueStr(rowOne.getCell(colList.get(0)));
                    // 交易时间的可能格式：15.35.18、10:26:16、162101,85310,0,
                    String tmpTimeStr = replaceCharLimited(getCellValueStr(rowOne.getCell(colList.get(1))), '.', ':', 3);
                    //  两者都是纯数字的话就合并在一起，变成yyyyMMddHHmmss的格式
                    if (StrUtil.isNumeric(tmpDateStr) && StrUtil.isNumeric(tmpTimeStr)) {
                        // 交易时间的字符串不是6位数，需要手动补0到6位
                        if (tmpTimeStr.length() != 6) {
                            tmpTimeStr = StrUtil.padAfter(tmpTimeStr, 6, '0');
                        }
                        tradingTimeStr = tmpDateStr + tmpTimeStr;
                    } else {
                        tradingTimeStr = tmpDateStr + " " + tmpTimeStr;
                    }
                }
            }
            tradingTime = getExcelCellLocalDateTimeValue(tradingTimeStr);
        }
        String tradingCounterpartyName = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_NAME);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        String cellValueStr = getCellValueStr(rowOne.getCell(col));
                        if (cellValueStr.contains("-")){
                            if(cellValueStr.contains("--")){
                                continue;
                            }
                            String[] split = cellValueStr.split("-");
                            strList.add(split[1]);
                        }else{
                            strList.add(getCellValueStr(rowOne.getCell(col)));
                        }

                    }
                    tradingCounterpartyName = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                tradingCounterpartyName = null;
            }
        }
        String tradingCounterpartyCount = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_COUNT);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        String cellValueStr = getCellValueStr(rowOne.getCell(col));
                        if (cellValueStr.contains("-")){
                            if(cellValueStr.contains("--")){
                                continue;
                            }
                            String[] split = cellValueStr.split("-");
                            strList.add(split[1]);
                        }else{
                            strList.add(getCellValueStr(rowOne.getCell(col)));
                        }
                    }
                    tradingCounterpartyCount = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                tradingCounterpartyCount = null;
            }
        }
        String tradingCounterpartyCard = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_CARD);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    tradingCounterpartyCard = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                tradingCounterpartyCard = null;
            }
        }
        String tradingCounterpartyIdCard = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    tradingCounterpartyIdCard = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                tradingCounterpartyIdCard = "";
            }
        }
        BigDecimal tradingCounterpartyBalance = null;
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE)) {
            List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BALANCE);
            if (!colList.isEmpty()) {
                tradingCounterpartyBalance = BigDecimal.ZERO;
                for (Integer col : colList) {
                    String tmpStr = getCellValueStr(rowOne.getCell(col));
                    if (StrUtil.isNotBlank(tmpStr)) {
                        BigDecimal excelCellNumberValue = getExcelCellNumberValue(tmpStr);
                        if (ObjectUtil.isNotNull(excelHeadMap)){
                            //遍历excel头，如果有value，则使用对应的单位换算
                            for (Map.Entry<String, Integer> entry : excelHeadMap.entrySet()) {
                                if (ObjectUtil.equals(entry.getValue(), col)){
                                    String key = entry.getKey();
                                    if (StrUtil.isNotBlank(key)&& key.contains("分")){
                                        excelCellNumberValue = excelCellNumberValue.divide(new BigDecimal(100));
                                    }
                                }
                            }

                        }
                        tradingCounterpartyBalance = tradingCounterpartyBalance.add(excelCellNumberValue);
                    }
                }
            }
        }
        String tradingCounterpartyBank = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_BANK);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    tradingCounterpartyBank = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                tradingCounterpartyBank = "";
            }
        }
        String transactionProxyName = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    transactionProxyName = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                transactionProxyName = "";
            }
        }
        String transactionAddress = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.TRANSACTION_ADDRESS)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.TRANSACTION_ADDRESS);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    transactionAddress = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                transactionAddress = "";
            }
        }
        String companyName = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.COMPANY_NAME)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.COMPANY_NAME);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    companyName = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                companyName = "";
            }
        }
        String remarks = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.REMARKS)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.REMARKS);
                if (!colList.isEmpty()) {
                    List<String> strList = new ArrayList<>();
                    for (Integer col : colList) {
                        strList.add(getCellValueStr(rowOne.getCell(col)));
                    }
                    remarks = strList.stream()
                            .map(String::valueOf).filter(StrUtil::isNotBlank)
                            .collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
                }
            } catch (NullPointerException e) {
                remarks = "";
            }
        }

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
        if (ObjectUtil.isNotNull(infoEntity)&&flag) {
            // 把对象放到集合里
            infoList.add(infoEntity);
        }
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

    private static boolean isCellNonEmpty(Cell cell) {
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
        for (int c = 0; c < row.getLastCellNum(); c++) {
            Cell cell = row.getCell(c);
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
        for (int c = 0; c < row.getLastCellNum(); c++) {
            Cell cell = row.getCell(c);
            if (cell != null && !"".equals(cell.getStringCellValue())) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        List<String> timeStrList = new ArrayList<>();
        timeStrList.add("20231105");
        timeStrList.add("2023-11-05 12:01:40");
        timeStrList.add("2023/11/05 12:01:40");
        timeStrList.add("2023-11-05 12:01:40");
        timeStrList.add("20231105 120120");
        timeStrList.add("20231105");
        timeStrList.add("2023年11月05日 12时01分40秒");
        timeStrList.add("2023年11月5日 12时1分40秒");

        for (String timeStr : timeStrList) {
            System.out.println("timeStr=" + timeStr + "; 转换后=" + getExcelCellLocalDateTimeValue(timeStr));
        }

    }
}
