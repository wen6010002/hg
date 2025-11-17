package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.profile.domain.constant.politicalPortrait.CareerConstant;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.entity.EchartSeries;
import cn.szhg.profile.domain.enums.politicalPortrait.CareerEnums;
import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.domain.service.politicalPortrait.CareerService;
import cn.szhg.profile.infrastructure.mysql.mapper.CareerMapper;
import cn.szhg.profile.utils.FieldGetter;
import cn.szhg.profile.vo.politicalPortrait.career.AllCareerVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CareerVO;
import com.github.houbb.heaven.util.lang.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 政治生态画像-职业轨迹服务实现类
 * 提供履职轨迹、岗位统计、工作指标等数据的查询和图表展示功能
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class CareerServiceImpl implements CareerService {

    private final CareerMapper careerMapper;

    /**
     * 根据海关编码获取部门名称列表
     *
     * @param customCode 海关编码
     * @return 部门名称列表
     */
    @Override
    public List<AllCareerVO> getDeptNameByCustomCode(String customCode) {
        customCode = fixedCode(customCode);
        return careerMapper.getDeptNameByCustomCode(customCode);
    }

    /**
     * 获取履职轨迹按角色统计的柱状图数据
     * 按照人员角色（职级）维度统计履职轨迹数量
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含按月份和角色统计的履职数量
     */
    @Override
    public EchartOption<?> getTraceUnitBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerVO> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getRole);
    }

    /**
     * 获取履职轨迹按部门统计的柱状图数据
     * 按照部门维度统计履职轨迹数量
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含按月份和部门统计的履职数量
     */
    @Override
    public EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerVO> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getDeptName);
    }

    /**
     * 获取履职轨迹按海关编码统计的柱状图数据
     * 按照海关编码（关区）维度统计履职轨迹数量
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含按月份和海关统计的履职数量
     */
    @Override
    public EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerVO> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getCustomsCode);
    }

    /**
     * 获取履职轨迹按人员统计的柱状图数据
     * 统计每个人员的履职轨迹数量，用于个人履职情况分析
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含每个人员的履职数量
     */
    @Override
    public EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequest request) {
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();

        // 查询人员履职数据
        List<CareerVO> queryResult = careerMapper.getTraceUnitPersonBarChartOption(request);
        // 构建图表系列数据
        for (CareerVO career : queryResult) {
            EchartSeries<Integer> echartSeries = new EchartSeries<>();
            echartSeries.setName(career.getPersonCode());
            echartSeries.setValue(career.getCareerNum());
            series.add(echartSeries);
        }
        echartOption.setSeriesData(series);
        return echartOption;
    }

    /**
     * 获取工作指标按角色统计的柱状图数据
     * 按照人员角色（职级）维度统计工作指标完成情况
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含按月份和角色统计的工作指标数据
     */
    @Override
    public EchartOption<?> getTraceUnitWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerVO> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getRole);
    }

    /**
     * 获取工作指标按部门统计的柱状图数据
     * 按照部门维度统计工作指标完成情况
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含按月份和部门统计的工作指标数据
     */
    @Override
    public EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerVO> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getDeptName);
    }

    /**
     * 获取工作指标按海关编码统计的柱状图数据
     * 按照海关编码（关区）维度统计工作指标完成情况
     *
     * @param request 职业轨迹查询请求，包含时间范围和海关编码
     * @return Echart图表配置选项，包含按月份和海关统计的工作指标数据
     */
    @Override
    public EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerVO> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getCustomsCode);
    }

    /**
     * 获取履职轨迹柱状图数据（通用方法）
     * 根据请求中的分组字段动态构建图表数据
     *
     * @param request 职业轨迹查询请求，包含时间范围、海关编码和分组字段
     * @return Echart图表配置选项
     */
    @Override
    public EchartOption<Integer> getTraceBarChartOption(CareerRequest request) {
        return getEchartOption(careerMapper.queryCareerBarChartData(request), StrUtil.equals(request.getGroupBy(), CareerEnums.ROLE.getValue()) ? CareerVO::getRole : CareerVO::getResult);
    }

    /**
     * 构建柱状图/折线图选项（按角色和月份统计人数）
     * 根据查询结果和字段提取器，构建EChart图表数据结构
     *
     * @param queryResult 查询结果列表
     * @param fieldGetter 字段提取器，用于从CareerVO中提取分组字段（如角色、部门等）
     * @return EChart图表配置选项，包含图例、X轴数据（月份）和系列数据
     */
    private EchartOption<Integer> getEchartOption(List<CareerVO> queryResult, FieldGetter<CareerVO> fieldGetter) {
        // 过滤空数据
        List<CareerVO> validData = queryResult.stream()
                .filter(Objects::nonNull)
                .filter(entity -> StringUtil.isNotBlank(entity.getMonth()))
                .filter(entity -> StringUtil.isNotBlank(fieldGetter.getFieldValue(entity)))
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(validData)) {
            return new EchartOption<>();
        }

        // 提取去重的 xData（月份）和 legend（分组字段值，如角色）
        Set<String> monthSet = validData.stream()
                .map(CareerVO::getMonth)
                // 保持顺序
                .collect(Collectors.toCollection(LinkedHashSet::new));
        Set<String> legendSet = validData.stream()
                .map(fieldGetter::getFieldValue)
                .filter(StringUtil::isNotBlank)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        List<String> xData = new ArrayList<>(monthSet);
        List<String> legend = new ArrayList<>(legendSet);

        // 预处理数据：Map<role, Map<month, value>>
        Map<String, Map<String, Integer>> dataMap = new HashMap<>();
        for (CareerVO entity : validData) {
            String role = fieldGetter.getFieldValue(entity);
            String month = entity.getMonth();

            dataMap.computeIfAbsent(role, k -> new HashMap<>());
            Map<String, Integer> monthData = dataMap.get(role);

            int value = ObjectUtil.equals(entity.getRole(), CareerConstant.ROLE_ONE) ?
                    entity.getCareerNum() / CareerConstant.ROLE_ONE_DIVISOR : entity.getCareerNum();
            // 支持同一 role+month 多条记录
            monthData.merge(month, value, Integer::sum);
        }

        // 构建 series
        List<EchartSeries<Integer>> series = new ArrayList<>();
        for (String roleName : legend) {
            EchartSeries<Integer> echartSeries = new EchartSeries<>();
            echartSeries.setName(roleName);
            List<Integer> yData = new ArrayList<>();
            int sum = 0;
            for (String month : xData) {
                int data = dataMap.getOrDefault(roleName, Collections.emptyMap()).getOrDefault(month, 0);
                yData.add(data);
                sum += data;
            }
            echartSeries.setValue(sum);
            echartSeries.setData(yData);
            series.add(echartSeries);
        }

        // 构建返回对象
        EchartOption<Integer> echartOption = new EchartOption<>();
        echartOption.setLegend(legend);
        echartOption.setXaxisData(xData);
        echartOption.setSeriesData(series);
        return echartOption;
    }

    /**
     * 修正关区代码（特判深圳海关
     * @param customCode 关区代码
     * @return 修正后的关区代码
     */
    private String fixedCode(String customCode) {
        return "null".equals(customCode) ? null : customCode;
    }
}
