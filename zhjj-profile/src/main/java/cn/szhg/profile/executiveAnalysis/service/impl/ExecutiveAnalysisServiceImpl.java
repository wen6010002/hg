package cn.szhg.profile.executiveAnalysis.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.executiveAnalysis.domain.entity.*;
import cn.szhg.profile.executiveAnalysis.infrastructure.mysql.mapper.ExecutiveAnalysisMapper;
import cn.szhg.profile.executiveAnalysis.service.ExecutiveAnalysisService;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import static cn.szhg.profile.executiveAnalysis.domain.constant.ExecutiveAnalysisConstant.*;

/**
 * 行权痕迹-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class ExecutiveAnalysisServiceImpl implements ExecutiveAnalysisService {


    private final ExecutiveAnalysisMapper executiveAnalysisMapper;
    private final XfProblemFacadeService xfProblemFacadeService;

    /**
     * 行权痕迹-惩戒情况
     *
     * @param code 关号
     */
    @Override
    public PunishSituation getPunishStatus(String code) {
        Integrity data = xfProblemFacadeService.countAllDisciplines(code).getData();
        PunishSituation punishSituation = new PunishSituation();
        punishSituation.setParty(data.getParty());
        punishSituation.setPolitics(data.getPolitics());
        punishSituation.setOrgHandle(0);
        punishSituation.setFourForm(0);

        return punishSituation;
    }

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    @Override
    public List<Resume> getResume(String code) {
        return executiveAnalysisMapper.getResume(code);
    }

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     */
    @Override
    public List<String> getPortDict(String code) {
        return executiveAnalysisMapper.getPortDict(code);
    }

    /**
     * 根据结果获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    @Override
    public EchartOption<Integer> queryCareerBarChartDataGroupByResult(TraceRequest request) {
        //根据结果获取
        request.setGroupBy(RESULT);
        return getEchartOption(request);
    }

    /**
     * 根据角色获取行权痕迹柱状图数据
     *
     * @param request   请求参数
     * @return 柱状图数据
     */
    @Override
    public EchartOption<Integer> queryCareerBarChartDataGroupByRole(TraceRequest request) {
        //根据角色获取
        request.setGroupBy(ROLE);
        return getEchartOption(request);
    }

    /**
     *  获取饼图
     */
    private EchartOption<Integer> getEchartOption(TraceRequest request){
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<String> legend = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();
        List<Career> queryResult = executiveAnalysisMapper.queryCareerBarChartData(request);

        for (Career career : queryResult) {
            if (!xData.contains(career.getMonth())) {
                xData.add(career.getMonth());
            }
            //获取结果
            if (!legend.contains(career.getResult())) {
                legend.add(career.getResult());
            }
            //获取角色
            if (!legend.contains(career.getRole())) {
                legend.add(career.getRole());
            }
        }

        if(CollUtil.isNotEmpty(legend)) {
            for (String name : legend) {
                if(StringUtil.isBlank(name))continue;
                EchartSeries<Integer> echartSeries = new EchartSeries<>();
                echartSeries.setName(name);
                List<Integer> yDataList = new ArrayList<>();
                for (String month : xData) {
                    int ydata = 0;
                    for (Career career : queryResult) {
                        if (name.equals(career.getRole()) && month.equals(career.getMonth())) {
                            if (ObjectUtil.equals(career.getRole(), ROLE_ONE)) {
                                ydata = career.getCareerNum() / 2;
                            } else {
                                ydata = career.getCareerNum();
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