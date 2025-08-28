package cn.szhg.mastersync.domain.entity.sync;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 17:00
 */
@Data
public class SyncUserDeptInfo {

    private String id;

    private String userId;

    private String deptId;

    private String userSort;

    private String createBy;

    private String updateBy;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private String delFlag;


    private String userRankName;
}
