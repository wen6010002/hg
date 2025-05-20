package cn.szhg.machine.consumer.listener;

import cn.szhg.machine.consumer.domain.entity.EntryData;
import cn.szhg.machine.consumer.domain.service.EntryDataService;
import cn.szhg.stream.param.MessageBody;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-19 16:18
 */
@Service
@Slf4j
public class MachineListener {
    @Autowired
    private EntryDataService entryDataService;
    @Autowired
    private TransactionTemplate transactionTemplate;

    @Bean
    Consumer<Message<String>> persistence() {
        return msg -> {
            String payload = msg.getPayload();
            List<EntryData> entryDataList = JSON.parseArray(payload, EntryData.class);
            if (entryDataList == null || entryDataList.isEmpty()) {
                log.warn("No data to save");
                return;
            }
            log.info("Received data size:{}", entryDataList.size());
            // 事务处理
            transactionTemplate.execute(status -> {
                try {
                    return entryDataService.saveBatch(entryDataList);

                } catch (Exception e) {
                    log.error("Error saving data: {}", e.getMessage(), e);
                    status.setRollbackOnly();
                    return false;
                }
            });
        };
    }
}
