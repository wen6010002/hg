package cn.szhg.profile.domain.service.personal.impl;

import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;
import cn.szhg.profile.domain.service.personal.IntegrityService;
import cn.szhg.profile.infrastructure.async.AsyncTemplate;
import cn.szhg.profile.infrastructure.mysql.mapper.IntegrityMapper;
import cn.szhg.profile.vo.personal.integrity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * 数字画像-执纪监察情况-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class IntegrityServiceImpl implements IntegrityService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final XfProblemFacadeService xfProblemFacadeService;

    private final IntegrityMapper integrityMapper;

    private final AsyncTemplate asyncTemplate;

    @Override
    public IntegrityNumVO getIntegrity(String code) {
        // 定义异步任务列表
        List<AsyncTemplate.AsyncTask<Object>> tasks = List.of(
                AsyncTemplate.AsyncTaskBuilder.task(() -> this.getTitleInfo(code).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> this.getClueInfo(code).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> this.listParty(code).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> integrityMapper.countPetition(code), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> integrityMapper.countAskDuty(code), 0)
        );

        // 执行所有异步任务
        List<Object> results = asyncTemplate.executeAllAsync(tasks, executorService);

        // 提取结果
        Integer titleCount = (Integer) results.get(0);
        Integer clueCount = (Integer) results.get(1);
        Integer party = (Integer) results.get(2);
        Integer petitionCount = (Integer) results.get(3);
        Integer askDutyCount = (Integer) results.get(4);
        return new IntegrityNumVO()
                .setClue(clueCount)
                .setParty(party)
                .setPolitics(titleCount)
                .setPetition(petitionCount)
                .setAskDuty(askDutyCount);
    }

    @Override
    public List<PetitionInfoVO> getPetitionInfo(String code) {
        return integrityMapper.getPetitionInfo(code);
    }

    @Override
    public List<ClueInfoVO> getClueInfo(String code) {
        return xfProblemFacadeService.getList(code).getDatas()
                .stream()
                .map(this::convertToClueInfoVO)
                .collect(Collectors.toList());
    }

    private ClueInfoVO convertToClueInfoVO(XfProblemInfo problem) {
        return new ClueInfoVO()
                .setDate(problem.getHandTime())
                .setOrigin(problem.getProblemType())
                .setMainProblem(problem.getProblemDesc())
                .setHandleDate(problem.getHandTime())
                .setHandleTypeL1(problem.getHandType());
    }

    @Override
    public List<PunishVO> listParty(String code) {
        List<XfProblemInfo> data = xfProblemFacadeService.getList(code).getDatas();
        // 定义关键词列表
        List<String> keywords = PersonalConstant.LIST_PARTY_LIST;
        return getXfProblem(data, keywords);
    }

    @Override
    public List<PunishVO> getTitleInfo(String code) {
        List<XfProblemInfo> data = xfProblemFacadeService.getList(code).getDatas();
        // 定义关键词列表
        List<String> keywords = PersonalConstant.TATLE_INFO_LIST;
        return getXfProblem(data, keywords);
    }

    @Override
    public List<AskDutyInfoVO> getAskDutyInfo(String code) {
        return integrityMapper.getAskDutyInfo(code);
    }


    private List<PunishVO> getXfProblem(List<XfProblemInfo> data, List<String> keywords) {
        return data.stream()
                .filter(item -> item.getHandType() != null &&
                        keywords.stream()
                                .anyMatch(keyword -> item.getHandType().contains(keyword)))
                .map(item -> new PunishVO()
                        .setType(item.getProblemType())
                        .setHandleTime(item.getHandTime())
                        .setProblemDesc(item.getProblemDesc())
                        .setHandleType(item.getHandType())
                        .setResult(item.getResult())
                        .setHandleDetail(item.getHandDetail()))
                .toList();
    }

}
