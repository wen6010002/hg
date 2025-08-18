package cn.szhg.profile.politicalPortrait.domain.entity.career;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 饼图
 * @param <T>
 */
@Data
public class EchartOption<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    List<String> legend;
    List<String> xaxisData;
    List<EchartSeries<T>> seriesData;
}
