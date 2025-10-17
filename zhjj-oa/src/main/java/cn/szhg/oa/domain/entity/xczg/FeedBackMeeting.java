package cn.szhg.oa.domain.entity.xczg;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * 反馈会议表
 * @TableName bus_feedback_meeting
 */
@Data
@TableName(value = "bus_feedback_meeting")
@EqualsAndHashCode(callSuper = true)
public class FeedBackMeeting extends BaseEntity implements Serializable {
    /**
     * 被巡查党组织Id
     */
    @TableField(value = "organization")
    private String organization;
    /**
     * 被巡查党组织
     */
    @TableField(value = "organization_name")
    private String organizationName;
    /**
     * 会议召开时间
     */
    @TableField(value = "start_time")
    private LocalDate startTime;
    /**
     * 巡察反馈意见
     */
    @TableField(value = "opinion")
    private String opinion;
    /**
     * 部门Id
     */
    @TableField(value = "dept_id")
    private String deptId;
    /**
     * 部门名称
     */
    @TableField(value = "dept_name")
    private String deptName;
    /**
     * 创建人
     */
    @TableField(value = "create_name")
    private String createName;
    /**
     * 文件路径
     */
    @TableField(value = "url")
    private String url;


    /**
     * 文件名称
     */
    @TableField(value = "file_name")
    private String fileName;


    /**
     * minio文件名称
     */
    @TableField(value = "minio_file_name")
    private String minioFileName;

    /**
     * 会议状态
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 流转方向
     */
    @TableField(exist = false)
    private String result;
    /**
     * 处理意见
     */
    @TableField(exist = false)
    private String remarks;

//    /**
//     * 汇总时查询录入部门id的范围列表*
//     */
//    @TableField(exist = false)
//    private List<String> rangeDeptIdList;

    /**
     * 预览链接
     */
    @TableField(exist = false)
    private String previewUrl;

    /**
     * 下载链接
     */
    @TableField(exist = false)
    private String downloadUrl;

}
