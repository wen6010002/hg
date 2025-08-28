package cn.szhg.tduck.framework.excel.convert;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;

import java.util.List;

public class ListToStringConverter implements Converter<List<?>> {

    @Override
    @SuppressWarnings("unchecked")
    public Class<List<?>> supportJavaTypeKey() {
        return (Class<List<?>>) (Class<?>) List.class;
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        return CellDataTypeEnum.STRING;
    }

    @Override
    public List<?> convertToJavaData(ReadCellData<?>  cellData,
                                     ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        // 如果你需要读取 Excel 中逗号分隔的字符串再转成 List，可以在这里实现
        return null;
    }



    @Override
    public WriteCellData<String> convertToExcelData(List value,
                                                    ExcelContentProperty contentProperty,
                                                    GlobalConfiguration globalConfiguration) {
        if (value == null || value.isEmpty()) {
            return new WriteCellData<>("");
        }
        return new WriteCellData<>(String.join(",", value.toString()));
    }
}
