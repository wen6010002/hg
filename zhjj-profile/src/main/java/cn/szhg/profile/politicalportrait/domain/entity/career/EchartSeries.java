package cn.szhg.profile.politicalportrait.domain.entity.career;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class EchartSeries<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String name;
    private List<T> data;
    private T value;
}
