package cn.szhg.profile.controller.executiveTrace;

import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.personal.PersonalService;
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
     * @return 个人基本信息
     */
    @GetMapping("/getBasicInfo")
    public Result<?> getBasicInfo(String code) {
        return Result.success(personalService.getBasicInfo(code));
    }

    /**
     * 行权痕迹-惩戒情况
     *
     * @param code 关号
     * @return 惩戒情况详情
     */
    @GetMapping("/getPunishStatus")
    public Result<?> getPunishStatus(String code) {
        return Result.success(executiveTraceService.getPunishStatus(code));
    }

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     * @return 个人履历列表
     */
    @GetMapping("/getResume")
    public Result<?> getResume(String code) {
        return Result.success(executiveTraceService.getResume(code));
    }

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     * @return 口岸名称列表
     */
    @GetMapping("/getPortDict")
    public Result<?> getPortDict(String code) {
        return Result.success(executiveTraceService.getPortDict(code));
    }

    /**
     * 行权痕迹-疑似线索分析
     *
     * @param request 请求参数
     * @return 疑似线索数据
     */
    @GetMapping("/pageQueryClue")
    public Result<?> pageQueryClue(TraceRequest request) {
        return Result.success(executiveTraceService.pageQueryClue(request));
    }

    /**
     * 行权痕迹-获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据对象
     */
    @GetMapping("/queryBarChartData")
    public Result<?> queryBarChartData(@Valid TraceRequest request) {
        return Result.success(executiveTraceService.queryBarChartData(request));
    }

//    /**
//     * 获取模型详细信息
//     *
//     * @return 模型详细信息d
//     */
//    @PostMapping("/getModelInfo")
//    public Result<?> getAllClueByModelCode(@RequestBody ModelRequest request) {
//        return Result.success(executiveTraceService.getAllClueByModelCode(request.getClueId(), request.getModelCode()));
//    }
}
