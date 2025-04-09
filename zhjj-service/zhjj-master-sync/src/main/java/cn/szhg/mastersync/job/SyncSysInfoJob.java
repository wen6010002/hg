package cn.szhg.mastersync.job;

import cn.szhg.mastersync.domain.service.DataSyncService;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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

    @XxlJob("syncMaterUserInfo")
    public ReturnT<String> execute() {
        log.warn("三统一数据同步开始....");
        log.warn("三统一数据同步开始....");
        log.warn("三统一数据同步开始....");
        log.warn("三统一数据同步开始....");
        dataSyncService.syncAllOldUserInfo();
        log.warn("三统一数据同步结束...");
        return ReturnT.SUCCESS;
    }
}
