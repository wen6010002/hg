package cn.szhg.machine.controller;


import cn.szhg.base.response.PageResponse;
import cn.szhg.machine.domain.entity.HeadManifestExam;
import cn.szhg.machine.domain.entity.HeadManifestExamQuery;
import cn.szhg.machine.domain.entity.MqRequestDTO;
import cn.szhg.machine.service.MachineService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.query.Param;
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
        log.info(request.toString());
        return Result.success(machineService.promptMessage(request));
    }


    // 分页查询 todo
    @GetMapping("/page")
    public Result<PageResponse<HeadManifestExam>> page(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size, HeadManifestExamQuery headManifestExam) {
        PageResponse<HeadManifestExam> pageResponse = machineService.page(page, size, headManifestExam);
        return Result.success(pageResponse);
    }


}
