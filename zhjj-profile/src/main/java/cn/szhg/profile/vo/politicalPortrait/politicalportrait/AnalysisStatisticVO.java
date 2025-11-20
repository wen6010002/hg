package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 分析统计视图对象
 * 继承自智慧大脑的异常线索VO，增加大数据分析相关字段
 *
 * @author jinwuang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AnalysisStatisticVO extends AbnormalCluesVo {

    /**
     * 大数据分析异常数据
     */
    private Integer analysisSuspectedSum;
}
