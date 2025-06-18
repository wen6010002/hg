package cn.szhg.tduck.treasure.handler;



import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;

import java.util.List;

public interface FileTemplateService {



     List<TreasureTransactionEntity> exportTemplate(TreasureFileEntity treasureFile) throws Exception;
}
