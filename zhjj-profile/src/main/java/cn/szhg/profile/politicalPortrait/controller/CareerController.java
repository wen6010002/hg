package cn.szhg.profile.politicalPortrait.controller;

import cn.szhg.profile.politicalPortrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalPortrait.service.CareerService;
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
     * @param customName 关区名称
     */
    @GetMapping("/getDeptNameByCustomName")
    public Result<?> getDeptNameByCustomName(String customName) {
        return Result.success(careerService.getDeptNameByCustomName(customName));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * custom、career、ieFlag、deptName、StartTime、endTime
     */
    @GetMapping("/getTraceUnitBarChartOption")
    public Result<?> getTraceUnitBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitBarChartOption(request));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位科室作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    @GetMapping("/getTraceUnitDeptBarChartOption")
    public Result<?> getTraceUnitDeptBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitDeptBarChartOption(request));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位关区作业量趋势行权痕迹柱状图数据
     */
    @GetMapping("/getTraceUnitCustomBarChartOption")
    public Result<?> getTraceUnitCustomBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitCustomBarChartOption(request));
    }

    /**
     * 政治生态画像-行权画像 and 工作强度指标
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * custom、career、ieFlag、deptName、startTime、role、pageSize
     */
    @GetMapping("/getTraceUnitPersonBarChartOption")
    public Result<?> getTraceUnitPersonBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitPersonBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位工作强度指标画像柱状图详情
     */
    @GetMapping("/getTraceUnitWorkIndexBarChartOption")
    public Result<?> getTraceUnitWorkIndexBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitWorkIndexBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位科室工作强度指标画像数据
     */
    @GetMapping("/getTraceUnitDeptWorkIndexBarChartOption")
    public Result<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitDeptWorkIndexBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位关区工作强度指标画像数据
     */
    @GetMapping("/getTraceUnitCustomWorkIndexBarChartOption")
    public Result<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequestDTO request) {
        return Result.success(careerService.getTraceUnitCustomWorkIndexBarChartOption(request));
    }
}
