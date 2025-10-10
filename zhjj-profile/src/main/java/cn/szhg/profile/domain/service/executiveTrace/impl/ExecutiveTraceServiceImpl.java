package cn.szhg.profile.domain.service.executiveTrace.impl;

import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.AllCluesOverviewVo;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.enums.executiveTrace.ModelCodeHandlerEnums;
import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.personal.IntegrityService;
import cn.szhg.profile.domain.service.politicalPortrait.CareerService;
import cn.szhg.profile.infrastructure.async.AsyncTemplate;
import cn.szhg.profile.infrastructure.async.AsyncTemplate.AsyncTaskBuilder;
import cn.szhg.profile.infrastructure.mysql.mapper.ExecutiveTraceMapper;
import cn.szhg.profile.infrastructure.mysql.mapper.FourFormMapper;
import cn.szhg.profile.vo.executiveTrace.PunishSituationVO;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
@Service
public class ExecutiveTraceServiceImpl implements ExecutiveTraceService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final ExecutiveTraceMapper executiveTraceMapper;

    private final CareerService careerService;

    private final IntegrityService integrityService;

    private final FourFormMapper fourFormMapper;

    private final AsyncTemplate asyncTemplate;

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public PunishSituationVO getPunishStatus(String code) {
        // 定义异步任务列表
        List<AsyncTemplate.AsyncTask<Object>> tasks = List.of(
                AsyncTemplate.AsyncTaskBuilder.task(() -> integrityService.getTitleInfo(code).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> integrityService.getClueInfo(code).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> integrityService.listParty(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormMapper.firstFormInfoByCode(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormMapper.secondFormInfoByCode(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormMapper.thirdFormInfoByCode(code).size(), 0),
                AsyncTaskBuilder.task(() -> fourFormMapper.fourthFormInfoByCode(code).size(), 0)
        );
        // 执行所有异步任务
        List<Object> results = asyncTemplate.executeAllAsync(tasks, executorService);

        // 提取结果
        Integer titleCount = (Integer) results.get(0);
        Integer clueCount = (Integer) results.get(1);
        Integer party = (Integer) results.get(2);
        Integer f1 = (Integer) results.get(3);
        Integer f2 = (Integer) results.get(4);
        Integer f3 = (Integer) results.get(5);
        Integer f4 = (Integer) results.get(6);

        // 构建返回对象
        return new PunishSituationVO()
                .setParty(party)
                .setPolitics(titleCount)
                .setOrgHandle(clueCount)
                .setFourForm(f1 + f2 + f3 + f4);
    }

    @Override
    public List<ResumeVO> getResume(String code) {
        List<ResumeVO> resume = executiveTraceMapper.getResume(code);
        for(int i = 0; i < resume.size(); i++){
            if(i == resume.size() - 1) {
                resume.get(i).setEndDate("至今");
            } else {
                resume.get(i).setEndDate(resume.get(i+1).getStartDate());
            }
        }
        return resume;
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

    @Override
    public List<AllClueInfo> pageQueryClue(TraceRequest request) {
        return allClueFacadeService.getCustomClueList(request).getDatas();
    }

    @Override
    public Object getAllClueByModelCode(String clueId, String modelCode) {
        AllCluesOverviewVo allCluesOverviewVo = allClueFacadeService.getAllClueByModelCode(clueId, modelCode).getData();
        if (allCluesOverviewVo == null) {
            log.info("查询数据为空！");
            return new AllCluesOverviewVo();
        }
        ModelCodeHandlerEnums handler = ModelCodeHandlerEnums.getHandler(modelCode);
        if (handler != null) {
            return handler.handle(allCluesOverviewVo);
        }
        throw new IllegalArgumentException("不支持的 modelCode: " + modelCode);
    }

}
