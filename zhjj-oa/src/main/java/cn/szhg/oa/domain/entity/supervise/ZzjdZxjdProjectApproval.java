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
 * 政治监督-专项监督立项表
 * @TableName bus_zzjd_zxjd_project_approval
 */
@Data
@TableName(value = "bus_zzjd_zxjd_project_approval")
@EqualsAndHashCode(callSuper = true)
public class ZzjdZxjdProjectApproval extends BaseEntity implements Serializable {

    @TableField(value = "zxjd_name")
    private String zxjdName;

    @TableField(value = "second_id")
    private String secondId;

    @TableField(value = "imple_start_date")
    private String impleStartDate;

    @TableField(value = "imple_end_date")
    private String impleEndDate;

    @TableField(value = "subject_person_names")
    private String subjectPersonNames;

    @TableField(value = "subject_person_ids")
    private String subjectPersonIds;

    @TableField(value = "zxjd_type")
    private String zxjdType;

    @TableField(value = "zxjd_emphasis")
    private String zxjdEmphasis;

    @TableField(value = "zxjd_emphasis_files")
    private String zxjdEmphasisFiles;

    @TableField(value = "zxjd_source")
    private String zxjdSource;

    @TableField(value = "zxjd_source_files")
    private String zxjdSourceFiles;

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

    @TableField(value = "status")
    private Integer status;

    @TableField(value = "url")
    private String url;

    @TableField(value = "minio_file_name")
    private String minioFileName;

    @TableField(value = "file_name")
    private String fileName;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}