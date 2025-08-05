package cn.szhg.tduck.handle;

import cn.szhg.tduck.treasure.dto.TreasureTransactionDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;


public interface ExcelStreamHandle {

    /**
     * 获取规则信息
     */
    void queryExcelHeadRule(TreasureFileEntity treasureFile);

    /**
     * 异步提取表格数据
     */
    TreasureTransactionDto readExcel(TreasureFileEntity treasureFile);


    /**
     * 数据入库
     */
    void saveBatchExcelData(TreasureTransactionDto repeatDto);




}
