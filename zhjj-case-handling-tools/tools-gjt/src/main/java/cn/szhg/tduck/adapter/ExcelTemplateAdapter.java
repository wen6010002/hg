package cn.szhg.tduck.adapter;

import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;

import java.util.List;

public interface ExcelTemplateAdapter extends FileTemplateAdapter{
    List<TreasureTransactionEntity> matchTemplate(TreasureFileEntity treasureFile) throws Exception;
}
