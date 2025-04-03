package cn.szhg.tduck.treasure.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * TreasureGptAnalysisItemDTO
 *
 * @author WuChaoRun
 * @createTime 2025/2/24 14:40:55
 */
@Data
public class TreasureGptAnalysisItemDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String caseId;
    @NotBlank
    private String name;
    @NotBlank
    private String tradingCounterpartyName;
    private String relation;
    @NotBlank
    private String borrowFlag;
    @NotBlank
    private String tradeSumAmount;
    @NotNull
    private Integer tradeCount;
}
