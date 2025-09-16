package cn.szhg.oa.controller.supervise;

import cn.szhg.oa.service.supervise.ZzjdRcjdLogsMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治监督-日志信息表控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/supervise/zzjdRcjdLogsMessage")
public class ZzjdRcjdLogsMessageController {

    private final ZzjdRcjdLogsMessageService zzjdRcjdLogsMessageService;

}