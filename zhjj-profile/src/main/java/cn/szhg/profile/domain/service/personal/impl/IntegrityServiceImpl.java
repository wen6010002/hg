package cn.szhg.profile.domain.service.personal.impl;

import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;
import cn.szhg.profile.domain.service.personal.IntegrityService;
import cn.szhg.profile.infrastructure.mysql.mapper.IntegrityMapper;
import cn.szhg.profile.vo.personal.integrity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.CompletableFuture;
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

    @Override
    public IntegrityNumVO getIntegrity(String code) {
        // 异步获取党纪处分
        CompletableFuture<Integer> titleCount = CompletableFuture.supplyAsync(() -> this.getTitleInfo(code).size(), executorService);
        // 异步获取组织处分数据
        CompletableFuture<Integer> clueCount = CompletableFuture.supplyAsync(() -> this.getClueInfo(code).size(), executorService);
        // 异步获取政务处分数据
        CompletableFuture<Integer> party = CompletableFuture.supplyAsync(() -> this.listParty(code).size(), executorService);
        // 异步获取四种形态数据
        CompletableFuture<Integer> petitionCount = CompletableFuture.supplyAsync(() -> integrityMapper.countPetition(code), executorService);
        CompletableFuture<Integer> askDutyCount = CompletableFuture.supplyAsync(() -> integrityMapper.countAskDuty(code), executorService);
        // 合并所有异步任务结果
        CompletableFuture.allOf(titleCount, clueCount, party, petitionCount, askDutyCount).join();
        return new IntegrityNumVO()
                .setClue(clueCount.getNow(0))
                .setParty(party.getNow(0))
                .setPolitics(titleCount.getNow(0))
                .setPetition(petitionCount.getNow(0))
                .setAskDuty(askDutyCount.getNow(0));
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
