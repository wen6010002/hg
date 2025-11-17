package cn.szhg.profile.controller.politicalPortrait;

import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.domain.service.politicalPortrait.CareerService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治生态画像-行权画像与工作强度指标控制器
 * 提供行权画像和工作强度指标的查询接口，支持按单位、科室、关区、人员等维度
 * 查询对应的柱状图统计数据
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait/career")
public class CareerController {

    private final CareerService careerService;

    /**
     * 获取政治生态画像-科室列表
     * 根据关区编码获取该关区下所有科室
     *
     * @param customCode 关区编码
     * @return 科室名称列表数据
     */
    @GetMapping("/getDeptNameByCustomName")
    public Result<?> getDeptNameByCustomCode(String customCode) {
        return Result.success(careerService.getDeptNameByCustomCode(customCode));
    }


    /**
     * 获取政治生态画像-行权画像（单位维度）
     * 查询单位作业量趋势的行权痕迹柱状图数据
     *
     * @param request 查询请求参数
     * @return 单位作业量趋势柱状图数据
     */
    @GetMapping("/getTraceUnitEChart")
    public Result<?> getTraceUnitBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitBarChartOption(request));
    }


    /**
     * 获取政治生态画像-行权画像（科室维度）
     * 查询单位科室作业量趋势的行权痕迹柱状图数据
     *
     * @param request 查询请求参数
     * @return 单位科室作业量趋势柱状图数据
     */
    @GetMapping("/getDeptTraceUnitEChart")
    public Result<?> getTraceUnitDeptBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitDeptBarChartOption(request));
    }


    /**
     * 获取政治生态画像-行权画像（关区维度）
     * 查询单位关区作业量趋势的行权痕迹柱状图数据
     *
     * @param request 查询请求参数
     * @return 单位关区作业量趋势柱状图数据
     */
    @GetMapping("/getCustomTraceUnitEChart")
    public Result<?> getTraceUnitCustomBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitCustomBarChartOption(request));
    }

    /**
     * 获取政治生态画像-行权画像（人员维度）
     * 查询单位人员作业量趋势的行权痕迹柱状图数据
     *
     * @param request 查询请求参数
     * @return 单位人员作业量趋势柱状图数据
     */
    @GetMapping("/getPersonEChart")
    public Result<?> getTraceUnitPersonBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitPersonBarChartOption(request));
    }

    /**
     * 获取政治生态画像-工作强度指标（单位维度）
     * 查询单位工作强度指标画像的柱状图数据
     *
     * @param request 查询请求参数
     * @return 单位工作强度指标柱状图数据
     */
    @GetMapping("/getWorkIndexEChart")
    public Result<?> getTraceUnitWorkIndexBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitWorkIndexBarChartOption(request));
    }

    /**
     * 获取政治生态画像-工作强度指标（科室维度）
     * 查询单位科室工作强度指标画像数据
     *
     * @param request 查询请求参数
     * @return 单位科室工作强度指标数据
     */
    @GetMapping("/getDeptWorkIndexEChart")
    public Result<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitDeptWorkIndexBarChartOption(request));
    }

    /**
     * 获取政治生态画像-工作强度指标（关区维度）
     * 查询单位关区工作强度指标画像数据
     *
     * @param request 查询请求参数
     * @return 单位关区工作强度指标数据
     */
    @GetMapping("/getCustomWorkIndexEChart")
    public Result<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request) {
        return Result.success(careerService.getTraceUnitCustomWorkIndexBarChartOption(request));
    }
}
