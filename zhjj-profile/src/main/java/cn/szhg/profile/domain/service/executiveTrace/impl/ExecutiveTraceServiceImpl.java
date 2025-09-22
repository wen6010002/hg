package cn.szhg.profile.domain.service.executiveTrace.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.dto.executiveTrace.CareerDTO;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.entity.EchartSeries;
import cn.szhg.profile.domain.request.executiveTrace.TraceRequest;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.profile.infrastructure.mysql.mapper.ExecutiveTraceMapper;
import cn.szhg.profile.vo.executiveTrace.PunishSituationVO;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static cn.szhg.profile.domain.constant.executiveTrace.ExecutiveTraceConstant.ROLE_ONE;
import static cn.szhg.profile.domain.constant.executiveTrace.ExecutiveTraceConstant.ROLE_ONE_DIVISOR;

/**
 * 行权痕迹-业务实现
 * 提供行权痕迹相关的核心业务逻辑实现，包括惩戒情况、履历信息、口岸信息和图表数据等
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
    public PunishSituationVO getPunishStatus(String code) {
        // 异步获取纪律处分数据
        CompletableFuture<Integrity> rpcFuture = CompletableFuture.supplyAsync(
                () -> xfProblemFacadeService.countAllDisciplines(code).getData(),
                executorService
        );
        // 异步获取四种形态数据
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(
                () -> fourFormService.firstFormInfo(code).size(), executorService
        );
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(
                () -> fourFormService.secondFormInfo(code).size(), executorService
        );
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(
                () -> fourFormService.thirdFormInfo(code).size(), executorService
        );
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(
                () -> fourFormService.fourthFormInfo(code).size(), executorService
        );
        // 合并所有异步任务结果
        CompletableFuture.allOf(rpcFuture, f1, f2, f3, f4).join();
        Integrity data = rpcFuture.getNow(new Integrity());
        PunishSituationVO punishSituationVO = new PunishSituationVO();
        punishSituationVO.setParty(data.getParty());
        punishSituationVO.setPolitics(data.getPolitics());
        punishSituationVO.setOrgHandle(data.getClue());
        // 计算四种形态总数
        punishSituationVO.setFourForm(f1.getNow(0) + f2.getNow(0) +
                f3.getNow(0) + f4.getNow(0));
        return punishSituationVO;
    }

    @Override
    public List<ResumeVO> getResume(String code) {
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
        // 查询行权痕迹柱状图原始数据
        List<CareerDTO> queryResult = executiveTraceMapper.queryCareerBarChartData(request);

        // 提取图例和X轴数据
        for (CareerDTO careerDTO : queryResult) {
            if (!xData.contains(careerDTO.getMonth())) {
                xData.add(careerDTO.getMonth());
            }
            //获取结果图例
            if (!legend.contains(careerDTO.getResult())) {
                legend.add(careerDTO.getResult());
            }
            //获取角色图例
            if (!legend.contains(careerDTO.getRole())) {
                legend.add(careerDTO.getRole());
            }
        }

        // 构建图表系列数据
        if(CollUtil.isNotEmpty(legend)) {
            for (String name : legend) {
                if(StringUtil.isBlank(name)) {
                    continue;
                }
                EchartSeries<Integer> echartSeries = new EchartSeries<>();
                echartSeries.setName(name);
                List<Integer> yDataList = new ArrayList<>();
                for (String month : xData) {
                    int ydata = 0;
                    for (CareerDTO careerDTO : queryResult) {
                        // 匹配当前系列和月份的数据
                        if (name.equals(careerDTO.getRole()) && month.equals(careerDTO.getMonth())) {
                            // 特殊处理ROLE_ONE角色的数据，进行除法运算
                            if (ObjectUtil.equals(careerDTO.getRole(), ROLE_ONE)) {
                                ydata = careerDTO.getCareerNum() / ROLE_ONE_DIVISOR;
                            } else {
                                ydata = careerDTO.getCareerNum();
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
