package cn.szhg.tduck.treasure.entity;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * TreasureGptAnalysisDTO
 *
 * @author WuChaoRun
 * @createTime 2025/2/24 14:40:16
 */
@Data
public class TreasureGptAnalysisDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @NotEmpty
    private List<TreasureGptAnalysisItemDTO> items;
}
