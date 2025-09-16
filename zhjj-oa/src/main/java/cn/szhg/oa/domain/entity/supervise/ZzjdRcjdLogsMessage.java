package cn.szhg.oa.domain.entity.supervise;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 政治监督-日志信息表
 * @TableName bus_zzjd_rcjd_logs_message
 */
@Data
@TableName(value = "bus_zzjd_rcjd_logs_message")
@EqualsAndHashCode(callSuper = true)
public class ZzjdRcjdLogsMessage extends BaseEntity implements Serializable {

    @TableField(value = "second_id")
    private String secondId;

    @TableField(value = "subject_person_names")
    private String subjectPersonNames;

    @TableField(value = "subject_person_ids")
    private String subjectPersonIds;

    @TableField(value = "zdjc_id")
    private String zdjcId;

    @TableField(value = "zdjc_title")
    private String zdjcTitle;

    @TableField(value = "supervise_date")
    private String superviseDate;

    @TableField(value = "supervise_content")
    private String superviseContent;

    @TableField(value = "supervise_type")
    private String superviseType;

    @TableField(value = "issue_num")
    private String issueNum;

    @TableField(value = "suggest_num")
    private String suggestNum;

    @TableField(value = "create_date")
    private LocalDateTime createDate;

    @TableField(value = "create_name")
    private String createName;

    @TableField(value = "update_date")
    private LocalDateTime updateDate;

    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(value = "org_id")
    private String orgId;

    @TableField(value = "org_name")
    private String orgName;

    @TableField(value = "dept_id")
    private String deptId;

    @TableField(value = "dept_name")
    private String deptName;

    @TableField(value = "remarks")
    private String remarks;

    @TableField(value = "flag")
    private String flag;

    @TableField(value = "app_type")
    private String appType;

    @TableField(value = "app_result")
    private String appResult;

    @TableField(value = "app_idea")
    private String appIdea;

    @TableField(value = "new_assessing_id")
    private String newAssessingId;

    @TableField(value = "new_assessing_name")
    private String newAssessingName;

    @TableField(value = "app_type_init")
    private String appTypeInit;

    @TableField(value = "accept_name")
    private String acceptName;

    @TableField(value = "accept_id")
    private String acceptId;

    @TableField(value = "accept_date")
    private String acceptDate;

    @TableField(value = "accept_reason")
    private String acceptReason;

    @TableField(value = "fillout_flag")
    private String filloutFlag;

    @TableField(value = "rollback_flag")
    private String rollbackFlag;

    @TableField(value = "attribute01")
    private String attribute01;

    @TableField(value = "attribute02")
    private String attribute02;

    @TableField(value = "attribute03")
    private String attribute03;

    @TableField(value = "attribute04")
    private String attribute04;

    @TableField(value = "attribute05")
    private String attribute05;

    @TableField(value = "range_person_names")
    private String rangePersonNames;

    @TableField(value = "range_person_ids")
    private String rangePersonIds;

    @TableField(value = "is_sjszyd")
    private String isSjszyd;

    @TableField(value = "is_zfjdjys")
    private String isZfjdjys;

    @TableField(value = "zfjdjys_code")
    private String zfjdjysCode;

    @TableField(value = "zfjdjys_ms")
    private String zfjdjysMs;

    @TableField(value = "zfjdjys_files")
    private String zfjdjysFiles;

    @TableField(value = "gljd_type")
    private String gljdType;

    @TableField(value = "is_zftxh")
    private String isZftxh;

    @TableField(value = "zftxh_code")
    private String zftxhCode;

    @TableField(value = "zftxh_ms")
    private String zftxhMs;

    @TableField(value = "zftxh_files")
    private String zftxhFiles;

    @TableField(value = "imple_start_date")
    private LocalDateTime impleStartDate;

    @TableField(value = "imple_end_date")
    private LocalDateTime impleEndDate;

    @TableField(value = "status")
    private Integer status;

    @TableField(value = "feedback_files")
    private String feedbackFiles;

    @TableField(value = "feedback_file_name")
    private String feedbackFileName;

    @TableField(value = "feedback_minio_file_name")
    private String feedbackMinioFileName;

    @TableField(value = "minio_file_name")
    private String minioFileName;

    @TableField(value = "file_name")
    private String fileName;

    @TableField(value = "url")
    private String url;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}