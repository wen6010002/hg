package cn.szhg.oa.controller.supervise;

import cn.szhg.oa.service.supervise.ZzjdZxjdProjectManageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治监督-专项监督项目管理表控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/supervise/zzjdZxjdProjectManage")
public class ZzjdZxjdProjectManageController {

    private final ZzjdZxjdProjectManageService zzjdZxjdProjectManageService;

}