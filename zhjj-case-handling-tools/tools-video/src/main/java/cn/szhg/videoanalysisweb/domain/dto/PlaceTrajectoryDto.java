package cn.szhg.videoanalysisweb.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlaceTrajectoryDto {
    private String plate;

    private List<PlaceMapDto> plateData;
}
