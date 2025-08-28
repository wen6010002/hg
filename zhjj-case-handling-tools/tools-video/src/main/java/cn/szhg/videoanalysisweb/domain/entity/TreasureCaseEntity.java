package cn.szhg.videoanalysisweb.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 视频浓缩系统-专案对象 treasure_case
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
@Data
@TableName("treasure_case")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureCaseEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 专案名称
     */
    private String caseName;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 推理速度
     */
    private Integer speed;


    /**
     * 识别类型
     */
    private String identifyType;


    /**
     * 文件列表
     */
    @TableField(exist = false)
    private List<TreasureVideoEntity> fileList;

    /**
     * 专案id
     */
    @TableField(exist = false)
    private String caseId;
    /**
     * 视频数量总数
     */
    @TableField(exist = false)
    private Long sumVideoCount;
    /**
     * 状态为【2：已完成】的视频数量
     */
    @TableField(exist = false)
    private Long successVideoCount;
}
