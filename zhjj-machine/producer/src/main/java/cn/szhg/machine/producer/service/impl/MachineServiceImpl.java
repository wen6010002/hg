package cn.szhg.machine.producer.service.impl;

import cn.szhg.base.response.PageResponse;
import cn.szhg.machine.producer.constant.MachineConstant;

import cn.szhg.machine.producer.domain.entity.*;
import cn.szhg.machine.producer.infrastructure.clickhouse.HeadManifestExamMapper;
import cn.szhg.machine.producer.service.MachineService;
import cn.szhg.stream.producer.StreamProducer;
import com.alibaba.fastjson2.JSON;
import com.github.pagehelper.PageHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

@Service
@RequiredArgsConstructor
@Slf4j
public class MachineServiceImpl implements MachineService {

    private final RestTemplate restTemplate;

    private final StreamProducer streamProducer;

    @Autowired
    private RedissonClient redissonClient;

    private final HeadManifestExamMapper headManifestExamMapper;


    @Override
    public Boolean promptMessage(MqRequestDTO mqRequestDTO) {
        // 存入到mq中
        try {
            streamProducer.send("Machine", "xml", JSON.toJSONString(mqRequestDTO));
        } catch (Exception e) {
            e.printStackTrace();
        }
//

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
        RSet<String> redisSet2 = redissonClient.getSet(MachineConstant.ACC_STAIN_C_KEY);
        // 遍历 dataList，提取 ACC_STAIN_C 字段并存入 Redis Set
        for (Map<String, Object> data : dataList) {
            Object accStainCObj = data.get("ACC_STAIN_C");
            if (accStainCObj != null) {
                String accStainCStr = accStainCObj.toString();
                redisSet2.add(accStainCStr);
            }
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
        MessageEntity messageEntity = new MessageEntity();
        messageEntity.setUrl(MachineConstant.HTTP + mqRequestDTO.getSenderIp() + MachineConstant.URI);
        // 4. 如果有命中项，执行发送逻辑
        if (!matchedKeywords.isEmpty()) {
            messageEntity.setMessage("包含关键字: " + String.join(", ", matchedKeywords));
            this.sendMessage(messageEntity);
        }
        //  添加 卸货区域方位提示 获取 ACC_STAIN_C 的最后一位数  最后一位是1.3.5.7提示"如需标记卸货区域则为左侧卸通"；最后一位是2.4.6.8的话提示"……，右侧卸通"；最后一位是0.9的话提示"……，中间卸通"
        for (Map<String, Object> data : dataList) {
            Object accStainCObj = data.get("ACC_STAIN_C");
            if (accStainCObj != null) {
                String accStainC = accStainCObj.toString();
                if (!accStainC.isEmpty()) {
                    // 获取最后一位数字
                    char lastDigit = accStainC.charAt(accStainC.length() - 1);

                    // 根据最后一位数字判断卸货区域
                    String areaMessage = "";
                    if (lastDigit == '1' || lastDigit == '3' || lastDigit == '5' || lastDigit == '7') {
                        areaMessage = "如需标记卸货区域则为“左”侧卸通";
                    } else if (lastDigit == '2' || lastDigit == '4' || lastDigit == '6' || lastDigit == '8') {
                        areaMessage = "如需标记卸货区域则为“右”侧卸通";
                    } else if (lastDigit == '0' || lastDigit == '9') {
                        areaMessage = "如需标记卸货区域则为“中间”卸通";
                    }

                    // 如果有区域提示信息，发送消息
                    if (!areaMessage.isEmpty()) {
                        messageEntity.setMessage(areaMessage);
                        this.sendMessage(messageEntity);
                    }
                }
            }
        }


        // 获取发货人名称并查询企业信用等级
        for (Map<String, Object> data : dataList) {
            Object consignorNameObj = data.get("CONSIGNOR_NAME");
            System.out.println("consignorNameObj");
            System.out.println(consignorNameObj);
            System.out.println(consignorNameObj);
            System.out.println(consignorNameObj);
            System.out.println(consignorNameObj);
            if (consignorNameObj != null) {
                String consignorName = consignorNameObj.toString();
                // 查询企业信用等级
                Integer creditInfo = headManifestExamMapper.selectTradeNameCredit(consignorName);

                if (creditInfo != null) {
                    // 根据信用等级发送消息
                    if (creditInfo == 1) {
                        messageEntity.setMessage("高级认证企业: " + consignorName);
                        this.sendMessage(messageEntity);
                    } else if (creditInfo == 5) {
                        messageEntity.setMessage("失信企业: " + consignorName);
                        this.sendMessage(messageEntity);
                    }
                }
            }
        }


        return false;
    }

    @Override
    public HttpStatusCode sendMessage(MessageEntity messageEntity) {

        URI uri = UriComponentsBuilder.fromHttpUrl(messageEntity.getUrl())
                .queryParam("data", messageEntity.getMessage())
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

    @Override
    public PageResponse<HeadManifestExam> page(Integer page, Integer size, HeadManifestExamQuery query) {
        // 分页查询
        // rediscent  get in ()
        RSet<String> accStainCSet = redissonClient.getSet(MachineConstant.ACC_STAIN_C_KEY);

        if (accStainCSet.isEmpty()) {
            return PageResponse.empty();
        }
        Set<String> entrySets = accStainCSet.readAll();
        List<String> entryIds = entrySets.stream().toList();
        System.out.println("entryIds:" + entryIds);
        query.setEntryIds(entryIds);
        PageHelper.startPage(page, size);
        List<HeadManifestExam> headManifestExams = headManifestExamMapper.selectList(query);
        Integer total = headManifestExamMapper.count(query);
        return PageResponse.of(headManifestExams, total, size, page);

    }
}
