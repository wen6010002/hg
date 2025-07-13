//package cn.szhg.tduck.treasure.service;
//
//import org.apache.commons.lang3.StringUtils;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.stream.Collectors;
//
///**
// * @deprecated:江苏银行文档提取
// *
// *
// * */
//public class JiangSuExcelReadHandler implements ExcelReadHandler {
//    @Override
//    public Integer headerSniffing(String path,String sheetName) throws IOException {
//        // 1.读取到 excel表格
//        InputStream inputStream = new FileInputStream("path/to/excel.xlsx");
//        Workbook workbook = new XSSFWorkbook(inputStream);
//        Sheet sheet = StringUtils.isNotBlank(sheetName) ? workbook.getSheet(sheetName) : workbook.getSheetAt(0);
//        // 2.获取数据库中的对应表头信息list
//
//        // todo 改成获取真实的值 key为数据库字端名 value 为 excel表头
//        HashMap<String, String> map = new HashMap<>();
//        //获取所有的value 然后与读取的excel进行匹配
//        List<String> needHeader = new ArrayList<>(map.values());
//
//        int totalRows = sheet.getPhysicalNumberOfRows();
//        for (int i = 0; i < totalRows; i++) {
//            Row row = sheet.getRow(totalRows);
//            List<String> rowList = new ArrayList<>();
//            //转换为List数组
//            for (int cellNum = 1; cellNum <= row.getLastCellNum(); cellNum++){
//                rowList.add(row.getCell(cellNum).toString());
//            }
//            // 取交集
//            List<String> difference = rowList.stream()
//                    .filter(header -> needHeader.contains(header))
//                    .collect(Collectors.toList());
//            // 判断匹配度
//            // 3. 对每行进行逐个匹配
//            double matchingDegree =  (double) difference.size() / needHeader.size();
//            // 4. 匹配度大于xx% 获取该行的行数 存储起来
//
//            return  matchingDegree > 0.5 ? i :-1;
//        }
//        return -1;
//    }
//
//    @Override
//    public Boolean readData(String path) {
//        // 5. 根据行数进行向下读取
//
//        // 6.获取常量值
//
//        // 7.填充数据得到Java object
//
//
//        return null;
//    }
//
//    @Override
//    public Boolean readHeader(String path,String sheetName) throws IOException {
//        // 1.读取到 excel表格
//        InputStream inputStream = new FileInputStream("path/to/excel.xlsx");
//        Workbook workbook = new XSSFWorkbook(inputStream);
//        //todo 考虑多个sheet 多个sheet使用多线程进行处理
//        Sheet sheet = StringUtils.isNotBlank(sheetName) ? workbook.getSheet(sheetName) : workbook.getSheetAt(0);
//        int totalRows = sheet.getPhysicalNumberOfRows();
//
//        // 获取需要的表头 todo 如果条件运行 可以直接读取到常量的数据
//        HashMap<String, String> map = new HashMap<>();
//        //获取所有的value 然后与读取的excel进行匹配
//        List<String> needHeader = new ArrayList<>(map.values());
//
//        // 2.先读取常量值
//        // 对行进行预读
//        int startCell = -1;
//        int endCell = -1;
//        for (int i = 0; i < totalRows; i++) {
//            Row row = sheet.getRow(totalRows);
//            List<String> rowList = new ArrayList<>();
//            //转换为List数组
//            for (int cellNum = 1; cellNum <= row.getLastCellNum(); cellNum++){
//                rowList.add(row.getCell(cellNum).toString());
//            }
//            // 取交集
//            List<String> difference = rowList.stream().filter(header -> needHeader.contains(header)).collect(Collectors.toList());
//            // 判断匹配度
//            // 对每行进行逐个匹配
//            double matchingDegree =  (double) difference.size() / needHeader.size();
//            //匹配度大于xx% 获取该行的行数 todo 也可以换成其他条件
//            if(matchingDegree > 0.5){
//                // 记录开始行号
//                startCell = i;
//            }
//            if(startCell > -1 && matchingDegree > 0.5){
//                // 获取最后一行
//                endCell = i-1;
//            }
//        }
//        // 3.读取数据 从 endCell的行进行读取
//
//        return null;
//    }
//}
