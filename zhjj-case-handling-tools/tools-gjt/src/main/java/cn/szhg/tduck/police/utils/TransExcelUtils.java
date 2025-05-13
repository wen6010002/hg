package cn.szhg.tduck.police.utils;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.police.constants.PoliceTransformRuleConstants;
import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import com.github.pjfanning.xlsx.StreamingReader;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.util.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


import static cn.szhg.tduck.treasure.util.TransactionExcelUtils.getCellValueStr;


@Slf4j
public class TransExcelUtils {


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

    private static final DataFormatter FORMATTER=new DataFormatter();

    private static final SimpleDateFormat DATE_FORMAT=new SimpleDateFormat("yyyy-MM-dd");


    /**
     * 获取IO流的数据，组装成List<List<Object>>对象
     * @param in
     * @param fileName
     * @return
     * @throws IOException
     */
    public static List<List<Object>> getListByExcel(InputStream in,String fileName) throws IOException {
        Workbook work=getWorkbook(in,fileName);
        if(ObjectUtil.isNull(work)){
            log.warn("getListByExcel {}的Excel工作薄为空！",fileName);
            return null;
        }
        List<List<Object>> list=new ArrayList<>();
        // 页数
        Sheet sheet;
        //行数
        Row row;
        //列数
        Cell cell;
        //遍历Excel中所有的sheet
        for (int i = 0; i < work.getNumberOfSheets(); i++) {
            sheet = work.getSheetAt(i);
            if (sheet == null) {
                continue;
            }
            //遍历当前sheet中的所有行
            for (int j = sheet.getFirstRowNum(); j <= sheet.getLastRowNum(); j++) {
                row = sheet.getRow(j);
                if (row == null) {
                    continue;
                }
                //遍历所有的列
                List<Object> li = new ArrayList<>();
                for (int y = row.getFirstCellNum(); y < row.getLastCellNum(); y++) {
                    cell = row.getCell(y);
                    li.add(getCellValueStr(cell));
                }
                list.add(li);
            }
        }
        return list;
    }

    /**
     * 根据文件后缀，自适应上传文件的版本*
     *
     * @param instr    文件流
     * @param fileName 文件名称
     * @return 自适应上传文件的版本 Workbook
     * @throws IOException 异常
     */
    public static  Workbook getWorkbook(InputStream instr,String fileName) throws IOException {
        IOUtils.setByteArrayMaxOverride(500000000);
        Workbook wb=null;
        String fileType=fileName.substring(fileName.lastIndexOf("."));
        if(EXCEL_2003L.equals(fileType)){
            wb=new HSSFWorkbook(instr);
        }else if(EXCEL_2007U.equals(fileType)){
            wb= StreamingReader.builder()
                    .rowCacheSize(10000)
                    .bufferSize(2048)
                    .open(instr);
        }else{
            log.warn("解析的文件格式有误！不是excel文件");
            throw new RuntimeException("解析的文件格式有误！不是excel文件");
        }
        return wb;
    }

    /**
     * 获取映射后的map
     * @param ruleMap
     * @param excelHeadMap
     * @return
     */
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




}
