package cn.szhg.videoanalysisweb.domain.vo;

import cn.szhg.videoanalysisweb.domain.dto.IntervalDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaceMapVo implements Serializable {

    private String place;

    private String allStartTime;

    private String allEndTime;


    private List<IntervalDto> interval;
}
