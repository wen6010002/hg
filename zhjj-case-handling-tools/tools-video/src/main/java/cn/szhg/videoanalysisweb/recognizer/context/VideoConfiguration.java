package cn.szhg.videoanalysisweb.recognizer.context;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VideoConfiguration {

    private String videoPath;

    private Integer speed;

    private double frameRate;

    private String caseId;

}
