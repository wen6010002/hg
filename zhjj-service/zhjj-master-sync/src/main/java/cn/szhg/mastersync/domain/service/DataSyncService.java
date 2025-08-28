package cn.szhg.mastersync.domain.service;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.szhg.mastersync.domain.entity.master.SysUserDept;
import cn.szhg.mastersync.domain.entity.master.SysUsersAndUserDepts;
import cn.szhg.mastersync.domain.entity.sync.SyncUserAndUserDept;

import java.util.List;
import java.util.Map;

/**
 * Description
 *
 * @author 30597
 * @since 2025-01-21 9:51
 */
public interface DataSyncService {

    void syncAllOldUserInfo();

    void sychonizedDeptInfo(Map<String, List<OrganizationChildren>> groupInfos);

    void sychonizedAllUserInfoAndUserDept(Map<String, List<OrganizationChildren>> groupInfos);

    void notifyUserDeptChange(List<SysUserDept> oldUserDepts);
}
