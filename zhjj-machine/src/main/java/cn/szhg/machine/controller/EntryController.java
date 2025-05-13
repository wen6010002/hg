package cn.szhg.machine.controller;


import cn.szhg.machine.entity.MqRequestDTO;
import cn.szhg.machine.service.MachineService;
import cn.szhg.web.vo.Result;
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
public class EntryController {


    private final MachineService machineService;

    @PostMapping("/sendToMq")
    public Result<Boolean> getCustomsCode(@RequestBody MqRequestDTO request) {
        log.info("接收到 /mq/sendToMq 请求");
        return Result.success(machineService.promptMessage(request)) ;
    }




}
