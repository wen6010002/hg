package cn.szhg.profile.politicalportrait.vo.politicalportrait;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
public class AnalysisStatisticVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 疑似问题数
     */
    private Integer suspectedProblemSum;

    /**
     * 已核实数
     */
    private Integer verifiedSum;

    /**
     * 转线索数
     */
    private Integer toClueSum;
}
