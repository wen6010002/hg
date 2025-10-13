package cn.szhg.oa.domain.entity.dflj;

import cn.szhg.mysql.entity.BaseEntity;
import cn.szhg.oa.domain.entity.SysProcess;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 档案流转表
 * @TableName dflj_table
 */
@Data
@TableName(value = "dflj_table_new")
@EqualsAndHashCode(callSuper = true)
public class DfljTable extends BaseEntity implements Serializable {

    /**
     * 申请部门ID
     */
    @TableField(value = "app_dept_id")
    private String appDeptId;


    /**
     * 编号
     */
    @TableField(value = "number")
    private String number;

    /**
     * 海关编号
     */
    @TableField(value = "customs_number")
    private String customsNumber;

    /**
     * 申请部门
     */
    @TableField(value = "application_dept")
    private String applicationDept;

    /**
     * 开始时间
     */
    @TableField(value = "start_time")
    private LocalDate startTime;

    /**
     * 结束时间
     */
    @TableField(value = "end_time")
    private LocalDate endTime;

//    /**
//     * 申请原因（事由）
//     */
//    @TableField(value = "application_cause")
//    private String applicationCause;


    /**
     * 申请元英 新增
     */
/*    @TableField(value = "cause")*/
    @TableField(exist = false)
    private int cause;

    /**
     * 申请依据
     */
    @TableField(value = "application_basis")
    private String applicationBasis;

    /**
     * 状态
     */
    @TableField(value = "state")
    private String state;

    /**
     * 审核人ID
     */
    @TableField(value = "audit_id")
    private String auditId;

    /**
     * 审核人姓名
     */
    @TableField(value = "audit_name")
    private String auditName;

    /**
     * 来函时间
     */
    @TableField(value = "addit_date")
    private LocalDateTime additDate;

    /**
     * 申请人ID
     */
    @TableField(value = "app_id")
    private String appId;

    /**
     * 申请人姓名
     */
    @TableField(value = "app_name")
    private String appName;

    /**
     * 出库状态
     */
    @TableField(value = "outStatus")
    private String outStatus;

    /**
     * 检查结果
     */
    @TableField(value = "checkResult")
    private String checkResult;

    /**
     * 编号工具
     */
    @TableField(value = "number_tool")
    private Double numberTool;

    /**
     * 归属标志
     */
    @TableField(value = "belong_flag")
    private Double belongFlag;

    /**
     * 备注
     */
    @TableField(value = "comment")
    private String comment;

    /**
     * 文件路径
     */
    @TableField(value = "filePath")
    private String filePath;

    /**
     * 档案路径
     */
    @TableField(value = "profile_path")
    private String profilePath;

    /**
     * 部门ID
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 部门名称
     */
    @TableField(value = "dept_name")
    private String deptName;

    /**
     * 机构ID
     */
    @TableField(value = "org_id")
    private String orgId;

    /**
     * 机构名称
     */
    @TableField(value = "org_name")
    private String orgName;

    /**
     * 创建部门
     */
    @TableField(value = "create_dept")
    private String createDept;

    /**
     * 创建人
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_date")
    private LocalDate createDate;

    /**
     * 更新人
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "update_date")
    private LocalDate updateDate;

    /**
     * 备注信息
     */
    @TableField(value = "remarks")
    private String remarks;


    /**
     * 同步标志
     */
    @TableField(value = "sync")
    private String sync;

    /**
     * 标志
     */
    @TableField(value = "flag")
    private String flag;

    /**
     * 拒绝建议
     */
    @TableField(value = "denyAdvice")
    private String denyAdvice;

    /**
     * 档案编号(回复函号)
     */
    @TableField(value = "profile_number")
    private String profileNumber;

    /**
     * 档案流程
     */
    @TableField(value = "profile_flow")
    private String profileFlow;

    /**
     * 处理标志
     */
    @TableField(value = "handler_flag")
    private String handlerFlag;

    /**
     * 来函单位
     */
    @TableField(value = "profile_from_name")
    private String profileFromName;

    /**
     * 档案完成时间
     */
    @TableField(value = "profile_finish_time")
    private LocalDateTime profileFinishTime;

    /**
     * 人员数量
     */
    @TableField(value = "person_number")
    private Long personNumber;

    /**
     * 档案完成状态
     */
    @TableField(value = "profile_done")
    private String profileDone;

    /**
     * 消息
     */
    @TableField(value = "message")
    private String message;

    /**
     * 档案HTML
     */
    @TableField(value = "profile_html")
    private String profileHtml;

    /**
     * 档案PDF路径
     */
    @TableField(value = "profile_pdf_path")
    private String profilePdfPath;

    /**
     * 档案回复内容
     */
    @TableField(value = "profile_reply_content")
    private String profileReplyContent;

    /**
     * 人员信息描述
     */
    @TableField(value = "person_info_desc")
    private String personInfoDesc;

    /**
     * 人员级别标志
     */
    @TableField(value = "person_rank_flag")
    private String personRankFlag;

    /**
     * 档案来源ID
     */
    @TableField(value = "profile_from_id")
    private String profileFromId;

    /**
     * 人员信息详情
     */
    @TableField(value = "person_info_detail")
    private String personInfoDetail;

    /**
     * 档案生成标志
     */
    @TableField(value = "profile_generate_flag")
    private String profileGenerateFlag;

    /**
     * 原始备注
     */
    @TableField(value = "origin_comment")
    private String originComment;

    /**
     * 原始审核人ID
     */
    @TableField(value = "origin_audit_id")
    private String originAuditId;

    /**
     * 原始审核人姓名
     */
    @TableField(value = "origin_audit_name")
    private String originAuditName;

    /**
     * 申请来源部门名称
     */
    @TableField(value = "app_from_dept_name")
    private String appFromDeptName;

    /**
     * 是否限制标志
     */
    @TableField(value = "is_or_not_limit_flag")
    private String isOrNotLimitFlag;

    /**
     * 人员信息
     */
    @TableField(exist = false)
    private List<DfljTablePerson> personList;


    /**
     * 流程信息
     */
    @TableField(exist = false)
    private List<SysProcess> processesList;



    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
