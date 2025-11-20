package cn.szhg.profile.controller.politicalPortrait;

import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.domain.service.politicalPortrait.CareerService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治生态画像-行权画像与工作强度指标
 * 对应career表查数据
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait/career")
public class CareerController {

    private final CareerService careerService;

    /**
     * 政治生态画像-行权画像 and 工作强度指标
     * 根据海关名称获取该海关下所有科室
     *
     * @param customCode 关区名称
     * @return 科室名称列表
     */
    @GetMapping("/getDeptNameByCustomName")
    public Result<?> getDeptNameByCustomCode(String customCode) {
        return Result.success(careerService.getDeptNameByCustomCode(customCode));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位作业量趋势行权痕迹柱状图数据
     */
    @GetMapping("/getTraceUnitEChart")
    public Result<?> getTraceUnitBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitBarChartOption(request));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位科室作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位科室作业量趋势行权痕迹柱状图数据
     */
    @GetMapping("/getDeptTraceUnitEChart")
    public Result<?> getTraceUnitDeptBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitDeptBarChartOption(request));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位关区作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位关区作业量趋势行权痕迹柱状图数据
     */
    @GetMapping("/getCustomTraceUnitEChart")
    public Result<?> getTraceUnitCustomBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitCustomBarChartOption(request));
    }

    /**
     * 政治生态画像-行权画像 and 工作强度指标
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位人员作业量趋势行权痕迹柱状图数据
     */
    @GetMapping("/getPersonEChart")
    public Result<?> getTraceUnitPersonBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitPersonBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位工作强度指标画像柱状图详情
     *
     * @param request 请求参数
     * @return 单位工作强度指标画像柱状图数据
     */
    @GetMapping("/getWorkIndexEChart")
    public Result<?> getTraceUnitWorkIndexBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitWorkIndexBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位科室工作强度指标画像数据
     *
     * @param request 请求参数
     * @return 单位科室工作强度指标画像数据
     */
    @GetMapping("/getDeptWorkIndexEChart")
    public Result<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitDeptWorkIndexBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位关区工作强度指标画像数据
     *
     * @param request 请求参数
     * @return 单位关区工作强度指标画像数据
     */
    @GetMapping("/getCustomWorkIndexEChart")
    public Result<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitCustomWorkIndexBarChartOption(request));
    }
}
