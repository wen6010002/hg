package cn.szhg.profile.politicalPortrait.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.profile.politicalPortrait.domain.constant.career.CareerConstant;
import cn.szhg.profile.politicalPortrait.domain.entity.career.CareerRequest;
import cn.szhg.profile.politicalPortrait.domain.entity.career.CareerEntity;
import cn.szhg.profile.politicalPortrait.domain.entity.career.EchartOption;
import cn.szhg.profile.politicalPortrait.domain.entity.career.EchartSeries;
import cn.szhg.profile.politicalPortrait.domain.enums.career.CareerEnums;
import cn.szhg.profile.politicalPortrait.infrastructure.mysql.mapper.CareerMapper;
import cn.szhg.profile.politicalPortrait.service.CareerService;
import cn.szhg.profile.politicalPortrait.utils.FieldGetter;
import cn.szhg.profile.politicalPortrait.vo.career.CareerVO;
import com.github.houbb.heaven.util.lang.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CareerServiceImpl implements CareerService {

    private final CareerMapper careerMapper;

    @Override
    public List<CareerVO> getDeptNameByCustomName(String customName) {
        return careerMapper.getDeptNameByCustomName(customName);
    }

    @Override
    public EchartOption<?> getTraceUnitBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getRole);
    }

    @Override
    public EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getDeptName);
    }

    @Override
    public EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getCustomsCode);
    }

    @Override
    public EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequest request) {
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();

        List<CareerEntity> queryResult = careerMapper.getTraceUnitPersonBarChartOption(request);
        for (CareerEntity career : queryResult) {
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
        List<CareerEntity> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getRole);
    }

    @Override
    public EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerEntity> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getDeptName);
    }

    @Override
    public EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequest request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getCustomsCode);
    }

    /**
     * 构建柱状图/折线图选项（按角色和月份统计人数）
     */
    private EchartOption<Integer> getEchartOption(List<CareerEntity> queryResult, FieldGetter<CareerEntity> fieldGetter) {
        // 过滤空数据
        List<CareerEntity> validData = queryResult.stream()
                .filter(Objects::nonNull)
                .filter(entity -> StringUtil.isNotBlank(entity.getMonth()))
                .filter(entity -> StringUtil.isNotBlank(fieldGetter.getFieldValue(entity)))
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(validData)) {
            return new EchartOption<>();
        }

        // 提取去重的 xData（月份）和 legend（分组字段值，如角色）
        Set<String> monthSet = validData.stream()
                .map(CareerEntity::getMonth)
                .collect(Collectors.toCollection(LinkedHashSet::new)); // 保持顺序

        Set<String> legendSet = validData.stream()
                .map(fieldGetter::getFieldValue)
                .filter(StringUtil::isNotBlank)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        List<String> xData = new ArrayList<>(monthSet);
        List<String> legend = new ArrayList<>(legendSet);

        // 预处理数据：Map<role, Map<month, value>>
        Map<String, Map<String, Integer>> dataMap = new HashMap<>();
        for (CareerEntity entity : validData) {
            String role = fieldGetter.getFieldValue(entity);
            String month = entity.getMonth();

            dataMap.computeIfAbsent(role, k -> new HashMap<>());
            Map<String, Integer> monthData = dataMap.get(role);

            int value = ObjectUtil.equals(entity.getRole(), CareerConstant.ROLE_ONE) ?
                    entity.getCareerNum() / 2 : entity.getCareerNum();

            monthData.merge(month, value, Integer::sum); // 支持同一 role+month 多条记录
        }

        // 构建 series
        List<EchartSeries<Integer>> series = new ArrayList<>();
        for (String roleName : legend) {
            EchartSeries<Integer> echartSeries = new EchartSeries<>();
            echartSeries.setName(roleName);
            List<Integer> yData = new ArrayList<>();
            for (String month : xData) {
                yData.add(dataMap.getOrDefault(roleName, Collections.emptyMap()).getOrDefault(month, 0));
            }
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
