package cn.szhg.grantScheludeOld.job;

import cn.szhg.grantScheludeOld.service.GrantRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-15 14:29
 */
@Component
public class GrantScheludeOldJob {

    @Autowired
    private GrantRoleService grantRoleService;

    @Scheduled(cron = "0 0 3 * * ?")
    public void grantRole() {
        grantRoleService.executeGrant();
    }
}
