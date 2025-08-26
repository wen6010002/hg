package cn.szhg.profile.executiveTrace.domain.entity;


import lombok.Data;
import java.util.List;

@Data
public class EchartSeries<T> {
    private String name;
    private List<T> data;
    private T value;
}
