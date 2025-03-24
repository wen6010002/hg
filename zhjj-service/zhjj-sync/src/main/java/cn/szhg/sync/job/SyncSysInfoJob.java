package cn.szhg.sync.job;

import cn.szhg.sync.domain.service.DataSyncService;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;

/**
 *同步学校定时任务
 *
 * @author 30597
 * @since 2025-02-18 15:52
 */
@Component
public class SyncSysInfoJob {

    @Autowired
    private DataSyncService dataSyncService;

    private static final Logger log = LoggerFactory.getLogger(SyncSysInfoJob.class);

    @XxlJob("syncOldUserInfo")
    public ReturnT<String> execute() {
        log.warn("三统一数据同步开始....");
        log.warn("三统一数据同步开始....");
        log.warn("三统一数据同步开始....");
        log.warn("三统一数据同步开始....");
//        dataSyncService.sychonizedUserInfo();  // 同步用户信息
//        dataSyncService.sychonizedDeptInfo();  // 同步部门信息
//        dataSyncService.sychonizedPaizhuAndApprovalInfo(); // 同步派驻组以及领导信息
        dataSyncService.syncAllOldUserInfo();
        log.warn("三统一数据同步结束...");
        return ReturnT.SUCCESS;
    }
}
