package cn.szhg.profile.politicalPortrait.service;

import cn.szhg.profile.politicalPortrait.domain.entity.career.CareerRequest;
import cn.szhg.profile.politicalPortrait.domain.entity.career.EchartOption;
import cn.szhg.profile.politicalPortrait.vo.career.CareerVO;

import java.util.List;

/**
 * 政治生态画像
 * 行权画像与工作强度指标
 *
 * @author jinwuang
 */
public interface CareerService {

    /**
     * 根据海关名称获取该海关下所有科室
     *
     * @param customName 关区名称
     */
    List<CareerVO> getDeptNameByCustomName(String customName);

    /**
     * 获取单位作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    EchartOption<?> getTraceUnitBarChartOption(CareerRequest request);


    /**
     * 获取单位科室作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequest request);

    /**
     * 获取单位关区作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequest request);

    /**
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequest request);


    /**
     * 获取单位工作强度指标画像柱状图详情
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    EchartOption<?> getTraceUnitWorkIndexBarChartOption(CareerRequest request);


    /**
     * 获取单位科室工作强度指标画像数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request);

    /**
     * 获取单位关区工作强度指标画像数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request);
}
