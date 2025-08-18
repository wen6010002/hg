package cn.szhg.profile.executiveAnalysis.domain.entity;


import lombok.Data;

import java.util.List;

/**
 * 饼图
 * @param <T>
 */
@Data
public class EchartOption<T> {
    List<String> legend;

    List<String> xaxisData;

    List<EchartSeries<T>> seriesData;
}
