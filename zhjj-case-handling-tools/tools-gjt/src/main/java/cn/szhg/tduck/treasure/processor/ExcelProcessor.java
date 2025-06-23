package cn.szhg.tduck.treasure.processor;

import org.apache.poi.ss.formula.functions.T;

import java.util.List;

public interface ExcelProcessor<T> extends OfficeProcessor{

    /**
     * 匹配数据表头
     */
    void matchHeader();


    /**
     * 读取数据数据
     */
    List<T> readDate();


    /**
     * 数据填充
     */
    List<T> supplementaryDate();

    /**
     * 数据入库
     */
    void saveBatch();

    /**
     * 数据重复计算
     */
    void dataDuplicationCalculation();

}
