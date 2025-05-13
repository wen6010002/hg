package cn.szhg.machine.service.impl;

import cn.szhg.machine.entity.MessageEntity;
import cn.szhg.machine.entity.MqRequestDTO;
import cn.szhg.machine.service.MachineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MachineServiceImpl implements MachineService {
    private final RestTemplate restTemplate;
    @Override
    public Boolean promptMessage(MqRequestDTO mqRequestDTO) {
        //
        // 进行内容检测
        List<Map<String, Object>> data = mqRequestDTO.getData();

        if(Boolean.TRUE){
            MessageEntity messageEntity = new MessageEntity();
            messageEntity.setUrl("http://"+ mqRequestDTO.getSenderIp() +":8080/loadData");
            messageEntity.setMessage("xxxxxxxxxxxxxxxxxxxxxxx");
            this.sendMessage(messageEntity);
        }

        return null;
    }

    @Override
    public HttpStatusCode sendMessage(MessageEntity messageEntity) {
        // 发送 GET 请求并接收响应实体
        ResponseEntity<String> response = restTemplate.getForEntity(messageEntity.getUrl(), String.class,messageEntity.getMessage());
        // 输出状态码和响应体
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody());
        return response.getStatusCode();
    }
}
