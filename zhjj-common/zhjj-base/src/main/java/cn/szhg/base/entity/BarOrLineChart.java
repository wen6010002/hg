package cn.szhg.base.entity;

import lombok.Data;

import java.util.List;

/**
 * 柱图或折线
 */
@Data
public class BarOrLineChart {

    /**
     * x轴
     */
    private List<String> xAxis;

    /**
     * 数据
     */
    private List<BarOrLineSeries> series;

}
