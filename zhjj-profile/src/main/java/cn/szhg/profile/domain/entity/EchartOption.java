package cn.szhg.profile.domain.entity;

import lombok.Data;
import java.util.List;

/**
 * 行权痕迹ECharts图表配置选项实体类
 * 用于封装行权痕迹模块中的图表配置信息
 *
 * @author jinwuang
 * @param <T> 数据类型
 */
@Data
public class EchartOption<T> {
    /**
     * 图例数据列表
     * 用于显示图表中不同系列的标识名称
     */
    List<String> legend;

    /**
     * X轴数据列表
     * 用于表示图表X轴上的刻度值或标签
     */
    List<String> xaxisData;

    /**
     * 系列数据列表
     * 包含图表中各个数据系列的具体数据和配置信息
     */
    List<EchartSeries<T>> seriesData;
}
