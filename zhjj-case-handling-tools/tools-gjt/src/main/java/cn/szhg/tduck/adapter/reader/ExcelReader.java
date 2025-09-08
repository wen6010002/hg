package cn.szhg.tduck.adapter.reader;

import com.microsoft.schemas.office.visio.x2012.main.RowType;

import java.io.InputStream;
import java.util.List;

public interface ExcelReader<T> {

    T createWorkbook(InputStream in) throws Exception;

    List<RowType> getRows(T workbook, int sheetNum) throws Exception;
}
