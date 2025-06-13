package cn.szhg.schedule.dttnotice.job;


import cn.szhg.schedule.dttnotice.infrastructure.mysql.mapper.UserMapper;
import cn.szhg.schedule.dttnotice.utils.SendNoticeAndMsg;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;


@Component
@Slf4j
@RequiredArgsConstructor
public class XxlJobNoticeHandler {

    private final SendNoticeAndMsg sendNoticeAndMsg;

    private final UserMapper userMapper;

    private final DataSourceTransactionManager transactionManager;
    @XxlJob("noticeJobHandler")
    public ReturnT<String> noticeJobHandler() throws Exception {


        // 查询需要发送的信息
        TransactionDefinition def = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(def);

        try {
//            log.info("发送短信给信息数据监督科");
//            sendNoticeAndMsg.sendMsg();
            // 考虑加数据库读写🔒
            List<Map<String, String>> mapResult = userMapper.SelectNotify();
            if(mapResult.isEmpty()) {
                log.info("暂无需要通知的事项");
                return new ReturnT("暂无需要通知的事项");
            }
            // 修改任务列表状态
            log.info("修改任务列表状态");
            String format = "YYYY-MM-dd HH:mm:ss";
            String update_by = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
            // 改变状态为已通知
            userMapper.UpdateNotify(update_by);
            userMapper.UpdateNotifyTwo(update_by);

            // 发送短信给信息数据监督科
            log.info("发送短信给信息数据监督科");
            sendNoticeAndMsg.sendMsg();
            // 发送通知给派组组
            log.info("发送通知给派组组");
            sendNoticeAndMsg.sendNotice(mapResult);
            log.info("提交事务");
            transactionManager.commit(status);
        } catch (Exception e) {
            log.info(String.valueOf(e));
            transactionManager.rollback(status);
            throw e;
        }



        return new ReturnT<String>("成功发送短信和通知");
    }
}
