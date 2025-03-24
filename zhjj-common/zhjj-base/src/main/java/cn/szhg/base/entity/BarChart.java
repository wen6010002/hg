package cn.szhg.base.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BarChart<T extends Number> {

    private List<String> xAxis;

    private List<T> series;
}
