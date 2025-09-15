package cn.szhg.oa.controller.supervise;

import cn.szhg.oa.service.supervise.ZzjdZxjdProjectManageDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治监督-专项监督办理明细表控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/supervise/zzjdZxjdProjectManageDetail")
public class ZzjdZxjdProjectManageDetailController {

    private final ZzjdZxjdProjectManageDetailService zzjdZxjdProjectManageDetailService;

}