package cn.szhg.tduck.adapter.reader;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ApachePOIExcelReader implements ExcelReader {

    @Override
    public Object createWorkbook(InputStream in) throws IOException {
        return new HSSFWorkbook(in);
    }

    @Override
    public List<Object> getRows(Object workbook, int sheetNum) throws Exception {
        HSSFWorkbook hwb = (HSSFWorkbook) workbook;
        org.apache.poi.ss.usermodel.Sheet sheet = hwb.getSheetAt(sheetNum);
        List<Object> rows = new ArrayList<>();
        for (org.apache.poi.ss.usermodel.Row row : sheet) {
            rows.add(row);
        }
        return rows;
    }
}
