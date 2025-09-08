//package cn.szhg.tduck.adapter.reader;
//
//import org.dhatim.fastexcel.reader.ReadableWorkbook;
//
//import java.io.InputStream;
//import java.util.Collections;
//import java.util.List;
//
//public class FastExcelReader implements ExcelReader {
//
//    @Override
//    public Object createWorkbook(InputStream in) throws Exception {
//        return new ReadableWorkbook(in);
//    }
//
//    @Override
//    public List<Object> getRows(Object workbook, int sheetNum) throws Exception {
//        ReadableWorkbook rwb = (ReadableWorkbook) workbook;
//        org.dhatim.fastexcel.reader.Sheet sheet = rwb.getSheet(sheetNum).orElse(null);
//        if (sheet == null) return Collections.emptyList();
//        return sheet.read();
//    }
//}
