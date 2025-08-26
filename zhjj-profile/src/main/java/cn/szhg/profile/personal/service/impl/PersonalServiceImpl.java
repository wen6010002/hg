package cn.szhg.profile.personal.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.personal.domain.constant.PersonalConstant;
import cn.szhg.profile.personal.domain.enums.RelationTypeEnums;
import cn.szhg.profile.personal.infrastructure.mysql.mapper.PersonalMapper;
import cn.szhg.profile.personal.service.PersonalService;
import cn.szhg.profile.personal.vo.*;
import lombok.RequiredArgsConstructor;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * 数字画像-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class PersonalServiceImpl implements PersonalService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final XfProblemFacadeService xfProblemFacadeService;

    private final DfljTableFacadeService dfljTableFacadeService;

    private final PersonalMapper personalMapper;

    private final Driver neo4jDriver;

    @Override
    public PersonBasicInfoVO getBasicInfo(String code) {
        return personalMapper.getBasicInfo(code);
    }

    @Override
    public RelationNumVO getRelationNum(String code) {
        Map<RelationTypeEnums, Integer> resultMap = Arrays.stream(RelationTypeEnums.values())
                .collect(Collectors.toMap(
                        type -> type,
                        type -> CompletableFuture
                                .supplyAsync(() -> getRelationNumByCode(code, type), executorService)
                                .exceptionally(ex -> 0)
                                .getNow(0)
                ));
        // 关系数量数据
        RelationNumVO result = new RelationNumVO();
        result.setClassMate(resultMap.get(RelationTypeEnums.CLASSMATE));
        result.setColleague(resultMap.get(RelationTypeEnums.COLLEAGUE));
        result.setRelatives(resultMap.get(RelationTypeEnums.RELATIVE));
        result.setFellowTownsmen(resultMap.get(RelationTypeEnums.FELLOWTOWNSMAN));
        result.setSameManner(resultMap.get(RelationTypeEnums.SAME_MANNER));
        return result;
    }

    protected Integer getRelationNumByCode(String code, RelationTypeEnums relationName) {
        //开启session
        Session session = neo4jDriver.session();
        String cql = String.format(PersonalConstant.RELATION_COUNT_QUERY_TEMPLATE, relationName.getRelation(), code,  code);
        Result result = session.run(cql);
        //关闭session
        session.close();
        return ObjectUtil.isNull(result) ? 0 : result.list().size();
    }

    @Override
    public List<WorkUpdateVO> getWorkUpdateInfo(String code) {
        return personalMapper.getWorkUpdateInfo(code);
    }

    @Override
    public List<AssessmentVO> getAssessment(String code) {
        return personalMapper.getAssessment(code);
    }

    @Override
    public IntegrityNumVO getIntegrity(String code) {
        // 信访举报数据
        CompletableFuture<Integer> petitionFuture = CompletableFuture
                .supplyAsync(() -> personalMapper.countPetition(code), executorService)
                .exceptionally(ex -> 0);
        // 问题线索数据、党纪处分数据、政务处分数据
        CompletableFuture<Integrity> allDisciplinesFuture = CompletableFuture
                .supplyAsync(() -> xfProblemFacadeService.countAllDisciplines(code).getData(), executorService)
                .exceptionally(ex -> new Integrity());
        // 问责情况数据
        CompletableFuture<Integer> askDutyFuture = CompletableFuture
                .supplyAsync(() -> personalMapper.countAskDuty(code), executorService)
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
    public List<ProblemMainDataVO> getProblemMainData(String code) {
        List<XfProblemInfo> list = xfProblemFacadeService.getList(code).getDatas();
        List<ProblemMainDataVO> ans = new ArrayList<>();
        for (XfProblemInfo problem : list) {
            ProblemMainDataVO problemMainData = new ProblemMainDataVO();
            if(StrUtil.isNotBlank(problem.getHandTime())){
                problemMainData.setProblemDate(DateUtil.format(DateUtil.parse(problem.getHandTime()), "yyyy-MM-dd"));
            }
            else if(StrUtil.isNotBlank(problem.getCreateDate())){
                problemMainData.setProblemDate(DateUtil.format(DateUtil.parse(problem.getCreateDate()), "yyyy-MM-dd"));
            }
            problemMainData.setProblemType(problem.getProblemType());
            problemMainData.setProblemDetail(problem.getProblemDesc());
            ans.add(problemMainData);
        }
        return ans;
    }

    @Override
    public List<BusDfljTable> getDflzData(String code) {
        return dfljTableFacadeService.getDataByCodeAndStatus(code, PersonalConstant.STATUS_FINISH).getDatas();
    }
    @Override
    public List<IntegrityInfoVO> getIntegrityInfo(String code) {
        return personalMapper.getIntegrityInfo(code);
    }

    @Override
    public List<RewardInfoVO> getRewardInfo(String code) {
        return personalMapper.getRewardInfo(code);
    }

    @Override
    public List<PetitionInfoVO> getPetitionInfo(String code) {
        return personalMapper.getPetitionInfo(code);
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

    @Override
    public List<AskDutyInfoVO> getAskDutyInfo(String code) {
        return personalMapper.getAskDutyInfo(code);
    }

    @Override
    public Object organizationalOpinions(String code) {
        return null;
    }

    @Override
    public List<ThreeReportVO> getThreeReport(String code) {
        //todo 没有实表
        ThreeReportVO threeReportVO = new ThreeReportVO();
        List<ThreeReportVO> threeReportVOList = new ArrayList<>();
        threeReportVOList.add(threeReportVO);
        return threeReportVOList;
    }

    @Override
    public List<UnderreportingVO> personNotMatch(String code) {
        return personalMapper.personNotMatch(code);
    }

    @Override
    public EmployeeInfoVO getPersonalInfo(String code) {
        return personalMapper.getPersonalInfo(code);
    }

    @Override
    public List<ResumeVO> getResume(String code) {
        return personalMapper.getResume(code);
    }

    @Override
    public List<FamilyMemberInfoVO> getFamilyMember(String code) {
        return personalMapper.getFamilyMember(code);
    }

    @Override
    public List<EducationRecordVO> getEducation(String code) {
        return personalMapper.getEducation(code);
    }

    @Override
    public ScoreVO getScore(String code) {
        //todo 没有实表
        return new ScoreVO(0, 0, 0, 0, 0, 0);
    }
}
