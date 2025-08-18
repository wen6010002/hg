package cn.szhg.profile.politicalportrait.service;

import cn.szhg.profile.politicalportrait.domain.entity.career.CareerEntity;
import cn.szhg.profile.politicalportrait.domain.entity.career.EchartOption;
import cn.szhg.profile.politicalportrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalportrait.utils.FieldGetter;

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
    List<CareerEntity> getDeptNameByCustomName(String customName);

    /**
     * 获取单位作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    EchartOption<?> getTraceUnitBarChartOption(CareerRequestDTO request);


    /**
     * 获取单位科室作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequestDTO request);

    /**
     * 获取单位关区作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequestDTO request);

    /**
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequestDTO request);


    /**
     * 获取单位工作强度指标画像柱状图详情
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    EchartOption<?> getTraceUnitWorkIndexBarChartOption(CareerRequestDTO request);


    /**
     * 获取单位科室工作强度指标画像数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequestDTO request);

    /**
     * 获取单位关区工作强度指标画像数据
     *
     * @param request 请求参数
     */
    EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequestDTO request);


    /**
     * 获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    EchartOption<?> queryCareerBarChartDataGroup(CareerRequestDTO request, FieldGetter<CareerEntity> fieldGetter);
}
