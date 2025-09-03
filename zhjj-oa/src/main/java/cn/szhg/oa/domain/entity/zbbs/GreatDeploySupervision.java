package cn.szhg.oa.domain.entity.zbbs;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 重大部署监督检查表
 * @TableName bus_pzjd_great_deploy_supervision
 */
@Data
@TableName(value = "bus_pzjd_great_deploy_supervision")
@EqualsAndHashCode(callSuper = true)
public class GreatDeploySupervision extends BaseEntity implements Serializable {

    /**
     * 开展监督检查单位及部门名称
     */
    @TableField(value = "supervision_unit_name")
    private String supervisionUnitName;

    /**
     * 监督检查时间
     */
    @TableField(value = "supervision_time")
    private String supervisionTime;

    /**
     * 被监督检查的单位（组织）名称
     */
    @TableField(value = "by_supervision_unit_name")
    private String bySupervisionUnitName;

    /**
     * 监督检查内容
     */
    @TableField(value = "supervision_content")
    private String supervisionContent;

    /**
     * 具体问题情况
     */
    @TableField(value = "specific_issue_circumstance")
    private String specificIssueCircumstance;

    /**
     * 监督检查情况报告
     */
    @TableField(value = "supervision_project_report")
    private String supervisionProjectReport;

    /**
     * 当前状态
     */
    @TableField(value = "flag")
    private String flag;

    /**
     * 创建人ID
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_date")
    private LocalDateTime createDate;

    /**
     * 修改人ID
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 修改时间
     */
    @TableField(value = "update_date")
    private LocalDateTime updateDate;

    /**
     * 备用1
     */
    @TableField(value = "attribute01")
    private String attribute01;

    /**
     * 备用2
     */
    @TableField(value = "attribute02")
    private String attribute02;

    /**
     * 备用3
     */
    @TableField(value = "attribute03")
    private String attribute03;

    /**
     * 备用4
     */
    @TableField(value = "attribute04")
    private String attribute04;

    /**
     * 备用5
     */
    @TableField(value = "attribute05")
    private String attribute05;

    /**
     * 备用6
     */
    @TableField(value = "attribute06")
    private String attribute06;

    /**
     * 备用7
     */
    @TableField(value = "attribute07")
    private String attribute07;

    /**
     * 备用8
     */
    @TableField(value = "attribute08")
    private String attribute08;

    /**
     * 备用9
     */
    @TableField(value = "attribute09")
    private String attribute09;

    /**
     * 备用10
     */
    @TableField(value = "attribute10")
    private String attribute10;

    /**
     * 审核人id
     */
    @TableField(value = "newassessing_id")
    private String newassessingId;

    /**
     * 审核人姓名
     */
    @TableField(value = "newassessing_name")
    private String newassessingName;

    /**
     * 审批标志
     */
    @TableField(value = "audit_flag")
    private String auditFlag;

    /**
     * 当前操作人
     */
    @TableField(value = "currentUserId")
    private String currentUserId;

    /**
     * 删除标志（0：未删除  1：已删除）
     */
    @TableField(value = "del_flag")
    @TableLogic
    private String delFlag;

    /**
     * 监督开始时间
     */
    @TableField(value = "supervisionStartTime")
    private String supervisionStartTime;

    /**
     * 监督结束时间
     */
    @TableField(value = "supervisionEndTime")
    private String supervisionEndTime;

    /**
     * 文件
     */
    @TableField(value = "file")
    private String file;

    /**
     * 审批时间
     */
    @TableField(value = "audit_date")
    private LocalDateTime auditDate;

    /**
     * 创建部门ID
     */
    @TableField(value = "create_dept_id")
    private String createDeptId;

    /**
     * 修改时间
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 版本号
     */
    @TableField(value = "version")
    private Integer version;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}