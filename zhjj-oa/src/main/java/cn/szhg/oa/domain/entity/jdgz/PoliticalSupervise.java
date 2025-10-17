package cn.szhg.oa.domain.entity.jdgz;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 政治/日常监督主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sup_zzjd")
public class PoliticalSupervise extends BaseEntity implements Serializable {


    /**
     * 监督类型 0-政治监督 1-日常监督
     */
    @TableField("type")
    private String type;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建人部门
     */
    @TableField("dept_name")
    private String deptName;

    /**
     * 创建人名称
     */
    @TableField("create_name")
    private String createName;

    /**
     * 监督主体名称
     */
    @TableField("sup_main_name")
    private String supMainName;

    /**
     * 监督主体ID
     */
    @TableField("sup_main_id")
    private String supMainId;

    /**
     * 标签ID
     */
    @TableField("label_id")
    private String labelId;

    /**
     * 监督开始时间
     */
    @TableField("start_date")
    private LocalDateTime startDate;

    /**
     * 监督结束时间
     */
    @TableField("end_date")
    private LocalDateTime endDate;

    /**
     * 监督工作方式
     */
    @TableField("work_type")
    private Integer workType;

    /**
     * 监督工作情况
     */
    @TableField("work_situation")
    private String workSituation;

    /**
     * 发现问题数
     */
    @TableField("problem_num")
    private Integer problemNum;

    /**
     * 提出建议数
     */
    @TableField("suggestion_num")
    private Integer suggestionNum;

    /**
     * 监督成果运用
     */
    @TableField("application_results")
    private Integer applicationResults;

    /**
     * 成果运用情况
     */
    @TableField("application_of_chievements")
    private String applicationOfAchievements;

    /**
     * 文件ID
     */
    @TableField("file_id")
    private String fileId;

    /**
     * 反馈材料文件ID
     */
    @TableField("feedback_file_id")
    private String feedbackFileId;

    /**
     * 谈话了解人次
     */
    @TableField("speakers_number")
    private Integer speakersNumber;

    /**
     * 调阅台账/问卷调查调研份数
     */
    @TableField("research_number")
    private Integer researchNumber;

    /**
     * 现场调研检查/视频监督/跟班作业监督地点
     */
    @TableField("sup_location")
    private String supLocation;

    /**
     * 跟班作业跟班时间
     */
    @TableField("follow_up_time")
    private String followUpTime;

    /**
     * 视频监督时长
     */
    @TableField("duration")
    private String duration;

    /**
     * 系统数据分析系统名称
     */
    @TableField("system_name")
    private String systemName;

    /**
     * 系统数据分析分析数据条数
     */
    @TableField("data_number")
    private Long dataNumber;

    /**
     * 企业接待走访企业名称
     */
    @TableField("enterprise_name")
    private String enterpriseName;

    /**
     * 参与或列席会议名称
     */
    @TableField("conference_name")
    private String conferenceName;

    /**
     * 参与或列席会议是否涉及三重一大（1 为涉及，0 为不涉及）
     */
    @TableField("key_point_flag")
    private String keyPointFlag;

    /**
     * 现场调研检查/明查暗访/随组监督/其他方式监督次数
     */
    @TableField("sup_number")
    private Integer supNumber;

    /**
     * 发现问题内容
     */
    @TableField(exist = false)
    private List<String> problemContents;

    /**
     * 提出建议内容
     */
    @TableField(exist = false)
    private List<String> suggestionContents;

}
