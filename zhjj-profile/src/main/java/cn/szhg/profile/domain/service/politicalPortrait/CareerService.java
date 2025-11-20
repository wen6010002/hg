package cn.szhg.profile.domain.service.politicalPortrait;

import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.vo.politicalPortrait.career.AllCareerVO;

import java.util.List;

/**
 * 政治生态画像
 * 行权画像与工作强度指标
 *
 * @author jinwuang
 */
public interface CareerService {

    /**
     * 政治生态画像-行权画像 and 工作强度指标
     * 根据海关名称获取该海关下所有科室
     *
     * @param customCode 关区名称
     * @return 科室名称列表
     */
    List<AllCareerVO> getDeptNameByCustomCode(String customCode);

    /**
     * 政治生态画像-行权画像
     * 获取单位作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位作业量趋势行权痕迹柱状图数据
     */
    EchartOption<?> getTraceUnitBarChartOption(CareerRequest request);

    /**
     * 政治生态画像-行权画像
     * 获取单位科室作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位科室作业量趋势行权痕迹柱状图数据
     */
    EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequest request);

    /**
     * 政治生态画像-行权画像
     * 获取单位关区作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位关区作业量趋势行权痕迹柱状图数据
     */
    EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequest request);

    /**
     * 政治生态画像-行权画像 and 工作强度指标
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 单位人员作业量趋势行权痕迹柱状图数据
     */
    EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequest request);

    /**
     * 政治生态画像-工作强度指标
     * 获取单位工作强度指标画像柱状图详情
     *
     * @param request 请求参数
     * @return 单位工作强度指标画像柱状图数据
     */
    EchartOption<?> getTraceUnitWorkIndexBarChartOption(CareerRequest request);

    /**
     * 政治生态画像-工作强度指标
     * 获取单位科室工作强度指标画像数据
     *
     * @param request 请求参数
     * @return 单位科室工作强度指标画像数据
     */
    EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request);

    /**
     * 政治生态画像-工作强度指标
     * 获取单位关区工作强度指标画像数据
     *
     * @param request 请求参数
     * @return 单位关区工作强度指标画像数据
     */
    EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request);

    /**
     * 获取柱状图数据
     * @param request 请求参数
     * @return 单位人员作业量趋势行权痕迹柱状图数据
     */
    EchartOption<Integer> getTraceBarChartOption(CareerRequest request);
}
