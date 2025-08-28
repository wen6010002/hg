package cn.szhg.tduck.treasure.dto;

import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DuplicateDto {

    public String hashCodeStr;

    public List<TreasureTransactionEntity> transactionEntities;
}
