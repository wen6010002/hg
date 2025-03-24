package cn.szhg.videoanalysisweb.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntervalDto implements Serializable {
    private String startTime;
    private String endTime;
    private String location;
}
