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
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.dhatim.fastexcel.reader.ReadableWorkbook;


import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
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
    /**
     * 字符串 null*
     */
    private final static String OBJECT_NULL = "null";
    /**
     * 借贷标志-进-判断列表
     */

    //todo 代替Enum实现
    private final static List<String> BORROW_FLAG_REVENUE_LIST = CollUtil.newArrayList("收", "入", "C", "CREDIT", "+", "贷", "进", "1");
    /**
     * 借贷标志-出-判断列表
     */
    private final static List<String> BORROW_FLAG_EXPENSE_LIST = CollUtil.newArrayList("支", "出", "D", "DEBIT", "-", "借", "出", "2", "0");
    /**
     * 借贷标志-进-标准值
     */
    private final static String BORROW_FLAG_DEFAULT_REVENUE_STR = "进";
    /**
     * 借贷标志-出-标准值
     */
    private final static String BORROW_FLAG_DEFAULT_EXPENSE_STR = "出";

    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("0.00");
    private static final DataFormatter FORMATTER = new DataFormatter();
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

    /**
     * 已知表头行读取表头，返回字段名 -> 列索引 映射
     *
     * @param excelHeadMap 映射字典
     * @param rowHead      表头行对象
     * @param <T>          泛型
     * @return 映射字典
     * @throws Exception 获取字段值时抛出的异常
     */
    public static <T> Map<String, Integer> getStringIntegerMap(Map<String, Integer> excelHeadMap, T rowHead) throws Exception {
        if (rowHead == null) {
            return null;
        }
        if (excelHeadMap == null) {
            excelHeadMap = new HashMap<>();
        }

        int firstCellNum = -1;
        int lastCellNum = -1;

        if (rowHead instanceof Row modelRow) {
            firstCellNum = modelRow.getFirstCellNum();
            lastCellNum = modelRow.getLastCellNum();
        } else if (rowHead instanceof org.dhatim.fastexcel.reader.Row modelRow) {
            firstCellNum = getFirstNonBlankCellIndex(modelRow);
            lastCellNum = getLastNonBlankCellIndex(modelRow);
        }
        Method getCell = rowHead.getClass().getDeclaredMethod("getCell", int.class);
        for (int j = firstCellNum; j <= lastCellNum; j++) {
            Object cell = getCell.invoke(rowHead, j);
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
     * fastExcel获取单元格第一个非空白列索引
     *
     * @param rowHead 读取的行对象
     * @return 列索引
     */
    public static int getLastNonBlankCellIndex(org.dhatim.fastexcel.reader.Row rowHead) {
        for (int i = rowHead.getCellCount() - 1; i >= 0; i--) {
            if (rowHead.hasCell(i) && !rowHead.getCellText(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    /**
     * fastExcel获取单元格最后一个非空白列索引
     *
     * @param rowHead 读取的行对象
     * @return 列索引
     */
    public static int getFirstNonBlankCellIndex(org.dhatim.fastexcel.reader.Row rowHead) {
        for (int i = 0; i < rowHead.getCellCount(); i++) {
            if (rowHead.hasCell(i) && !rowHead.getCellText(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 安全获取单元格字符串值
     *
     * @param cell 单元格对象
     * @return 字符串值
     */
    private static String getCellValueAsString(Object cell) {
        if (cell == "") {
            return "";
        }

        if (cell instanceof Cell modelCell) {
            switch (modelCell.getCellType()) {
                case STRING:
                    return modelCell.getStringCellValue();
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(modelCell)) {
                        return modelCell.getDateCellValue().toString();
                    } else {
                        return String.valueOf(modelCell.getNumericCellValue());
                    }
                case BOOLEAN:
                    return String.valueOf(modelCell.getBooleanCellValue());
                case FORMULA:
                    return modelCell.getCellFormula();
                case BLANK:
                default:
                    return "";
            }
        } else if (cell instanceof org.dhatim.fastexcel.reader.Cell modelCell) {
            switch (modelCell.getType()) {
                case STRING:
                    return modelCell.asString();
                case NUMBER:
                    try {
                        LocalDateTime date = modelCell.asDate();
                        return DATE_FORMAT.format(date);
                    } catch (Exception e) {
                        return String.valueOf(modelCell.asNumber());
                    }
                case BOOLEAN:
                    return String.valueOf(modelCell.asBoolean());
                case FORMULA:
                    return modelCell.getFormula();
                case EMPTY:
                default:
                    return "";
            }
        } else {
            return "";
        }
    }



    /**
     * 获取String类型的单元格值
     *
     * @param cell 列
     * @param <T>  单元格类型
     * @return 单元格值
     */
    private static <T> String getCellValueStr(T cell) {
        String value = "";
        if (cell == null) {
            return value;
        }


        try {
            if (cell instanceof Cell poiCell) {
                switch (poiCell.getCellType()) {
                    //数值型
                    case NUMERIC:
                        if (DateUtil.isCellDateFormatted(poiCell)) {
                            // 如果是日期类型，则获取该单元格的日期值并格式化
                            Date date = poiCell.getDateCellValue();
                            value = DATE_FORMAT.format(date);
                        } else {
                            // 使用DataFormatter保持原始格式，包括所有数字和末尾的0
                            value = FORMATTER.formatCellValue(poiCell);
                        }
                        break;

                    // 布尔类型
                    case BOOLEAN:
                        value = " " + poiCell.getBooleanCellValue();
                        break;
                    //字符串类型
                    case STRING:
                        //todo 定义多种匹配规则数组，遍历一下属于那种规则并将其进行格式化对应的日期格式
                        value = poiCell.getStringCellValue();
                        break;
                    default:
                        value = poiCell.getStringCellValue();
                }
                if (ObjectUtil.isNotNull(value)) {
                    value = value.trim();
                    if (OBJECT_NULL.endsWith(value)) {
                        value = "";
                    }
                }
            } else if (cell instanceof org.dhatim.fastexcel.reader.Cell fastCell) {
                switch (fastCell.getType()) {
                    //数值型
                    case NUMBER:
                        try {
                            // 尝试转换为日期
                            LocalDateTime dateTime = fastCell.asDate();
                            value = DATE_FORMAT.format(dateTime);
                            System.out.println("时间格式:"+value);
                        } catch (Exception e) {
                            // 转换失败，回退到原始数字
                            value = String.valueOf(fastCell.asNumber());
                        }
                        break;

                    // 布尔类型
                    case FORMULA:
                        break;
                    case ERROR:
                        break;
                    case BOOLEAN:
                        value = " " + fastCell.asBoolean();
                        break;
                    //字符串类型
                    case STRING:
                        //todo 定义多种匹配规则数组，遍历一下属于那种规则并将其进行格式化对应的日期格式
                        value = fastCell.asString();
                        break;
                    case EMPTY:
                        break;
                    default:
                        value = fastCell.asString();
                }
                if (ObjectUtil.isNotNull(value)) {
                    value = value.trim();
                    if (OBJECT_NULL.endsWith(value)) {
                        value = "";
                    }
                }
            }
        } catch (Exception e) {
            log.error("解析单元格时发生异常", e);
            value = "";
        }
        return value;
    }

    private static Map<String, Integer> readExcel2003HeadMap(InputStream in, TreasureFileEntity treasureFile, Map<String, Integer> excelHeadMap) {
        try (Workbook work = new HSSFWorkbook(in)) {

            // 2.读取treasureFile中指定的sheet
            org.apache.poi.ss.usermodel.Sheet sheet = work.getSheetAt(treasureFile.getSheetNum());
            if (ObjectUtil.isNotNull(sheet)) {
                // 表头字段可能不在第一行中，怎么判断该行有几列
                // 表头列
                org.apache.poi.ss.usermodel.Row rowHead;
                Iterator<org.apache.poi.ss.usermodel.Row> rowIterator = sheet.rowIterator();
                while (rowIterator.hasNext()) {
                    org.apache.poi.ss.usermodel.Row row = rowIterator.next();
                    if (row == null) {
                        continue;
                    }
                    // 非空单元格大至少要有7个
                    if (countNonEmptyCells(row) >= 7) {
                        rowHead = row;
                        // 进行匹配
                        excelHeadMap = getStringIntegerMap(excelHeadMap, rowHead);
                        if (ObjectUtil.isNotNull(excelHeadMap)) {
                            List<String> lists = excelHeadMap.keySet().stream().toList();
                            if (lists.getFirst().contains(":")) {
                                continue;
                            }
                        }
                        if (excelHeadMap != null) return excelHeadMap;
                        break;
                    }
                }
            }
        } catch (Exception e) {
            log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
        }
        return null;
    }


    private static Map<String, Integer> readExcel2007HeadMap(InputStream in, TreasureFileEntity treasureFile, Map<String, Integer> excelHeadMap) {
        try (ReadableWorkbook work = new ReadableWorkbook(in)) {
            if (ObjectUtil.isNull(work)) {
                log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
                return excelHeadMap;
            }
            // 2.读取treasureFile中指定的sheet
            org.dhatim.fastexcel.reader.Sheet sheet = work.getSheet(treasureFile.getSheetNum()).orElse(null);
            if (ObjectUtil.isNotNull(sheet)) {
                // 表头字段可能不在第一行中，怎么判断该行有几列
                // 表头列
                org.dhatim.fastexcel.reader.Row rowHead;
                for (org.dhatim.fastexcel.reader.Row row : sheet.read()) {
                    if (row == null) {
                        continue;
                    }
                    // 非空单元格大至少要有7个
                    if (countNonEmptyCells(row) >= 7) {
                        rowHead = row;
                        // 进行匹配
                        excelHeadMap = getStringIntegerMap(excelHeadMap, rowHead);
                        if (ObjectUtil.isNotNull(excelHeadMap)) {
                            List<String> lists = excelHeadMap.keySet().stream().toList();
                            if (lists.getFirst().contains(":")) {
                                continue;
                            }
                        }
                        if (excelHeadMap != null) return excelHeadMap;
                        break;
                    }
                }
            }
        } catch (Exception e) {
            log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
        }
        return null;
    }


    /**
     * 获取Excel的表头map
     *
     * @param in           文件流
     * @param treasureFile 文件
     * @return Excel的表头map
     * @throws IOException 异常
     */
    public static Map<String, Integer> getExcelHeadMap(InputStream in, TreasureFileEntity treasureFile) throws IOException {
        Map<String, Integer> excelHeadMap = new ConcurrentHashMap<>(64);

        // 1.创建Excel工作薄
        //ReadableWorkbook work = getWorkbook(in, treasureFile.getFileName());
        // try-with-resources
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if (EXCEL_2003L.equals(fileType)) {
            return readExcel2003HeadMap(in, treasureFile, excelHeadMap);
        } else if (EXCEL_2007U.equals(fileType)) {
            return readExcel2007HeadMap(in, treasureFile, excelHeadMap);
        } else {
            log.error("getExcelHeadMap {}的Excel工作薄为空！", treasureFile.getFileName());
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


    public static void getTransactionInfoListByReadExcel2003L(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap, Map<String, Integer> excelHeadMap, List<TreasureTransactionEntity> infoList) throws Exception {
        try (Workbook workbook = new HSSFWorkbook(in)) {


            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
            if (sheet == null) {
                log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                return;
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
                    TreasureTransactionEntity extracted = extracted(reflectMap, row, excelHeadMap);
                    if(extracted!=null){
                        infoList.add(extracted);
                    }
                } catch (Exception e) {
                    System.out.println("解析Excel行失败，行号:" + row.getRowNum() + "错误" + e.getMessage());
                    log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                }
            }
        }
    }


    public static void getTransactionInfoListByReadExcel2007U(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap, Map<String, Integer> excelHeadMap, List<TreasureTransactionEntity> infoList) throws Exception {
        try (ReadableWorkbook workbook = new ReadableWorkbook(in)) {


            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse(null);
            if (sheet == null) {
                log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                return;
            }
            boolean headerSkipped = false;
            List<org.dhatim.fastexcel.reader.Row> rows = sheet.read();
            for (org.dhatim.fastexcel.reader.Row row : rows) {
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
                    TreasureTransactionEntity extracted = extracted(reflectMap, row, excelHeadMap);
                    if(extracted!=null){
                        infoList.add(extracted);
                    }
                } catch (Exception e) {
                    System.out.println("解析Excel行失败，行号:" + row.getRowNum() + "错误" + e.getMessage()+"文件名字:"+treasureFile.getFileName());
                    log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                }
            }

        } catch (Exception e) {
            System.out.println("读取Excel文件时发生错误，文件名: " + treasureFile.getFileName());
            log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
            throw e;
        }

        log.info("==> getTransactionInfoListByReadExcelMultiple 完成，共解析 {} 条数据", infoList.size());
    }


    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap, Map<String, Integer> excelHeadMap) throws Exception {
        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if (EXCEL_2003L.equals(fileType)) {
            getTransactionInfoListByReadExcel2003L(in, treasureFile, reflectMap, excelHeadMap, infoList);
        } else if (EXCEL_2007U.equals(fileType)) {
            getTransactionInfoListByReadExcel2007U(in, treasureFile, reflectMap, excelHeadMap, infoList);
        } else {
            log.warn("不支持的文件类型: {}", fileType);
        }

        return infoList;
    }

    public static void getTransactionInfoListByReadExcel2003L1(InputStream in, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow, List<TreasureTransactionEntity> infoList, Integer sheetIndex) {
        try (InputStream is = in; Workbook workbook = new HSSFWorkbook(is)) {


            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(sheetIndex);


            List<TreasureTransactionEntity> sheetData = processSheet(sheet, reflectMap, startRow, endRow);
            infoList.addAll(sheetData);


        } catch (IOException | IllegalArgumentException e) {
            log.error("Error occurred while reading Excel file: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to read Excel file.", e);
        }
    }

    public static void getTransactionInfoListByReadExcel2007U1(InputStream in, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow, List<TreasureTransactionEntity> infoList, Integer index) {

        try (InputStream is = in; ReadableWorkbook workbook = new ReadableWorkbook(is)) {


            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(index).orElse(null);


            List<TreasureTransactionEntity> sheetData = processSheet(sheet, reflectMap, startRow, endRow);
            infoList.addAll(sheetData);


        } catch (IOException | IllegalArgumentException e) {
            log.error("Error occurred while reading Excel file: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to read Excel file.", e);
        }
    }


    /**
     * 读取excel特定表头行获取银行流水交易信息对象集合*
     *
     * @param in         文件流
     * @param fileName   文件名称
     * @param reflectMap 映射后的map
     * @return 银行流水交易信息对象集合
     */
    public static List<TreasureTransactionEntity> getTransactionInfoListByReadExcelMultiple1(InputStream in, String fileName, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow, Integer sheetIndex) {

        log.info("==> getTransactionInfoListByReadExcelMultiple");

        if (in == null || fileName == null || reflectMap == null) {
            log.warn("Invalid input parameters for reading Excel file.");
            return Collections.emptyList();
        }

        List<TreasureTransactionEntity> infoList = new ArrayList<>();
        String fileType = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();
        if (EXCEL_2003L.equals(fileType)) {
            try {
                getTransactionInfoListByReadExcel2003L1(in, reflectMap, startRow, endRow, infoList, sheetIndex);
            } catch (Exception e) {
                log.error("读取 Excel 2003 文件失败: {}", e.getMessage(), e);
                throw new RuntimeException("Excel 2003 文件读取失败", e);
            }
        } else if (EXCEL_2007U.equals(fileType)) {
            try {
                getTransactionInfoListByReadExcel2007U1(in, reflectMap, startRow, endRow, infoList, sheetIndex);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        log.info("==> getTransactionInfoListByReadExcelMultiple finish transfer, infoList.size = {}", infoList.size());
        return infoList;
    }

    private static List<TreasureTransactionEntity> processSheet(Sheet sheet, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow) {

        List<TreasureTransactionEntity> result = new ArrayList<>();
        processHSSF(sheet, result, reflectMap, startRow, endRow);
        return result;
    }


    private static List<TreasureTransactionEntity> processSheet(org.dhatim.fastexcel.reader.Sheet sheet, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow) {
        List<TreasureTransactionEntity> result = new ArrayList<>();
        processXSSF(sheet, result, reflectMap, startRow, endRow);
        return result;
    }

    private static void processHSSF(Sheet sheet, List<TreasureTransactionEntity> result, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow) {

        int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
        int realEndRow = endRow != null ? Math.min(physicalNumberOfRows, endRow) : physicalNumberOfRows;

        for (int i = startRow + 1; i < realEndRow; i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                TreasureTransactionEntity entity = extracted(reflectMap, row, null);
                if(entity != null){
                    result.add(entity);
                }
            }
        }
    }

    private static void processXSSF(org.dhatim.fastexcel.reader.Sheet sheet, List<TreasureTransactionEntity> result, Map<String, List<Integer>> reflectMap, Integer startRow, Integer endRow) {

        int i = -1;
        List<org.dhatim.fastexcel.reader.Row> rows;
        try {
            rows = sheet.read();
        } catch (IOException e) {
            log.error("读取Sheet数据失败: {}", e.getMessage(), e);
            throw new RuntimeException("读取Sheet数据失败", e);
        }
        for (org.dhatim.fastexcel.reader.Row row : rows) {
            i++;
            if (i < startRow + 1) {
                continue; // 跳过起始行之前的行（如表头）
            }
            if (endRow != null && i >= endRow) {
                break; // 到达结束行则停止
            }
            if (row != null) {
                TreasureTransactionEntity entity = extracted(reflectMap, row, null);
                if(entity != null){
                    result.add(entity);
                }

            }
        }
    }

    /**
     * 判断字符串是否全0
     * @param str 字符串
     * @return 是否全0
     */
    public static boolean isAllZeros(String str) {
        if (str == null || str.isEmpty()) {
            return false; // 根据需求可改为 true 或 false
        }
        return str.matches("^0+$");
    }

    /**
     * 处理全0的情况
     * @param accountNumber 账号
     * @return 处理后的账号
     */
    private static String sanitizeAccountNumber(String accountNumber) {
        if (isAllZeros(accountNumber)) {
            return "";
        }
        return accountNumber;
    }

    /**
     * 读取excel 已知表头行获取银行流水交易信息对象集合*
     *
     * @param reflectMap   映射行字典
     * @param rowOne       读取的行
     * @param excelHeadMap 表头
     * @param <T>          两种类型的excel的行
     * @return excel行对象
     */
    public static <T> TreasureTransactionEntity extracted(Map<String, List<Integer>> reflectMap, T rowOne, Map<String, Integer> excelHeadMap) {
        TreasureTransactionEntity infoEntity = new TreasureTransactionEntity();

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


        String borrowFlag = "";
        if (reflectMap.containsKey(TreasureTransformRuleConstants.BORROW_FLAG)) {
            try {
                List<Integer> colList = reflectMap.get(TreasureTransformRuleConstants.BORROW_FLAG);
                if (!colList.isEmpty()) {
                    if (ObjectUtil.equals(colList.size(), 2)) {
                        BigDecimal incomeTmpValue = BigDecimal.ZERO;
                        Method getCell = rowOne.getClass().getDeclaredMethod("getCell", int.class);
                        String incomeTmpStr = getCellValueStrSafe(getCell.invoke(rowOne, colList.getFirst()));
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
                        Method getCell = rowOne.getClass().getDeclaredMethod("getCell", int.class);
                        for (Integer col : colList) {
                            strList.add(getCellValueStrSafe(getCell.invoke(rowOne, col)));
                        }
                        borrowFlag = transferBorrowFlag(strList.stream().map(String::valueOf).filter(StrUtil::isNotBlank).collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR)));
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
        System.out.println("交易时间为:"+tradingTime);


        currentCard = sanitizeAccountNumber(currentCard);
        tradingCounterpartyCard = sanitizeAccountNumber(tradingCounterpartyCard);
        currentCount = sanitizeAccountNumber(currentCount);
        tradingCounterpartyCount = sanitizeAccountNumber(tradingCounterpartyCount);
        queryCardNumber = sanitizeAccountNumber(queryCardNumber);

        if(StrUtil.isBlank(currentCard)&&StrUtil.isBlank(currentCount)&&StrUtil.isBlank(tradingCounterpartyCount)&&StrUtil.isBlank(queryCardNumber)&&StrUtil.isBlank(tradingCounterpartyCard)){
            return null;
        }

        if(BigDecimal.ZERO.compareTo(amount)==0){
            return null;
        }


        // 获取目标单元格的值并存进对象中
        infoEntity.setFeedbackUnit(feedbackUnit)
                .setName(name).setIdCard(idCard)
                .setQueryCardNumber(queryCardNumber)
                .setCurrentCount(currentCount)
                .setCurrentCard(currentCard)
                .setBorrowFlag(borrowFlag)
                .setCurrencyType(currencyType)
                .setAmount(amount)
                .setBalance(balance)
                .setTradingTime(tradingTime)
                .setSerialNumber(serialNumber)
                .setTradingCounterpartyName(tradingCounterpartyName)
                .setTradingCounterpartyCount(tradingCounterpartyCount)
                .setTradingCounterpartyCard(tradingCounterpartyCard)
                .setTradingCounterpartyIdCard(tradingCounterpartyIdCard)
                .setTradingCounterpartyBalance(tradingCounterpartyBalance)
                .setTradingCounterpartyBank(tradingCounterpartyBank)
                .setTransactionProxyName(transactionProxyName)
                .setTransactionAddress(transactionAddress)
                .setCompanyName(companyName).setRemarks(remarks);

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
            number = number.setScale(2, RoundingMode.HALF_UP);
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
            // 1. 首先尝试直接使用Hutool解析（处理标准日期格式）
            return LocalDateTimeUtil.of(cn.hutool.core.date.DateUtil.parse(timeStr));
        } catch (Exception e) {
            try {
                // 2. 检查是否为Excel序列号格式（数字格式的字符串）
                String trimmedTimeStr = timeStr.trim();
                if (trimmedTimeStr.matches("\\d+(\\.\\d+)?")) {
                    BigDecimal serialNumber = new BigDecimal(trimmedTimeStr);

                    // 验证是否在合理范围内（Excel日期范围大约是1900-2100年）
                    if (serialNumber.compareTo(BigDecimal.ONE) >= 0 &&
                            serialNumber.compareTo(new BigDecimal("2958465")) <= 0) {
                        // Excel日期系统：基于1900年1月1日（但要考虑Excel的1900年闰年bug）
                        // 实际计算基于1899年12月30日更为准确
                        java.time.LocalDate baseDate = java.time.LocalDate.of(1899, 12, 30);

                        // 分离整数部分（日期）和小数部分（时间）
                        BigDecimal days = new BigDecimal(serialNumber.intValue());
                        BigDecimal fractionalDay = serialNumber.subtract(days);

                        // 计算日期部分
                        java.time.LocalDate targetDate = baseDate.plusDays(days.longValue());

                        // 计算时间部分
                        // 小数部分 * 24小时 * 60分钟 * 60秒 * 1000000000纳秒
                        long nanoOfDay = fractionalDay.multiply(new BigDecimal(24 * 60 * 60 * 1000000000L))
                                .longValue();

                        // 确保nanoOfDay在有效范围内
                        if (nanoOfDay >= 0 && nanoOfDay <= 86399999999999L) {
                            java.time.LocalTime targetTime = java.time.LocalTime.ofNanoOfDay(nanoOfDay);
                            return targetDate.atTime(targetTime);
                        } else {
                            // 如果时间部分无效，只使用日期部分
                            return targetDate.atStartOfDay();
                        }
                    }
                }

                // 3. 对于非序列号的日期字符串，替换中文字符后尝试解析
                String processedTimeStr = trimmedTimeStr.replace("年", "-").replace("月", "-").replace("日", " ");
                processedTimeStr = processedTimeStr.replace("时", ":").replace("分", ":").replace("秒", "");

                // 尝试解析处理后的字符串
                return LocalDateTimeUtil.of(cn.hutool.core.date.DateUtil.parse(processedTimeStr));
            } catch (Exception ex) {
                log.warn("getExcelCellLocalDateTimeValue 【ERROR】: {}，原始字符串: {}", ex.getMessage(), timeStr);
                return null;
            }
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


    private static int countNonEmptyCells(Row row) {
        int nonEmptyCount = 0;
        for (Cell cell : row) {
            if (cell == null||StrUtil.isBlank(getCellValueStrSafe(cell))) continue;

            if (isCellNonEmpty(cell)) {
                nonEmptyCount++;
            }
        }
        return nonEmptyCount;
    }

    private static int countNonEmptyCells(org.dhatim.fastexcel.reader.Row row) {
        int nonEmptyCount = 0;
        for (org.dhatim.fastexcel.reader.Cell cell : row) {
            if (cell == null||StrUtil.isBlank(getCellValueStrSafe(cell))) continue;
            if (isCellNonEmpty(cell)) {
                nonEmptyCount++;
            }
        }
        return nonEmptyCount;
    }

    private static boolean isCellNonEmpty(Object cell) {
        if (cell == null) {
            return false;
        }

        return switch (cell) {
            // Apache POI 的 Cell
            case Cell poiCell -> switch (poiCell.getCellType()) {
                case STRING -> !poiCell.getStringCellValue().trim().isEmpty();
                case NUMERIC, BOOLEAN -> true;
                case FORMULA -> !poiCell.getCellFormula().trim().isEmpty();
                case BLANK -> false;
                default -> false;
            };

            // FastExcel 的 Cell
            case org.dhatim.fastexcel.reader.Cell fastCell -> switch (fastCell.getType()) {
                case STRING -> !fastCell.asString().trim().isEmpty();
                case NUMBER, BOOLEAN -> true;
                case FORMULA -> !fastCell.getFormula().trim().isEmpty();
                case EMPTY -> false;
                default -> false;
            };

            // 未知类型，默认视为空
            default -> false;
        };
    }

    public static <T> boolean isRowEmpty(T row) {
        if (row == null) {
            return true;
        }

        int lastCellNum;
        if (row instanceof org.apache.poi.ss.usermodel.Row modelRow) {
            lastCellNum = modelRow.getLastCellNum();
        } else if (row instanceof org.dhatim.fastexcel.reader.Row modelRow) {
            lastCellNum = modelRow.getCellCount();
        } else {
            return true;
        }

        for (int c = 0; c < lastCellNum; c++) {
            Object cell;
            if (row instanceof Row modelRow) {
                cell = modelRow.getCell(c);
            } else {
                org.dhatim.fastexcel.reader.Row modelRow = (org.dhatim.fastexcel.reader.Row) row;
                cell = modelRow.getCell(c);
            }

            if (cell == null) {
                continue;
            }

            String text;
            if (cell instanceof org.apache.poi.ss.usermodel.Cell modelCell) {
                text = modelCell.toString().trim();
            } else {
                org.dhatim.fastexcel.reader.Cell modelCell = (org.dhatim.fastexcel.reader.Cell) cell;
                text = modelCell.getText() != null ? modelCell.getText().trim() : "";
            }

            if (!text.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public static int countRow(Row row) {
        if (row == null) {
            return 0;
        }

        int count = 0;
        for (Cell cell : row) {
            if (cell == null || cell.getCellType() == CellType.BLANK) {
                continue;
            }

            String cellValue = cell.toString().trim();
            if (!cellValue.isEmpty()) {
                count++;
            }
        }

        return count;
    }

    public static int countRow(org.dhatim.fastexcel.reader.Row row) {
        if (row == null) {
            return 0;
        }

        int count = 0;
        int lastCellNum = row.getCellCount();
        for (int c = 0; c < lastCellNum; c++) {
            org.dhatim.fastexcel.reader.Cell cell = row.getCell(c);
            if (cell == null|| cell.getType() == org.dhatim.fastexcel.reader.CellType.EMPTY) {
                continue;
            }
            String text = cell.getText();
            if (text != null && !text.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    private static <T> String extractField(Map<String, List<Integer>> reflectMap, T rowOne, String fieldKey) {
        if (!reflectMap.containsKey(fieldKey)) {
            return "";
        }
        try {
            List<Integer> colList = reflectMap.get(fieldKey);
            if (colList.isEmpty()) {
                return "";
            }
            List<String> strList = new ArrayList<>();
            Method getCell = rowOne.getClass().getDeclaredMethod("getCell", int.class);
            for (Integer col : colList) {
                strList.add(getCellValueStrSafe(getCell.invoke(rowOne, col)));
            }
            return strList.stream().map(String::valueOf).filter(StrUtil::isNotBlank).collect(Collectors.joining(TreasureTransformRuleConstants.REMARK_SEPARATOR_STR));
        } catch (Exception e) {
            return "";
        }
    }

    private static <T> BigDecimal extractBigDecimal(Map<String, List<Integer>> reflectMap, T rowOne, String fieldKey, Map<String, Integer> excelHeadMap) {
        if (!reflectMap.containsKey(fieldKey)) {
            return null;
        }

        try {
            List<Integer> colList = reflectMap.get(fieldKey);
            if (colList.isEmpty()) {
                return null;
            }
            BigDecimal result = BigDecimal.ZERO;
            Method getCell = rowOne.getClass().getDeclaredMethod("getCell", int.class);
            for (Integer col : colList) {
                String tmpStr = getCellValueStrSafe(getCell.invoke(rowOne, col));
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
                                    excelCellNumberValue = excelCellNumberValue.divide(new BigDecimal(100), RoundingMode.HALF_UP);
                                }
                            }
                        }
                    }
                    result = result.add(excelCellNumberValue);
                }
            }
            return result;
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private static <T> LocalDateTime extractLocalDateTime(Map<String, List<Integer>> reflectMap, T rowOne, String fieldKey) {
        if (!reflectMap.containsKey(fieldKey)) {
            return null;
        }
        try {
            List<Integer> colList = reflectMap.get(fieldKey);
            if (colList.isEmpty()) {
                return null;
            }
            String tradingTimeStr = "";
            Method getCell = rowOne.getClass().getDeclaredMethod("getCell", int.class);
            if (colList.size() == 1) {
                tradingTimeStr = getCellValueStrSafe(getCell.invoke(rowOne, colList.getFirst()));
                System.out.println("时间: " + tradingTimeStr);
            } else if (colList.size() == 2) {
                String tmpDateStr = getCellValueStrSafe(getCell.invoke(rowOne, colList.get(0)));
                String tmpTimeStr = replaceCharLimited(getCellValueStrSafe(getCell.invoke(rowOne, colList.get(1))), '.', ':', 3);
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
        } catch (Exception e) {
            return getExcelCellLocalDateTimeValue("");
        }


    }


    private static <T> String getCellValueStrSafe(T cell) {
        try {

            String str = getCellValueStr(cell).replaceAll("\\.00$", "")
                    .replaceAll("([0-9]+)\\.0+$", "$1");
            if(StrUtil.isNotBlank(str)&&str.matches("^-+$")){
                return "";
            }
            return str;
        } catch (Exception e) {
            return "";
        }
    }





    private static <T> void getExcel2023LListByReadExcel(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap,  Class<T> clazz, List<T> infoList) throws Exception {
        if (in == null) {
            log.warn("getTransactionInfoListByReadExcel {}的Excel工作薄为空！", treasureFile.getFileName());
            return;
        }
        try (Workbook workbook = new HSSFWorkbook(in)) {
            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
            if (sheet == null) {
                log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                return;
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
                    extracted2(reflectMap, infoList, row, clazz);
                } catch (Exception e) {
                    log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                }
            }
        } catch (Exception e) {
            log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
            throw e;
        }
    }

    private static <T> void getExcel2007LListByReadExcel(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap,  Class<T> clazz, List<T> infoList) throws Exception {
        if (in == null) {
            log.warn("getTransactionInfoListByReadExcel {}的Excel工作薄为空！", treasureFile.getFileName());
            return;
        }
        try (ReadableWorkbook workbook = new ReadableWorkbook(in)) {

            org.dhatim.fastexcel.reader.Sheet sheet = workbook.getSheet(treasureFile.getSheetNum()).orElse(null);
            if (sheet == null) {
                log.warn("工作表为空，sheet编号: {}", treasureFile.getSheetNum());
                return;
            }
            boolean headerSkipped = false;
            List<org.dhatim.fastexcel.reader.Row> rows = sheet.read();
            for (org.dhatim.fastexcel.reader.Row row : rows) {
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
                    extracted2(reflectMap, infoList, row,  clazz);
                } catch (Exception e) {
                    log.warn("解析Excel行失败，行号: {}, 错误: {}", row.getRowNum(), e.getMessage(), e);
                }
            }
        } catch (Exception e) {
            log.error("读取Excel文件时发生错误，文件名: {}", treasureFile.getFileName(), e);
            throw e;
        }
    }


    public static <T> List<T> getTreasureRelationListByReadExcel(InputStream in, TreasureFileEntity treasureFile, Map<String, List<Integer>> reflectMap, Class<T> clazz) throws Exception {
        log.info("==> getTransactionInfoListByReadExcel");
        List<T> infoList = new ArrayList<>();
        String fileType = treasureFile.getFileName().substring(treasureFile.getFileName().lastIndexOf(".")).toLowerCase();
        if (EXCEL_2003L.equals(fileType)) {
            getExcel2023LListByReadExcel(in, treasureFile, reflectMap, clazz, infoList);
        } else if (EXCEL_2007U.equals(fileType)) {
            getExcel2007LListByReadExcel(in, treasureFile, reflectMap, clazz, infoList);
        }
        log.info("==> getTransactionInfoListByReadExcelMultiple 完成，共解析 {} 条数据", infoList.size());
        return infoList;
    }

    private static <T> void extracted2(Map<String, List<Integer>> reflectMap, List<T> infoList, Row row, Class<T> clazz) throws Exception {
        T infoEntity = clazz.getConstructor().newInstance();
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            if (field.getType().equals(String.class)) {
                field.setAccessible(true);
                field.set(infoEntity, extractField(reflectMap, row, field.getName()));
            }
            if (field.getType().equals(Long.class)) {
                field.setAccessible(true);
                field.set(infoEntity, extractLong(reflectMap, row, field.getName()));
            }
            if (field.getType().equals(LocalDateTime.class)) {
                field.setAccessible(true);
                field.set(infoEntity, extractLocalDateTime(reflectMap, row, field.getName()));
            }
        }
        infoList.add(infoEntity);
    }

    private static <T> void extracted2(Map<String, List<Integer>> reflectMap, List<T> infoList, org.dhatim.fastexcel.reader.Row row, Class<T> clazz) throws Exception {
        T infoEntity = clazz.getConstructor().newInstance();
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            if (field.getType().equals(String.class)) {
                field.setAccessible(true);
                field.set(infoEntity, extractField(reflectMap, row, field.getName()));
            }
            if (field.getType().equals(Long.class)) {
                field.setAccessible(true);
                field.set(infoEntity, extractLong(reflectMap, row, field.getName()));
            }
            if (field.getType().equals(LocalDateTime.class)) {
                field.setAccessible(true);
                field.set(infoEntity, extractLocalDateTime(reflectMap, row, field.getName()));
            }
        }
        infoList.add(infoEntity);
    }

    private static <T> Long extractLong(Map<String, List<Integer>> reflectMap, T row, String name) {
        if (!reflectMap.containsKey(name)) {
            return null;
        }
        try {
            List<Integer> colList = reflectMap.get(name);
            if (colList.isEmpty()) {
                return null;
            }
            Long strList = null;
            Method getCell = row.getClass().getMethod("getCell", int.class);
            for (Integer col : colList) {
                Object cell = getCell.invoke(row, col);
                String cellValue = getCellValueStrSafe(cell); // 假设已有此工具方法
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
