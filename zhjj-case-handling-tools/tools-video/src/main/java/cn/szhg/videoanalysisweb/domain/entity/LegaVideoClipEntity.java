package cn.szhg.videoanalysisweb.domain.entity;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.*;
import lombok.experimental.Accessors;

@Data
@TableName("video_clip")
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@ToString
public class LegaVideoClipEntity extends BaseEntity {


    private String caseId;


    private String startTime;

    private String endTime;


    private String videoId;
    // 车牌
    private String plate;

    private String plateForeign;

    //地点这个属性表有，但是实体类没写 地点
    private String location;


    /**
     * 视频开始帧
     */
    private String startFrame;

    private String startFrameUrl;
    /**
     * 视频结束帧
     */
    private String endFrame;

    private String endFrameUrl;

    private String confidence;

    private String color;
    private String label;
    private String tagShowNum;

    private String tagRemark;

    @TableField(exist = false)
    private String ids;


    @TableField(exist = false)
    private String filePath;

    //    @TableField(exist = false)
    private String type;

    //    @TableField(exist = false)
    private String something;

    private String tempVideoFilePath;

    private String point1_x;
    private String point1_y;
    private String point2_x;
    private String point2_y;
    private String point3_x;
    private String point3_y;
    private String point4_x;
    private String point4_y;
}
