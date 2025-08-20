package cn.szhg.api.oa.response.data;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 档案流转信息响应对象
 * @author system
 * @since 2025-08-20
 */
@Data
public class DfljTableInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 申请部门ID
     */
    private String appDeptId;

    /**
     * 编号
     */
    private String number;

    /**
     * 海关编号
     */
    private String customsNumber;

    /**
     * 申请部门
     */
    private String applicationDept;

    /**
     * 开始时间
     */
    private LocalDate startTime;

    /**
     * 结束时间
     */
    private LocalDate endTime;

    /**
     * 申请原因
     */
    private String applicationCause;

    /**
     * 申请依据
     */
    private String applicationBasis;

    /**
     * 状态
     */
    private String state;

    /**
     * 审核人ID
     */
    private String auditId;

    /**
     * 审核人姓名
     */
    private String auditName;

    /**
     * 添加日期
     */
    private LocalDateTime additDate;

    /**
     * 申请人ID
     */
    private String appId;

    /**
     * 申请人姓名
     */
    private String appName;

    /**
     * 出库状态
     */
    private String outStatus;

    /**
     * 检查结果
     */
    private String checkResult;

    /**
     * 编号工具
     */
    private Double numberTool;

    /**
     * 归属标志
     */
    private Double belongFlag;

    /**
     * 备注
     */
    private String comment;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 档案路径
     */
    private String profilePath;

    /**
     * 部门ID
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 机构ID
     */
    private String orgId;

    /**
     * 机构名称
     */
    private String orgName;

    /**
     * 创建部门
     */
    private String createDept;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建时间
     */
    private LocalDateTime createDate;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    private LocalDateTime updateDate;

    /**
     * 备注信息
     */
    private String remarks;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 同步标志
     */
    private String sync;

    /**
     * 标志
     */
    private String flag;

    /**
     * 拒绝建议
     */
    private String denyAdvice;

    /**
     * 档案编号
     */
    private String profileNumber;

    /**
     * 档案流程
     */
    private String profileFlow;

    /**
     * 处理标志
     */
    private String handlerFlag;

    /**
     * 档案来源名称
     */
    private String profileFromName;

    /**
     * 档案完成时间
     */
    private LocalDateTime profileFinishTime;

    /**
     * 人员数量
     */
    private Long personNumber;

    /**
     * 档案完成状态
     */
    private String profileDone;

    /**
     * 消息
     */
    private String message;

    /**
     * 档案HTML
     */
    private String profileHtml;

    /**
     * 档案PDF路径
     */
    private String profilePdfPath;

    /**
     * 档案回复内容
     */
    private String profileReplyContent;

    /**
     * 人员信息描述
     */
    private String personInfoDesc;

    /**
     * 人员级别标志
     */
    private String personRankFlag;

    /**
     * 档案来源ID
     */
    private String profileFromId;

    /**
     * 人员信息详情
     */
    private String personInfoDetail;

    /**
     * 档案生成标志
     */
    private String profileGenerateFlag;

    /**
     * 原始备注
     */
    private String originComment;

    /**
     * 原始审核人ID
     */
    private String originAuditId;

    /**
     * 原始审核人姓名
     */
    private String originAuditName;

    /**
     * 申请来源部门名称
     */
    private String appFromDeptName;

    /**
     * 是否限制标志
     */
    private String isOrNotLimitFlag;
}