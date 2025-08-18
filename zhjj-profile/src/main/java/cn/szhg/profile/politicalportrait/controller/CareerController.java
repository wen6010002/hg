package cn.szhg.profile.politicalportrait.controller;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.profile.politicalportrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalportrait.service.CareerService;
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
    public ResponseEntity<?> getDeptNameByCustomName(String customName) {
        return ResponseEntity.ok(careerService.getDeptNameByCustomName(customName));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * custom、career、ieFlag、deptName、StartTime、endTime
     */
    @GetMapping("/getTraceUnitBarChartOption")
    public ResponseEntity<?> getTraceUnitBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitBarChartOption(request));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位科室作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    @GetMapping("/getTraceUnitDeptBarChartOption")
    public ResponseEntity<?> getTraceUnitDeptBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitDeptBarChartOption(request));
    }


    /**
     * 政治生态画像-行权画像
     * 获取单位关区作业量趋势行权痕迹柱状图数据
     */
    @GetMapping("/getTraceUnitCustomBarChartOption")
    public ResponseEntity<?> getTraceUnitCustomBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitCustomBarChartOption(request));
    }

    /**
     * 政治生态画像-行权画像 and 工作强度指标
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * custom、career、ieFlag、deptName、startTime、role、pageSize
     */
    @GetMapping("/getTraceUnitPersonBarChartOption")
    public ResponseEntity<?> getTraceUnitPersonBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitPersonBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位工作强度指标画像柱状图详情
     */
    @GetMapping("/getTraceUnitWorkIndexBarChartOption")
    public ResponseEntity<?> getTraceUnitWorkIndexBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitWorkIndexBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位科室工作强度指标画像数据
     */
    @GetMapping("/getTraceUnitDeptWorkIndexBarChartOption")
    public ResponseEntity<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitDeptWorkIndexBarChartOption(request));
    }

    /**
     * 政治生态画像-工作强度指标
     * 获取单位关区工作强度指标画像数据
     */
    @GetMapping("/getTraceUnitCustomWorkIndexBarChartOption")
    public ResponseEntity<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequestDTO request) {
        return ResponseEntity.ok(careerService.getTraceUnitCustomWorkIndexBarChartOption(request));
    }
}
