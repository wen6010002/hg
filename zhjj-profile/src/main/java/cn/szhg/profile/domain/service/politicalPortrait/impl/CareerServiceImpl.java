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
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class CareerServiceImpl implements CareerService {

    private final CareerMapper careerMapper;

    @Override
    public List<AllCareerVO> getDeptNameByCustomCode(String customCode) {
        return careerMapper.getDeptNameByCustomCode(customCode);
    }

    @Override
    public EchartOption<?> getTraceUnitBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerVO> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getRole);
    }

    @Override
    public EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerVO> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getDeptName);
    }

    @Override
    public EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerVO> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getCustomsCode);
    }

    @Override
    public EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequest request) {
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();

        List<CareerVO> queryResult = careerMapper.getTraceUnitPersonBarChartOption(request);
        for (CareerVO career : queryResult) {
            EchartSeries<Integer> echartSeries = new EchartSeries<>();
            echartSeries.setName(career.getPersonCode());
            echartSeries.setValue(career.getCareerNum());
            series.add(echartSeries);
        }
        echartOption.setSeriesData(series);
        return echartOption;
    }

    @Override
    public EchartOption<?> getTraceUnitWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerVO> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getRole);
    }

    @Override
    public EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerVO> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getDeptName);
    }

    @Override
    public EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerVO> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerVO::getCustomsCode);
    }

    @Override
    public EchartOption<Integer> getTraceBarChartOption(CareerRequest request) {
        return getEchartOption(careerMapper.queryCareerBarChartData(request), StrUtil.equals(request.getGroupBy(), CareerEnums.ROLE.getValue()) ? CareerVO::getRole : CareerVO::getResult);
    }

    /**
     * 构建柱状图/折线图选项（按角色和月份统计人数）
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
}
