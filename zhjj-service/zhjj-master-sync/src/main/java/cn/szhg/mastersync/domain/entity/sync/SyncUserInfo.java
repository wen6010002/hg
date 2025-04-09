package cn.szhg.mastersync.domain.entity.sync;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 16:59
 */
@Data
public class SyncUserInfo {
    private String id;

    private String realname;

    private String username;

    private String email;

    private String phone;

    private String deptId;

    private String customsNumber;

    private String userFlag;

    private String sort;

    private String rankName;

    private String userAllPath;

    private String userSantongyiId;

    private String pingyinName;

    private String delFlag;

    private String createBy;

    private String updateBy;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
