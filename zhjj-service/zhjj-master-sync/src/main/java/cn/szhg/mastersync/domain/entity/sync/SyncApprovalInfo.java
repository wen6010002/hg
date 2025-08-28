package cn.szhg.mastersync.domain.entity.sync;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 21:48
 */
@Data
public class SyncApprovalInfo {

    private String id;

    private String deptId;

    private String sort;

    private String approvalName;

    private String rankName;

    private String rankCode;

    private String customNumber;

    private String userId;

    private String userSantongyiId;

    private String deptAllPath;

    private String delFlag;

    private String updateBy;

    private String createBy;

    private String rankFlag;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
