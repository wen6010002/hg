package cn.szhg.profile.domain.service.executiveTrace.impl;

import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.request.executiveTrace.TraceRequest;
import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.politicalPortrait.CareerService;
import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.profile.infrastructure.async.AsyncTemplate;
import cn.szhg.profile.infrastructure.async.AsyncTemplate.AsyncTaskBuilder;
import cn.szhg.profile.infrastructure.mysql.mapper.ExecutiveTraceMapper;
import cn.szhg.profile.vo.executiveTrace.PunishSituationVO;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

    private final CareerService careerService;

    private final XfProblemFacadeService xfProblemFacadeService;

    private final FourFormService fourFormService;

    private final AsyncTemplate asyncTemplate;

    @Override
    public PunishSituationVO getPunishStatus(String code) {
        // 定义异步任务列表
        List<AsyncTemplate.AsyncTask<Object>> tasks = List.of(
                AsyncTaskBuilder.task(() -> xfProblemFacadeService.countAllDisciplines(code).getData(), new Integrity()),
                AsyncTaskBuilder.task(() -> fourFormService.firstFormInfo(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormService.secondFormInfo(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormService.thirdFormInfo(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormService.fourthFormInfo(code).size(), 0)
        );
        // 执行所有异步任务
        List<Object> results = asyncTemplate.executeAllAsync(tasks, executorService);

        // 提取结果
        Integrity data = (Integrity) results.get(0);
        Integer f1 = (Integer) results.get(1);
        Integer f2 = (Integer) results.get(2);
        Integer f3 = (Integer) results.get(3);
        Integer f4 = (Integer) results.get(4);

        // 构建返回对象
        return new PunishSituationVO()
                .setParty(data.getParty())
                .setPolitics(data.getPolitics())
                .setOrgHandle(data.getClue())
                .setFourForm(f1 + f2 + f3 + f4);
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
        CareerRequest careerRequest = new CareerRequest()
                .setBeginTime(request.getBeginTime())
                .setEndTime(request.getEndTime())
                .setGroupBy(request.getQueryType())
                .setCode(request.getCode())
                .setCustom(request.getCustom())
                .setCareer(request.getCareer());
        return careerService.getTraceBarChartOption(careerRequest);
    }
}
