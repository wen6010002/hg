package cn.szhg.videoanalysisweb.domain.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoChangeVo implements Serializable {

    private String id;
    private String place;
    private String time;
    private String image;
}
