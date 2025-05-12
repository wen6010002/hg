package cn.szhg.mqtest.controller;


import cn.szhg.mqtest.entity.MqRequestDTO;
import cn.szhg.stream.producer.StreamProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 认证相关接口
 *
 * @author szdx Hollis
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/mq")
public class AuthController {


    private final StreamProducer streamProducer;

    @PostMapping("/sendToMq")
    public Boolean getCustomsCode(@RequestBody MqRequestDTO request) {
        log.info("接收到 /mq/sendToMq 请求");

        // 打印接收到的数据
        log.info("folderName: {}", request.getFolderName());
        log.info("folderCreateTime: {}", request.getFolderCreateTime());
        log.info("data: {}", request.getData());
        log.info("senderIp: {}", request.getSenderIp());
        // 获取请求对ip地址
        streamProducer.send("zhjj-mq-test-out-0", "tag1", String.valueOf(request));
        return true;
    }




}
