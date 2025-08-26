package cn.szhg.profile.executiveTrace.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.executiveTrace.domain.entity.*;
import cn.szhg.profile.executiveTrace.infrastructure.mysql.mapper.ExecutiveTraceMapper;
import cn.szhg.profile.executiveTrace.service.ExecutiveTraceService;
import cn.szhg.profile.politicalPortrait.service.FourFormService;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static cn.szhg.profile.executiveTrace.domain.constant.ExecutiveTraceConstant.ROLE_ONE;

/**
 * 行权痕迹-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class ExecutiveTraceServiceImpl implements ExecutiveTraceService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final ExecutiveTraceMapper executiveTraceMapper;

    private final XfProblemFacadeService xfProblemFacadeService;

    private final FourFormService fourFormService;
    @Override
    public PunishSituation getPunishStatus(String code) {
        CompletableFuture<Integrity> rpcFuture = CompletableFuture.supplyAsync(
                () -> xfProblemFacadeService.countAllDisciplines(code).getData(),
                executorService
        );
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(
                () -> fourFormService.firstFormCountByCode(code), executorService
        );
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(
                () -> fourFormService.secondFormCountByCode(code), executorService
        );
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(
                () -> fourFormService.thirdFormCountByCode(code), executorService
        );
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(
                () -> fourFormService.fourthFormCountByCode(code), executorService
        );
        // 合并结果
        CompletableFuture.allOf(rpcFuture, f1, f2, f3, f4).join();
        Integrity data = rpcFuture.getNow(new Integrity());
        PunishSituation punishSituation = new PunishSituation();
        punishSituation.setParty(data.getParty());
        punishSituation.setPolitics(data.getPolitics());
        punishSituation.setOrgHandle(data.getClue());
        punishSituation.setFourForm(f1.getNow(0) + f2.getNow(0) +
                f3.getNow(0) + f4.getNow(0));
        return punishSituation;
    }

    @Override
    public List<Resume> getResume(String code) {
        return executiveTraceMapper.getResume(code);
    }

    @Override
    public List<String> getPortDict(String code) {
        return executiveTraceMapper.getPortDict(code);
    }

    @Override
    public EchartOption<Integer> queryBarChartData(TraceRequest request) {
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<String> legend = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();
        List<Career> queryResult = executiveTraceMapper.queryCareerBarChartData(request);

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