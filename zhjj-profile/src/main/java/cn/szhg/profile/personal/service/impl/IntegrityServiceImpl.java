package cn.szhg.profile.personal.service.impl;

import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.personal.constant.PersonalConstant;
import cn.szhg.profile.personal.infrastructure.mysql.mapper.IntegrityMapper;
import cn.szhg.profile.personal.service.IntegrityService;
import cn.szhg.profile.personal.vo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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
        // 信访举报数据
        CompletableFuture<Integer> petitionFuture = CompletableFuture
                .supplyAsync(() -> integrityMapper.countPetition(code), executorService)
                .exceptionally(ex -> 0);
        // 问题线索数据、党纪处分数据、政务处分数据
        CompletableFuture<Integrity> allDisciplinesFuture = CompletableFuture
                .supplyAsync(() -> xfProblemFacadeService.countAllDisciplines(code).getData(), executorService)
                .exceptionally(ex -> new Integrity());
        // 问责情况数据
        CompletableFuture<Integer> askDutyFuture = CompletableFuture
                .supplyAsync(() -> integrityMapper.countAskDuty(code), executorService)
                .exceptionally(ex -> 0);

        CompletableFuture.allOf(petitionFuture, allDisciplinesFuture, askDutyFuture).join();

        // 安全获取结果
        int petitionCount = petitionFuture.getNow(0);
        Integrity integrity = allDisciplinesFuture.getNow(new Integrity());
        int askDutyCount = askDutyFuture.getNow(0);
        IntegrityNumVO integrityVO = new IntegrityNumVO();
        integrityVO.setClue(integrity.getClue());
        integrityVO.setParty(integrity.getParty());
        integrityVO.setPolitics(integrity.getPolitics());
        integrityVO.setPetition(petitionCount);
        integrityVO.setAskDuty(askDutyCount);
        return integrityVO;
    }

    @Override
    public List<PetitionInfoVO> getPetitionInfo(String code) {
        return integrityMapper.getPetitionInfo(code);
    }

    @Override
    public List<ClueInfoVO> getClueInfo(String code) {
        List<XfProblemInfo> list = xfProblemFacadeService.getList(code).getDatas();
        List<ClueInfoVO> result = new ArrayList<>();
        for(XfProblemInfo problem : list){
            ClueInfoVO vo = new ClueInfoVO();
            vo.setData(problem.getHandTime());
            vo.setOrigin(problem.getProblemType());
            vo.setMainProblem(problem.getProblemDesc());
            vo.setHandleType(problem.getHandType());
            vo.setHandleDetail(problem.getHandDetail());
            vo.setResult(problem.getResult());
            vo.setHandleTime(problem.getHandTime());
            result.add(vo);
        }
        return result;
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


    private List<PunishVO> getXfProblem(List<XfProblemInfo> data, List<String> keywords){
        return data.stream()
                .filter(item -> item.getHandType() != null &&
                        keywords.stream()
                                .anyMatch(keyword -> item.getHandType().contains(keyword)))
                .map(item -> {
                    PunishVO vo = new PunishVO();
                    vo.setType(item.getProblemType());
                    vo.setHandleTime(item.getHandTime());
                    vo.setProblemDesc(item.getProblemDesc());
                    vo.setHandleType(item.getHandType());
                    vo.setResult(item.getResult());
                    vo.setHandleDetail(item.getHandDetail());
                    return vo;
                })
                .toList();
    }

}
