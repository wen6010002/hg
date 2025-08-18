package cn.szhg.profile.executiveAnalysis.domain.entity;


import lombok.Data;
import java.util.List;

@Data
public class EchartSeries<T> {
    private String name;
    private List<T> data;
    private T value;
}
