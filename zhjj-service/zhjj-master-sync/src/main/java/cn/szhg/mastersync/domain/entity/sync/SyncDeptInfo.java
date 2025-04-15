package cn.szhg.mastersync.domain.entity.sync;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 17:17
 */
@Data
public class SyncDeptInfo {

    private String id;

    private String deptSantongyiId;

    private String name;


    private String parentId;

    private String parentSantongyiId;


    private String sort;

    private String deptType;


    private String createBy;


    private LocalDateTime createTime;


    private String updateBy;


    private LocalDateTime updateTime;


    private String delFlag;


    private String deptAllPath;


}
