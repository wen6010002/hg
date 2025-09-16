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
 * 政治监督-专项监督办理明细表
 * @TableName bus_zzjd_zxjd_project_manage_detail
 */
@Data
@TableName(value = "bus_zzjd_zxjd_project_manage_detail")
@EqualsAndHashCode(callSuper = true)
public class ZzjdZxjdProjectManageDetail extends BaseEntity implements Serializable {

    @TableField(value = "main_id")
    private String mainId;

    @TableField(value = "p_id")
    private String pId;

    @TableField(value = "imple_start_date")
    private String impleStartDate;

    @TableField(value = "imple_end_date")
    private String impleEndDate;

    @TableField(value = "subject_tolia_ids")
    private String subjectToliaIds;

    @TableField(value = "subject_tolia_name")
    private String subjectToliaName;

    @TableField(value = "attend_id")
    private String attendId;

    @TableField(value = "attend_name")
    private String attendName;

    @TableField(value = "main_methods")
    private String mainMethods;

    @TableField(value = "report_describe")
    private String reportDescribe;

    @TableField(value = "report_files")
    private String reportFiles;

    @TableField(value = "is_submitted")
    private String isSubmitted;

    @TableField(value = "is_adopt")
    private String isAdopt;

    @TableField(value = "adopt_opinion")
    private String adoptOpinion;

    @TableField(value = "adopt_person_id")
    private String adoptPersonId;

    @TableField(value = "adopt_person_name")
    private String adoptPersonName;

    @TableField(value = "adopt_dete")
    private String adoptDete;

    @TableField(value = "create_date")
    private LocalDateTime createDate;

    @TableField(value = "create_name")
    private String createName;

    @TableField(value = "update_date")
    private LocalDateTime updateDate;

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

    @TableField(value = "is_zfjdjys")
    private String isZfjdjys;

    @TableField(value = "zfjdjys_code")
    private String zfjdjysCode;

    @TableField(value = "zfjdjys_ms")
    private String zfjdjysMs;

    @TableField(value = "zfjdjys_files")
    private String zfjdjysFiles;

    @TableField(value = "is_zftxh")
    private String isZftxh;

    @TableField(value = "zftxh_code")
    private String zftxhCode;

    @TableField(value = "zftxh_ms")
    private String zftxhMs;

    @TableField(value = "zftxh_files")
    private String zftxhFiles;

    @TableField(value = "status")
    private Integer status;

    @TableField(value = "issue_num")
    private String issueNum;

    @TableField(value = "suggest_num")
    private String suggestNum;

    @TableField(value = "m_id")
    private String mId;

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