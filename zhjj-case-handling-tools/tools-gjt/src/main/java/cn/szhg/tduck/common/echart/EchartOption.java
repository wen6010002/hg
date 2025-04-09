package cn.szhg.tduck.common.echart;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.util.List;
import java.util.Set;

/**
 * @author ZHIMENG
 */
@Schema(description = "图配置项数据")
@Data
@FieldNameConstants
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class EchartOption<T> {
    /**
     * 图例组件数据*
     */
    Set<String> legend;
    /**
     * x轴数据*
     */
    List<String> xAxisData;
    /**
     * 图组件系列数据*
     */
    List<EchartSeries<T>> seriesData;
}
