package cn.szhg.tduck.adapter.bankStream.impl;


import cn.szhg.tduck.adapter.bankStream.BankStreamTemplateAdapter;
import cn.szhg.tduck.treasure.annotation.Order;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Order(7)
@Component
public class NingBoFileTemplateAdapter extends BankStreamTemplateAdapter {

    @Override
    public List<TreasureTransactionEntity> matchTemplate(TreasureFileEntity treasureFile) throws Exception {
        return List.of();
    }
}
