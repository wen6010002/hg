package cn.szhg.tduck.police.dto;


import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PoliceTransactionDto {

    private String caseId;

    private String fileId;

    private List<PeopleCensusEntity> infoList;
}
