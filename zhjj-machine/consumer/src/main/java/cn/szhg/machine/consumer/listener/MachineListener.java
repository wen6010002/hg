package cn.szhg.machine.consumer.listener;

import cn.szhg.machine.consumer.domain.entity.EntryData;
import cn.szhg.machine.consumer.domain.entity.MqRequestDTO;
import cn.szhg.machine.consumer.domain.service.EntryDataService;
import cn.szhg.stream.param.MessageBody;
import com.alibaba.fastjson2.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Consumer;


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
    Consumer<MessageBody> persistence() {
        return msg -> {
            String payload = msg.getBody();
            MqRequestDTO dto = JSON.parseObject(payload, MqRequestDTO.class);
            List<EntryData> entryDataList = dto != null ? dto.getData() : null;
            System.out.println(entryDataList);
            if (entryDataList == null || entryDataList.isEmpty()) {
                log.warn("No data to save");
                return;
            }
            // 设置
//            int size = entryDataList.size();
//            log.info("Received data size:{}", entryDataList.size());
            // 设置创建时间
            for(EntryData entryData : entryDataList) {
                entryData.setCreateTime(LocalDateTime.now());
            }
//            log.info("Received data:{}", JSON.toJSONString(entryDataList));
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
