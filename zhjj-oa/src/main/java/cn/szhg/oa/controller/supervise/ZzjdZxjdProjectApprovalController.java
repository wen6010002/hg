package cn.szhg.oa.controller.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.oa.domain.service.supervise.ZzjdZxjdProjectApprovalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 政治监督-专项监督立项表控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/supervise/zzjdZxjdProjectApproval")
public class ZzjdZxjdProjectApprovalController {

    private final ZzjdZxjdProjectApprovalService zzjdZxjdProjectApprovalService;

    /**
     * 列表查询专项监督立项
     */
    @GetMapping("/listPatrol")
    public List<?> listPatrol(@RequestParam(required = false) String groupName,
                                         @RequestParam(required = false) String unitName,
                                         @RequestParam(required = false) TimeCondition timeCondition) {
        return zzjdZxjdProjectApprovalService.listPatrol(groupName, unitName, timeCondition);
    }

}