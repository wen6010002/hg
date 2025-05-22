package cn.szhg.grantScheludeOld.job;

import cn.szhg.grantScheludeOld.service.GrantRoleService;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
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

    @XxlJob("grantRoleJobHandler")
    public ReturnT<String> grantRole() {
        grantRoleService.executeGrant();
        return new ReturnT<String>("执行成功");
    }
}
