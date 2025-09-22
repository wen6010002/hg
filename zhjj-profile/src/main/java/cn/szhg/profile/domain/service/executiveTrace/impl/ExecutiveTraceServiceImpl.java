package cn.szhg.profile.domain.service.executiveTrace.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.entity.EchartSeries;
import cn.szhg.profile.domain.request.executiveTrace.TraceRequest;
import cn.szhg.profile.infrastructure.mysql.mapper.ExecutiveTraceMapper;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.profile.domain.dto.executiveTrace.CareerDTO;
import cn.szhg.profile.vo.executiveTrace.PunishSituationVO;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static cn.szhg.profile.domain.constant.executiveTrace.ExecutiveTraceConstant.ROLE_ONE;
import static cn.szhg.profile.domain.constant.executiveTrace.ExecutiveTraceConstant.ROLE_ONE_DIVISOR;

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
    /**
     * 获取惩戒情况信息
     * 通过异步方式同时查询各种惩戒数据，包括党纪、政纪、组织处理和四种形态
     *
     * @param code 关员编号
     * @return 惩戒情况详情，包含党纪、政纪、组织处理等信息
     */
    @Override
    @Transactional(readOnly = true)
    public PunishSituationVO getPunishStatus(String code) {
        CompletableFuture<Integrity> rpcFuture = CompletableFuture.supplyAsync(
                () -> xfProblemFacadeService.countAllDisciplines(code).getData(),
                executorService
        );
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
        // 合并结果
        CompletableFuture.allOf(rpcFuture, f1, f2, f3, f4).join();
        Integrity data = rpcFuture.getNow(new Integrity());
        PunishSituationVO punishSituationVO = new PunishSituationVO();
        punishSituationVO.setParty(data.getParty());
        punishSituationVO.setPolitics(data.getPolitics());
        punishSituationVO.setOrgHandle(data.getClue());
        punishSituationVO.setFourForm(f1.getNow(0) + f2.getNow(0) +
                f3.getNow(0) + f4.getNow(0));
        return punishSituationVO;
    }

    /**
     * 获取个人履历信息
     *
     * @param code 关员编号
     * @return 履历信息列表，包含职务变动、工作经历等
     */
    @Override
    public List<ResumeVO> getResume(String code) {
        return executiveTraceMapper.getResume(code);
    }

    /**
     * 获取关员参与的口岸列表
     *
     * @param code 关员编号
     * @return 口岸名称列表
     */
    @Override
    public List<String> getPortDict(String code) {
        return executiveTraceMapper.getPortDict(code);
    }

    /**
     * 获取行权痕迹柱状图数据
     * 用于行权痕迹模块的可视化展示，支持按月份统计不同角色的作业量
     *
     * @param request 查询条件，包含时间范围、角色类型等过滤条件
     * @return 柱状图数据对象，包含图例、X轴数据和系列数据
     */
    @Override
    public EchartOption<Integer> queryBarChartData(TraceRequest request) {
        EchartOption<Integer> echartOption = new EchartOption<>();
        List<String> legend = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        List<EchartSeries<Integer>> series = new ArrayList<>();
        List<CareerDTO> queryResult = executiveTraceMapper.queryCareerBarChartData(request);

        for (CareerDTO careerDTO : queryResult) {
            if (!xData.contains(careerDTO.getMonth())) {
                xData.add(careerDTO.getMonth());
            }
            //获取结果
            if (!legend.contains(careerDTO.getResult())) {
                legend.add(careerDTO.getResult());
            }
            //获取角色
            if (!legend.contains(careerDTO.getRole())) {
                legend.add(careerDTO.getRole());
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
                    for (CareerDTO careerDTO : queryResult) {
                        if (name.equals(careerDTO.getRole()) && month.equals(careerDTO.getMonth())) {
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