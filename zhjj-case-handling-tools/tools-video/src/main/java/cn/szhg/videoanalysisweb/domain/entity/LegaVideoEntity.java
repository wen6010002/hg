package cn.szhg.videoanalysisweb.domain.entity;

import cn.hutool.core.date.DatePattern;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 视频浓缩系统-文件 treasure_video
 *
 * @author wuchaorun
 */
@Data
@TableName("video")
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class LegaVideoEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 文件名称
     */
    private String fileName;


    /**
     * 帧数
     */
    private String frameCount;
    /**
     * 帧率
     */
    private String frameRate;

    /**
     * 文件大小
     */
    private String size;


    /**
     * 视频的识别时间
     **/
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime ocrTime;

}
