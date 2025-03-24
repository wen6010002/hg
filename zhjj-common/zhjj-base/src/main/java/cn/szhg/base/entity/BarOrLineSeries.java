package cn.szhg.base.entity;


import lombok.Data;

import java.util.List;

@Data
public class BarOrLineSeries {

    /**
     * 名称
     */
    private String name;

    /**
     * 对应数据
     */
    private List<Number> data;
}
