package cn.szhg.tduck.treasure.dto;

import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import lombok.Data;

import java.util.List;

@Data
public class DuplicateDto {

    public String hashCodeStr;

    public List<TreasureTransactionEntity> transactionEntities;
}
