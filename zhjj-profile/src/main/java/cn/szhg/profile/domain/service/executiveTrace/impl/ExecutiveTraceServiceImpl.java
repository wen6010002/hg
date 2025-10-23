package cn.szhg.profile.domain.service.executiveTrace.impl;

import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.enums.politicalPortrait.FourFormEnum;
import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.domain.service.executiveTrace.ExecutiveTraceService;
import cn.szhg.profile.domain.service.personal.IntegrityService;
import cn.szhg.profile.domain.service.politicalPortrait.CareerService;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategyFactory;
import cn.szhg.profile.infrastructure.mysql.mapper.ExecutiveTraceMapper;
import cn.szhg.profile.infrastructure.mysql.mapper.PoliticalPortraitMapper;
import cn.szhg.profile.vo.executiveTrace.PunishSituationVO;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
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

    private final PoliticalPortraitMapper politicalPortraitMapper;

    private final AllClueFacadeService allClueFacadeService;

    private final ClueModelStrategyFactory clueModelStrategyFactory;

    @Override
    public PunishSituationVO getPunishStatus(String code) {
        // 异步获取党纪处分
        CompletableFuture<Integer> titleCount = CompletableFuture.supplyAsync(() -> integrityService.getTitleInfo(code).size(), executorService);
        // 异步获取组织处分数据
        CompletableFuture<Integer> clueCount = CompletableFuture.supplyAsync(() -> integrityService.getClueInfo(code).size(), executorService);
        // 异步获取政务处分数据
        CompletableFuture<Integer> party = CompletableFuture.supplyAsync(() -> integrityService.listParty(code).size(), executorService);
        // 异步获取四种形态数据
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(null, code, FourFormEnum.FIRST.getCode()).size(), executorService);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(null, code, FourFormEnum.SECOND.getCode()).size(), executorService);
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(null, code, FourFormEnum.THIRD.getCode()).size(), executorService);
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(null, code, FourFormEnum.FOURTH.getCode()).size(), executorService);
        // 合并所有异步任务结果
        CompletableFuture.allOf(titleCount, clueCount, party, f1, f2, f3, f4).join();
        // 构建返回对象
        return new PunishSituationVO()
                .setParty(party.getNow(0))
                .setPolitics(titleCount.getNow(0))
                .setOrgHandle(clueCount.getNow(0))
                .setFourForm(f1.getNow(0) + f2.getNow(0) +
                        f3.getNow(0) + f4.getNow(0));
    }

    @Override
    public List<ResumeVO> getResume(String code) {
        List<ResumeVO> resume = executiveTraceMapper.getResume(code);
        for(int i = resume.size() - 1; i >= 0; i--){
            if(i == 0) {
                resume.get(i).setEndDate("至今");
            } else {
                resume.get(i).setEndDate(resume.get(i-1).getStartDate());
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
        try {
            ClueModelType modelType = ClueModelType.fromCode(modelCode);
            if (modelType == null) {
                log.warn("不支持的模型编码: {}", modelCode);
                return null;
            }
            return clueModelStrategyFactory.getStrategy(modelType).processClueData(clueId, modelType);
        } catch (UnsupportedOperationException e) {
            log.warn("不支持的模型编码: {}", modelCode, e);
            return null;
        }
    }
}
