package cn.szhg.profile.politicalPortrait.vo.politicalportrait;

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
     * 异常数据
     */
    private Integer suspectedProblemSum;

    /**
     * 已核实数
     */
    private Integer verifiedSum;

    /**
     * 疑似线索数
     */
    private Integer toClueSum;


    /**
     * 大数据分析异常数据
     */
    private Integer analysisSuspectedSum;
}
