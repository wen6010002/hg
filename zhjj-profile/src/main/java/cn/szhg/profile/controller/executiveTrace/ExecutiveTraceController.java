package cn.szhg.profile.controller.executiveTrace;

import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.profile.domain.request.executiveTrace.ModelRequest;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.web.vo.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


/**
 * 行权痕迹控制器
 * 提供关员行权痕迹相关数据的查询接口，包括基本信息、惩戒情况、个人履历、
 * 参与口岸、疑似线索分析等功能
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
     * 获取行权痕迹-行政画像信息
     * 查询指定关员的个人基本信息，包括姓名、职位、部门等基本行政信息
     *
     * @param code 关员编号/关号
     * @return 个人基本信息数据
     */
    @GetMapping("/getBasicInfo")
    public Result<?> getBasicInfo(String code) {
        return Result.success(personalService.getBasicInfo(code));
    }

    /**
     * 获取行权痕迹-惩戒情况
     * 查询指定关员的纪律处分及相关惩戒信息详情
     *
     * @param code 关员编号/关号
     * @return 惩戒情况详情数据
     */
    @GetMapping("/getPunishStatus")
    public Result<?> getPunishStatus(String code) {
        return Result.success(executiveTraceService.getPunishStatus(code));
    }

    /**
     * 获取行权痕迹-个人履历
     * 查询指定关员的工作履历信息，包括历任职位、工作地点等
     *
     * @param code 关员编号/关号
     * @return 个人履历信息列表
     */
    @GetMapping("/getResume")
    public Result<?> getResume(String code) {
        return Result.success(executiveTraceService.getResume(code));
    }

    /**
     * 获取行权痕迹-关员参与的口岸列表
     * 查询指定关员参与过的各个口岸名称
     *
     * @param code 关员编号/关号
     * @return 口岸名称列表
     */
    @GetMapping("/getPortDict")
    public Result<?> getPortDict(String code) {
        return Result.success(executiveTraceService.getPortDict(code));
    }

    /**
     * 获取行权痕迹-疑似线索分页查询
     * 分页查询与指定关员相关的疑似问题线索数据
     *
     * @param request 分页查询请求参数
     * @return 疑似线索数据分页结果
     */
    @GetMapping("/pageQueryClue")
    public Result<?> pageQueryClue(TraceRequest request) {
        return Result.success(executiveTraceService.pageQueryClue(request));
    }

    /**
     * 获取行权痕迹-柱状图数据
     * 获取关员行权痕迹的柱状图统计数据，用于可视化展示
     *
     * @param request 查询条件请求参数
     * @return 柱状图数据对象
     */
    @GetMapping("/queryBarChartData")
    public Result<?> queryBarChartData(@Valid TraceRequest request) {
        return Result.success(executiveTraceService.queryBarChartData(request));
    }

    /**
     * 获取模型详细信息
     * 根据线索ID和模型编码获取相应的模型分析详细信息
     *
     * @param request 包含线索ID和模型编码的请求参数
     * @return 模型详细信息数据
     */
    @PostMapping("/getModelInfo")
    public Result<?> getAllClueByModelCode(@RequestBody ModelRequest request) {
        return Result.success(executiveTraceService.getAllClueByModelCode(request.getClueId(), request.getModelCode()));
    }
}
