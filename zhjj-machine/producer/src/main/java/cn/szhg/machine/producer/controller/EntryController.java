package cn.szhg.machine.producer.controller;


import cn.szhg.machine.producer.domain.entity.MqRequestDTO;
import cn.szhg.machine.producer.service.MachineService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证相关接口
 *
 * @author szdx Hollis
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/mq")
public class EntryController {


    private final MachineService machineService;

    @PostMapping("/sendToMq")
    public Result<Boolean> getCustomsCode(@RequestBody MqRequestDTO request) {
        log.info("接收到 /mq/sendToMq 请求");
        log.info(request.toString());
        return Result.success(machineService.promptMessage(request));
    }




}
