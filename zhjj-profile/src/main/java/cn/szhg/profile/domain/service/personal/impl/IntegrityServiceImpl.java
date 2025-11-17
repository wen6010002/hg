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
 * 数字画像-执纪监察情况服务实现类
 * 提供个人廉政信息统计、问题线索查询、处分记录查询等功能
 * 使用异步并发方式提升查询性能
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class IntegrityServiceImpl implements IntegrityService {

    /**
     * 异步执行线程池，用于并发查询各类廉政数据
     */
    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final XfProblemFacadeService xfProblemFacadeService;

    private final IntegrityMapper integrityMapper;

    /**
     * 获取个人廉政情况统计数据
     * 通过异步并发方式同时查询多种类型的处分和问责数据，提升查询性能
     *
     * @param code 人员编码
     * @return 廉政统计数据，包含线索、党纪、政务处分、信访和问责数量
     */
    @Override
    public IntegrityNumVO getIntegrity(String code) {
        // 异步获取政务处分数据
        CompletableFuture<Integer> titleCount = CompletableFuture.supplyAsync(() -> this.getTitleInfo(code).size(), executorService);
        // 异步获取问题线索数据
        CompletableFuture<Integer> clueCount = CompletableFuture.supplyAsync(() -> this.getClueInfo(code).size(), executorService);
        // 异步获取党纪处分数据
        CompletableFuture<Integer> party = CompletableFuture.supplyAsync(() -> this.listParty(code).size(), executorService);
        // 异步获取信访举报数量
        CompletableFuture<Integer> petitionCount = CompletableFuture.supplyAsync(() -> integrityMapper.countPetition(code), executorService);
        // 异步获取问责数量
        CompletableFuture<Integer> askDutyCount = CompletableFuture.supplyAsync(() -> integrityMapper.countAskDuty(code), executorService);

        // 合并所有异步任务，等待全部完成
        CompletableFuture.allOf(titleCount, clueCount, party, petitionCount, askDutyCount).join();

        // 构建统计结果对象
        return new IntegrityNumVO()
                .setClue(clueCount.getNow(0))
                .setParty(party.getNow(0))
                .setPolitics(titleCount.getNow(0))
                .setPetition(petitionCount.getNow(0))
                .setAskDuty(askDutyCount.getNow(0));
    }

    /**
     * 获取个人信访举报信息列表
     *
     * @param code 人员编码
     * @return 信访举报信息列表
     */
    @Override
    public List<PetitionInfoVO> getPetitionInfo(String code) {
        return integrityMapper.getPetitionInfo(code);
    }

    /**
     * 获取个人问题线索信息列表
     * 从信访问题系统中查询并转换为线索信息VO
     *
     * @param code 人员编码
     * @return 问题线索信息列表
     */
    @Override
    public List<ClueInfoVO> getClueInfo(String code) {
        return xfProblemFacadeService.getList(code).getDatas()
                .stream()
                .map(this::convertToClueInfoVO)
                .collect(Collectors.toList());
    }

    /**
     * 将信访问题信息转换为线索信息VO
     *
     * @param problem 信访问题信息
     * @return 线索信息VO
     */
    private ClueInfoVO convertToClueInfoVO(XfProblemInfo problem) {
        return new ClueInfoVO()
                .setDate(problem.getHandTime())
                .setOrigin(problem.getProblemType())
                .setMainProblem(problem.getProblemDesc())
                .setHandleDate(problem.getHandTime())
                .setHandleTypeL1(problem.getHandType());
    }

    /**
     * 获取党纪处分信息列表
     * 从问题数据中筛选出党纪处分相关记录
     *
     * @param code 人员编码
     * @return 党纪处分信息列表
     */
    @Override
    public List<PunishVO> listParty(String code) {
        List<XfProblemInfo> data = xfProblemFacadeService.getList(code).getDatas();
        // 使用党纪处分关键词过滤
        List<String> keywords = PersonalConstant.LIST_PARTY_LIST;
        return getXfProblem(data, keywords);
    }

    /**
     * 获取政务处分信息列表
     * 从问题数据中筛选出政务处分相关记录
     *
     * @param code 人员编码
     * @return 政务处分信息列表
     */
    @Override
    public List<PunishVO> getTitleInfo(String code) {
        List<XfProblemInfo> data = xfProblemFacadeService.getList(code).getDatas();
        // 使用政务处分关键词过滤
        List<String> keywords = PersonalConstant.TATLE_INFO_LIST;
        return getXfProblem(data, keywords);
    }

    /**
     * 获取问责信息列表
     *
     * @param code 人员编码
     * @return 问责信息列表
     */
    @Override
    public List<AskDutyInfoVO> getAskDutyInfo(String code) {
        return integrityMapper.getAskDutyInfo(code);
    }

    /**
     * 根据关键词过滤信访问题数据并转换为处分信息VO
     * 用于筛选特定类型的处分记录（如党纪处分、政务处分等）
     *
     * @param data 信访问题数据列表
     * @param keywords 过滤关键词列表，用于匹配处理类型
     * @return 处分信息VO列表
     */
    private List<PunishVO> getXfProblem(List<XfProblemInfo> data, List<String> keywords) {
        return data.stream()
                // 过滤：处理类型不为空且包含指定关键词
                .filter(item -> item.getHandType() != null &&
                        keywords.stream()
                                .anyMatch(keyword -> item.getHandType().contains(keyword)))
                // 转换为PunishVO对象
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
