package cn.szhg.videoanalysisweb.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("video_box")
public class VideoBoxEntity extends BaseEntity {


    /**
     * 视频id
     */
    private String videoId;

    /**
     * 框的左上角横坐标
     */
    private String boxX;

    /**
     * 框的左上角纵坐标
     */
    private String boxY;

    /**
     * 高度占比
     */
    private String boxHeight;

    /**
     * 宽度占比
     */
    private String boxWidth;


    /**
     *  类型
     */
    private String type;



}
