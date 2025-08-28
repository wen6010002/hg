package cn.szhg.videoanalysisweb.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlaceMapDto implements Serializable {
    private String image;
    private String time; // 时间格式为 "yyyy-MM-dd HH:mm:ss"
    private String location;
}
