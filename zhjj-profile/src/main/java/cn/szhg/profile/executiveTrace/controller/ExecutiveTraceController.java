package cn.szhg.profile.executiveTrace.controller;

import cn.szhg.profile.executiveTrace.domain.entity.TraceRequest;
import cn.szhg.profile.executiveTrace.service.ExecutiveTraceService;
import cn.szhg.profile.personal.service.PersonalService;
import cn.szhg.web.vo.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 行权痕迹
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/executiveTrace")
public class ExecutiveTraceController {

    private final ExecutiveTraceService executiveTraceService;

    private final PersonalService personalService;

    /**
     * 行权痕迹-行政画像
     *
     * @param code 关号
     */
    @GetMapping("/getBasicInfo")
    public Result<?> getBasicInfo(String code) {
        return Result.success(personalService.getBasicInfo(code));
    }

    /**
     * 行权痕迹-惩戒情况
     *
     * @param code 关号
     */
    @GetMapping("/getPunishStatus")
    public Result<?> getPunishStatus(String code) {
        return Result.success(executiveTraceService.getPunishStatus(code));
    }

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    @GetMapping("/getResume")
    public Result<?> getResume(String code) {
        return Result.success(executiveTraceService.getResume(code));
    }

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     */
    @GetMapping("/getPortDict")
    public Result<?> getPortDict(String code) {
        return Result.success(executiveTraceService.getPortDict(code));
    }

    /**
     * 行权痕迹-疑似线索分析
     */
    @GetMapping("/pageQueryClue")
    //todo 请求参数：code、beginTime、endTime、current、size
    // 对应数据库：zhjj_analysis_result.all_clue
    // 返回参数：所有字段
    public Result<?> pageQueryClue(/*Page<Clue> page, TraceRequest request*/) {
        return Result.success(null);
    }

    /**
     * 行权痕迹-获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    @GetMapping("/queryBarChartData")
    public Result<?> queryBarChartData(@Valid TraceRequest request) {
        return Result.success(executiveTraceService.queryBarChartData(request));
    }
}
