package cn.szhg.videoanalysisweb.yolo.out;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class VideoOutput {
    /**
     * 视频开始帧
     */
    private Integer startFrame;

    private String startFrameUrl;
    /**
     * 视频结束帧
     */
    private Integer endFrame;

    private String endFrameUrl;

    private Double confidence;
}
