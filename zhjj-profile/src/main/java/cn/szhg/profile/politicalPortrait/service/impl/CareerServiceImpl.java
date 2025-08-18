package cn.szhg.profile.politicalPortrait.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.profile.politicalPortrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalPortrait.domain.enums.career.CareerEnums;
import cn.szhg.profile.politicalPortrait.infrastructure.mysql.mapper.CareerMapper;
import cn.szhg.profile.politicalPortrait.service.CareerService;
import cn.szhg.profile.politicalPortrait.domain.constant.career.CareerConstant;
import cn.szhg.profile.politicalPortrait.utils.FieldGetter;
import cn.szhg.profile.politicalPortrait.domain.entity.career.*;
import com.github.houbb.heaven.util.lang.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CareerServiceImpl implements CareerService {

    private final CareerMapper careerMapper;

    @Override
    public List<CareerEntity> getDeptNameByCustomName(String customName) {
        return careerMapper.getDeptNameByCustomName(customName);
    }

    @Override
    public EchartOption<?> getTraceUnitBarChartOption(CareerRequestDTO request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getRole);
    }

    @Override
    public EchartOption<?> queryCareerBarChartDataGroup(CareerRequestDTO request, FieldGetter<CareerEntity> fieldGetter){
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, fieldGetter);
    }

    @Override
    public EchartOption<?> getTraceUnitDeptBarChartOption(CareerRequestDTO request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getDeptName);
    }

    @Override
    public EchartOption<?> getTraceUnitCustomBarChartOption(CareerRequestDTO request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryCareerBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getCustomsCode);
    }

    @Override
    public EchartOption<?> getTraceUnitPersonBarChartOption(CareerRequestDTO request) {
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
    public EchartOption<?> getTraceUnitWorkIndexBarChartOption(CareerRequestDTO request) {
        request.setGroupBy(CareerEnums.ROLE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getRole);
    }

    @Override
    public EchartOption<?> getTraceUnitDeptWorkIndexBarChartOption(CareerRequestDTO request) {
        request.setGroupBy(CareerEnums.ASSIGN_DEPT_NAME.getValue());
        List<CareerEntity> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getDeptName);
    }

    @Override
    public EchartOption<?> getTraceUnitCustomWorkIndexBarChartOption(CareerRequestDTO request) {
        request.setGroupBy(CareerEnums.CUSTOMS_CODE.getValue());
        List<CareerEntity> queryResult = careerMapper.queryWorkIndexBarChartData(request);
        return getEchartOption(queryResult, CareerEntity::getCustomsCode);
    }


    /**
     * 构建饼图
     */
    private EchartOption<?> getEchartOption(List<CareerEntity> queryResult, FieldGetter<CareerEntity> fieldGetter) {
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<String> legend = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();

        for (CareerEntity careerEntity : queryResult) {
            if (!xData.contains(careerEntity.getMonth())) {
                xData.add(careerEntity.getMonth());
            }
            //获取角色
            if (!legend.contains(fieldGetter.getFieldValue(careerEntity))) {
                legend.add(careerEntity.getRole());
            }
        }
        // todo 等调试等时候再看能否优化一下 （3个for循环）
        if(CollUtil.isNotEmpty(legend)) {
            for (String name : legend) {
                if(StringUtil.isBlank(name))continue;
                EchartSeries<Integer> echartSeries = new EchartSeries<>();
                echartSeries.setName(name);
                List<Integer> yDataList = new ArrayList<>();
                for (String month : xData) {
                    if(StringUtil.isBlank(month))continue;
                    int ydata = 0;
                    for (CareerEntity careerEntity : queryResult) {
                        if (name.equals(fieldGetter.getFieldValue(careerEntity)) && month.equals(careerEntity.getMonth())) {
                            if (ObjectUtil.equals(careerEntity.getRole(), CareerConstant.ROLE_ONE)) {
                                ydata = careerEntity.getCareerNum() / 2;
                            } else {
                                ydata = careerEntity.getCareerNum();
                            }
                        }
                    }
                    yDataList.add(ydata);
                }
                echartSeries.setData(yDataList);
                series.add(echartSeries);
            }
        }
        echartOption.setLegend(legend);
        echartOption.setXaxisData(xData);
        echartOption.setSeriesData(series);

        return echartOption;
    }
}
