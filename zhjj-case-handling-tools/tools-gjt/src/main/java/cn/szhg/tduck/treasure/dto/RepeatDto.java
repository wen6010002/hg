package cn.szhg.tduck.treasure.dto;




import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;


// todo 和 TreasureTransactionDto 重复
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RepeatDto implements Serializable {

    private String caseId;
    private String fileId;

    private List<TreasureTransactionEntity> infoList;

}
