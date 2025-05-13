package cn.szhg.machine.service.impl;

import cn.szhg.machine.constant.MachineConstant;
import cn.szhg.machine.entity.MessageEntity;
import cn.szhg.machine.entity.MqRequestDTO;
import cn.szhg.machine.service.MachineService;
import cn.szhg.stream.producer.StreamProducer;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RMap;
import org.redisson.api.RSet;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.*;

import static cn.szhg.machine.constant.MachineConstant.HTTP;

@Service
@RequiredArgsConstructor
public class MachineServiceImpl implements MachineService {

    private final RestTemplate restTemplate;

    private final StreamProducer streamProducer;

    @Autowired
    private RedissonClient redissonClient;


    @Override
    public Boolean promptMessage(MqRequestDTO mqRequestDTO) {
        // 存入到mq中
        streamProducer.send("Machine", "xml", mqRequestDTO.getData().toString());

        // 1. 从 Redis 获取 Set<String>
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);

        // 如果 Set 为空或不存在，直接返回 false
        if (redisSet == null || redisSet.isEmpty()) {
            return false;
        }

        // 2. 获取请求数据
        List<Map<String, Object>> dataList = mqRequestDTO.getData();
        if (dataList == null || dataList.isEmpty()) {
            return false;
        }

        // 3. 收集命中的关键字（使用 Set 去重）
        Set<String> matchedKeywords = new HashSet<>();

        // 提前转成 List 或 Set 便于遍历
        Set<String> sensitiveWords = redisSet.readAll();

        for (Map<String, Object> map : dataList) {
            for (Object value : map.values()) {
                String strValue = value != null ? value.toString() : "";

                // 遍历敏感词集合，判断是否包含其中任意一个
                for (String keyword : sensitiveWords) {
                    if (strValue.contains(keyword)) {
                        matchedKeywords.add(keyword);
                    }
                }

                // 可选：如果已经找到多个关键词，提前跳出提高性能
                if (!matchedKeywords.isEmpty()) {
                    break;
                }
            }

            // 已经有匹配项，可以提前结束
            if (!matchedKeywords.isEmpty()) {
                break;
            }
        }

        // 4. 如果有命中项，执行发送逻辑
        if (!matchedKeywords.isEmpty()) {

            MessageEntity messageEntity = new MessageEntity();
            messageEntity.setUrl(MachineConstant.HTTP + mqRequestDTO.getSenderIp() + MachineConstant.URI);
            messageEntity.setMessage("包含关键字: " + String.join(", ", matchedKeywords));
            this.sendMessage(messageEntity);

            return true;
        }

        return false;
    }
    @Override
    public HttpStatusCode sendMessage(MessageEntity messageEntity) {

        URI uri = UriComponentsBuilder.fromHttpUrl(messageEntity.getUrl())
                .queryParam("data",messageEntity.getMessage())
                .build()
                .encode()
                .toUri();
        // 发送 GET 请求并接收响应实体
        ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);
        // 输出状态码和响应体
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody());
        return response.getStatusCode();
    }
}
