package cn.szhg.machine.consumer.listener;

import cn.szhg.machine.consumer.domain.entity.EntryData;
import cn.szhg.machine.consumer.domain.service.EntryDataService;
import cn.szhg.stream.param.MessageBody;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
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
    Consumer<MessageBody> persistence() {
        return msg -> {
            String payload = msg.getBody();

            List<EntryData> entryDataList = parse(payload);

            if (entryDataList == null || entryDataList.isEmpty()) {
                log.warn("No data to save");
                return;
            }
            log.info("Received data size:{}", entryDataList.size());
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

    public List<EntryData> parse(String payload) {
        try {
            return JSON.parseArray(payload, EntryData.class);
        } catch (Exception e) {
            String jsonString = change(payload);
            try {
                JSONArray jsonArray = JSON.parseArray(jsonString);
                return jsonArray.toJavaList(EntryData.class);
            } catch (Exception ex) {
                log.error("Error parsing JSON: {}", ex.getMessage(), ex);
                return null;
            }
        }
    }

    private String change(String input) {
        // 1. 处理输入字符串
        String content = input.substring(1, input.length() - 1); // 去除外层[]
        JSONArray jsonArray = new JSONArray();

        // 2. 分割多个对象（如果有）
        String[] objectStrings = content.split("\\}\\s*,\\s*\\{");

        for (String objStr : objectStrings) {
            // 确保每个对象都有完整的大括号
            String trimmed = objStr.trim();
            if (!trimmed.startsWith("{")) trimmed = "{" + trimmed;
            if (!trimmed.endsWith("}")) trimmed = trimmed + "}";

            // 3. 创建JSON对象
            JSONObject jsonObj = new JSONObject();

            // 4. 分割键值对
            String[] pairs = trimmed.substring(1, trimmed.length() - 1).split(",\\s*");

            for (String pair : pairs) {
                String[] keyValue = pair.split("=", 2);
                String key = keyValue[0].trim();
                String value = keyValue.length > 1 ? keyValue[1].trim() : "";

                // 处理空值
                if (value.isEmpty()) {
                    jsonObj.put(key, null);
                }
                // 其他情况
                else {
                    jsonObj.put(key, value);
                }
            }

            jsonArray.add(jsonObj);
        }

        // 5. 输出格式化JSON
        return JSON.toJSONString(jsonArray);
    }
}
