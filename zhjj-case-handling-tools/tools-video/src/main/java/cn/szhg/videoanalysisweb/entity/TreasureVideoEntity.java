package cn.szhg.videoanalysisweb.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.apache.calcite.avatica.remote.Service;

import java.util.List;
import java.util.Map;

/**
 * 视频浓缩系统-文件 treasure_video
 *
 * @author wuchaorun
 */
@Data
@TableName("treasure_video")
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureVideoEntity extends BaseEntity {



    /**
     * 所属专案id
     */
    private String caseId;



    /**
     * 视频时长
     */
    private String videoTime;


    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件路径
     */
    private String filePath;


    /**
     * 第一帧的图片数据base64
     */
    private String imgData;

    /**
     * 总帧数
     */
    private String frameCount;
    /**
     * 帧率
     */
    private String frameRate;

    /**
     * 视频推理状态（0:等待推理;1:推理中;2:完成;3:异常;4:中断，已重复）
     */
    private Integer status;

    @TableField(exist = false)
    private List<VideoBoxEntity> videoBoxs;

        /**
     * 请求参数 排序相关 { orderByColumn：column，isAsc：ascending}
     */
    @TableField(exist = false)
    @JsonIgnore
    private Map<String, Object> params;


}
