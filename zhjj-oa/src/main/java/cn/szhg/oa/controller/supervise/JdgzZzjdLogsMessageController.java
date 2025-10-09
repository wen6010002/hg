package cn.szhg.oa.controller.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.oa.domain.service.supervise.JdgzZzjdLogsMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 纪工组政治监督日志信息表控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/supervise/jdgzZzjdLogsMessage")
public class JdgzZzjdLogsMessageController {

    private final JdgzZzjdLogsMessageService jdgzZzjdLogsMessageService;

    /**
     * 列表查询政治监督（落实重大决策部署监督）
     */
    @GetMapping("/listGreatDecision")
    public List<?> listGreatDecision(@RequestParam(required = false) String groupName,
                                                      @RequestParam(required = false) String unitName,
                                                      @RequestParam(required = false) TimeCondition timeCondition) {
        return jdgzZzjdLogsMessageService.listGreatDecision(groupName, unitName, timeCondition);
    }

}