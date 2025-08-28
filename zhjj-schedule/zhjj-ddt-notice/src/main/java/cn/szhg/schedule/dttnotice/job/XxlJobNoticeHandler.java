package cn.szhg.schedule.dttnotice.job;


import cn.szhg.schedule.dttnotice.domain.NoticeMsg;
import cn.szhg.schedule.dttnotice.domain.NoticeResult;
import cn.szhg.schedule.dttnotice.domain.constant.NoticeConstant;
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
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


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
            if (mapResult.isEmpty()) {
                log.info(NoticeConstant.NOTICE_NO_MATTER);
                return new ReturnT(NoticeConstant.NOTICE_NO_MATTER);
            }
            // 修改任务列表状态
            log.info(NoticeConstant.NOTICE_MODIFY_TASK);
            String format = NoticeConstant.NOTICE_DATE_FORMAT;
            String update_by = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
            // 改变状态为已通知
            userMapper.UpdateNotify(update_by);
            userMapper.UpdateNotifyTwo(update_by);

            // 生成通知信息
            List<NoticeMsg> noticeMsgList = sendNoticeAndMsg.genrerateNoticeMsg(mapResult);
            log.info("生成通知信息{} 组", noticeMsgList.size());
            // 发送通知信息

            // 先发送通知给派组组,并获取实际通知的人
            log.info(NoticeConstant.NOTICE_SEND_DELIVERY_DEPT);
            NoticeResult noticeResult = sendNoticeAndMsg.sendNotice(noticeMsgList);
            log.info("实际发送通知结果{}", noticeResult);
            log.info(NoticeConstant.NOTICE_COMMIT);

            // 然后发送短信给信息数据监督科
            log.info(NoticeConstant.NOTICE_SEND_INFORMATION_DEPT);
            sendNoticeAndMsg.sendMsg( noticeResult);
            transactionManager.commit(status);
        } catch (Exception e) {
            log.info(String.valueOf(e));
            transactionManager.rollback(status);
            throw e;
        }


        return new ReturnT<String>(NoticeConstant.NOTICE_SUCCESS);
    }
}
