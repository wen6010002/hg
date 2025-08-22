package cn.szhg.profile.trace.controller;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.profile.politicalPortrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.trace.service.TraceService;
import cn.szhg.profile.personal.service.PersonalService;
import cn.szhg.web.vo.Result;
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
@RequestMapping("/trace")
public class TraceController {

    private final TraceService traceService;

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
        return Result.success(traceService.getPunishStatus(code));
    }

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    @GetMapping("/getResume")
    public Result<?> getResume(String code) {
        return Result.success(personalService.getResume(code));
    }

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     */
    @GetMapping("/getPortDict")
    public Result<?> getPortDict(String code) {
        return Result.success(traceService.getPortDict(code));
    }

    /**
     * 行权痕迹-疑似线索分析
     */
    @GetMapping("/pageQueryClue")
    // todo 跨库查询，改rpc
    // 请求参数：code、startTime、endTime、pageNo（current）、pageSize（size）
    // 对应数据库：zhjj_analysis_result.all_clue
    // 返回参数：所有字段
    public Result<?> pageQueryClue(/*Page<Clue> page, TraceRequest request*/) {
        return Result.success(null);
    }

    /**
     * 行权痕迹-根据结果获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    @GetMapping("/queryCareerBarChartDataGroupByResult")
    public Result<?> queryCareerBarChartDataGroupByResult(CareerRequestDTO request) {
        return Result.success(traceService.queryCareerBarChartDataGroupByResult(request));
    }

    /**
     * 行权痕迹-根据角色获取行权痕迹柱状图数据
     * @param request 请求参数
     */
    @GetMapping("/queryCareerBarChartDataGroupByRole")
    public Result<?> queryCareerBarChartDataGroupByRole(CareerRequestDTO request) {
        return Result.success(traceService.queryCareerBarChartDataGroupByRole(request));
    }
}
