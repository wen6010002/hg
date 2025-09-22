package cn.szhg.profile.domain.entity;

import lombok.Data;
import java.util.List;

/**
 * 行权痕迹ECharts图表系列数据实体类
 * 用于封装行权痕迹模块中的图表系列数据
 *
 * @author jinwuang
 * @param <T> 数据类型
 */
@Data
public class EchartSeries<T> {
    /**
     * 系列名称
     * 用于标识图表中该数据系列的名称，在图例中显示
     */
    private String name;

    /**
     * 系列数据列表
     * 包含该系列的具体数据值，用于在图表中绘制数据点
     */
    private List<T> data;

    /**
     * 系列值
     * 用于存储单个值类型的数据，如饼图中各部分的数值
     */
    private T value;
}
