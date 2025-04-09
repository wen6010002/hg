package cn.szhg.tduck.treasure.handler;



import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.TreasureTransactionEntity;

import java.util.List;

public interface FileTemplateService {



     List<TreasureTransactionEntity> exportTemplate(TreasureFileEntity treasureFile) throws Exception;
}
