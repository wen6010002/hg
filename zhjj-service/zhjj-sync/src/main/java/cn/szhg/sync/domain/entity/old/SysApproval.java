package cn.szhg.sync.domain.entity.old;

import cn.szhg.sync.domain.entity.sync.SyncApprovalInfo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sys_approval
 */
@TableName(value ="sys_approval")
@Data
public class SysApproval implements Serializable {
    /**
     * 
     */
    @TableId(value = "id")
    private String id;

    /**
     * 
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 
     */
    @TableField(value = "sort")
    private String sort;

    /**
     * 
     */
    @TableField(value = "approval_name")
    private String approvalName;

    /**
     * 
     */
    @TableField(value = "rank_name")
    private String rankName;

    /**
     * 
     */
    @TableField(value = "rank_code")
    private String rankCode;

    /**
     * 
     */
    @TableField(value = "custom_number")
    private String customNumber;

    /**
     * 
     */
    @TableField(value = "user_id")
    private String userId;

    /**
     * 
     */
    @TableField(value = "dept_all_path")
    private String deptAllPath;

    /**
     * 
     */
    @TableField(value = "del_flag")
    private String delFlag;

    /**
     * 
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 
     */
    @TableField(value = "update_date")
    private LocalDateTime updateDate;

    /**
     * 
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 
     */
    @TableField(value = "create_date")
    private LocalDateTime createDate;

    /**
     * 
     */
    @TableField(value = "rank_flag")
    private String rankFlag;

    /**
     * 
     */
    @TableField(value = "create_time", exist = false)
    private LocalDateTime createTime;

    /**
     * 
     */
    @TableField(value = "update_time", exist = false)
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public static SysApproval of(SyncApprovalInfo approvalInfo) {
        SysApproval approval = new SysApproval();
        approval.setId(approvalInfo.getId());
        approval.setDeptId(approvalInfo.getDeptId());
        approval.setSort(approvalInfo.getSort());
        approval.setApprovalName(approvalInfo.getApprovalName());
        approval.setRankName(approvalInfo.getRankName());
        approval.setRankCode(approvalInfo.getRankCode());
        approval.setCustomNumber(approvalInfo.getCustomNumber());
        approval.setUserId(approvalInfo.getUserId());
        approval.setDeptAllPath(approvalInfo.getDeptAllPath());
        approval.setDelFlag(approvalInfo.getDelFlag());
        approval.setUpdateBy(approvalInfo.getUpdateBy());
        approval.setUpdateDate(approvalInfo.getUpdateTime());
        approval.setCreateBy(approvalInfo.getCreateBy());
        approval.setCreateDate(approvalInfo.getCreateTime());
        approval.setRankFlag(approvalInfo.getRankFlag());
        approval.setCreateTime(approvalInfo.getCreateTime());
        approval.setUpdateTime(approvalInfo.getUpdateTime());
        return approval;
    }
}