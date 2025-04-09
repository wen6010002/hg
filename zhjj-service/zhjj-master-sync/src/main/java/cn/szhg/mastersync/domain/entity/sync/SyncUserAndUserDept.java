package cn.szhg.mastersync.domain.entity.sync;


import lombok.Data;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 16:06
 */
@Data
public class SyncUserAndUserDept {

    private SyncUserInfo user;

    private SyncUserDeptInfo userDept;
}
