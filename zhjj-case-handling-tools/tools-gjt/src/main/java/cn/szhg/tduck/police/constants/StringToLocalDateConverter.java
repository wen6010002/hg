//package cn.szhg.tduck.police.constants;
//
//import com.alibaba.excel.converters.Converter;
//import com.alibaba.excel.converters.ReadConverterContext;
//import com.alibaba.excel.converters.WriteConverterContext;
//import com.alibaba.excel.enums.CellDataTypeEnum;
//import com.alibaba.excel.metadata.GlobalConfiguration;
//import com.alibaba.excel.metadata.data.CellData;
//import com.alibaba.excel.metadata.data.ReadCellData;
//import com.alibaba.excel.metadata.data.WriteCellData;
//import com.alibaba.excel.metadata.property.ExcelContentProperty;
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.time.format.DateTimeParseException;
//
//
//
//public class StringToLocalDateConverter implements Converter<LocalDate> {
//    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
//    @Override
//    public Class<LocalDate> supportJavaTypeKey() {
//        return LocalDate.class;
//    }
//
//    @Override
//    public CellDataTypeEnum supportExcelTypeKey() {
//        return CellDataTypeEnum.STRING; // 支持字符串类型
//    }
//
//    @Override
//    public LocalDate convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
//        if (cellData == null || !cellData.getType().equals(CellDataTypeEnum.STRING)) {
//            return null;
//        }
//        String dateStr = cellData.getStringValue();
//        try {
//            return LocalDate.parse(dateStr, FORMATTER);
//        } catch (DateTimeParseException e) {
//            throw new IllegalArgumentException("日期格式错误，期望格式为 yyyyMMdd，实际值：" + dateStr, e);
//        }
//    }
//
//    @Override
//    public WriteCellData<?> convertToExcelData(LocalDate value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
//        if (value == null) {
//            return new WriteCellData<>("");
//        }
//        return new WriteCellData<>(value.format(FORMATTER));
//    }
//
//
//}
