package cn.szhg.oa.controller.supervise;

import cn.szhg.oa.service.supervise.ZzjdRcjdLogsIssueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治监督-日常监督日志问题表控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/supervise/zzjdRcjdLogsIssue")
public class ZzjdRcjdLogsIssueController {

    private final ZzjdRcjdLogsIssueService zzjdRcjdLogsIssueService;

}