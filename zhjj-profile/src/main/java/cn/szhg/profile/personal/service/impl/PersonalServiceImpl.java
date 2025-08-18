package cn.szhg.profile.personal.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.profile.personal.domain.enums.RelationTypeEnums;
import cn.szhg.profile.personal.infrastructure.mysql.mapper.PersonalMapper;
import cn.szhg.profile.personal.service.PersonalService;
import cn.szhg.profile.personal.vo.*;
import lombok.RequiredArgsConstructor;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import static cn.szhg.profile.personal.domain.constant.PersonalConstant.*;

/**
 * 数字画像-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class PersonalServiceImpl implements PersonalService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final PersonalMapper personalMapper;

    private final Driver neo4jDriver;



    /**
     * 数字画像
     * 行政画像 + 入关时间
     *
     * @param code 关号
     */
    @Override
    public PersonBasicInfoVO getBasicInfo(String code) {
        return personalMapper.getBasicInfo(code);
    }

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     */
    //todo 图数据库，改直接从数据库获取
    @Override
    public RelationNumVO getRelationNum(String code) {
        // 关系数量数据
        RelationNumVO result = new RelationNumVO();
        //同学数量
        Future<Integer> classMate = executorService.submit(() -> getRelationNumByCode(code, RelationTypeEnums.CLASSMATE));
        //同事数量
        Future<Integer> colleague = executorService.submit(() -> getRelationNumByCode(code, RelationTypeEnums.COLLEAGUE));
        //亲属数量
        Future<Integer> relatives = executorService.submit(() -> getRelationNumByCode(code, RelationTypeEnums.RELATIVE));
        //同乡数量
        Future<Integer> townsMen = executorService.submit(() -> getRelationNumByCode(code, RelationTypeEnums.TOWNSMAN));
        //同期入职海关数量
        Future<Integer> sameManner = executorService.submit(() -> getRelationNumByCode(code, RelationTypeEnums.SAME_MANNER));
        try {
            result.setClassMate(classMate.get());
            result.setColleague(colleague.get());
            result.setRelatives(relatives.get());
            result.setTownsMen(townsMen.get());
            result.setSameManner(sameManner.get());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    /**
     * 获取某关员的某关系数量
     *
     * @param code         关员关号
     * @param relationName 关员关系
     * @return Integer 某关系数量
     */
    protected Integer getRelationNumByCode(String code, RelationTypeEnums relationName) {
        //开启session
        Session session = neo4jDriver.session();
        String cql = String.format(RELATION_COUNT_QUERY_TEMPLATE, relationName.getRelation(), code,  code);
        Result result = session.run(cql);
        //关闭session
        session.close();
        return ObjectUtil.isNull(result) ? 0 : result.list().size();
    }

    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     */
    @Override
    public List<WorkUpdateVO> getWorkUpdateInfo(String code) {
        return personalMapper.getWorkUpdateInfo(code);
    }


    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     */
    @Override
    public List<AssessmentVO> getAssessment(String code) {
        return personalMapper.getAssessment(code);
    }

    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    @Override
    public IntegrityNumVO getIntegrity(String code) {
        // 信访举报数据
        Future<Integer> petition = executorService.submit(() -> personalMapper.countPetition(code));
        // todo 查询xf_problem表，位于zhjj_oa数据库 返回(问题线索数据、党纪处分数据、政务处分数据)三者的个数
        // 问题线索数据、党纪处分数据、政务处分数据
//        Future<Integrity> allDisciplines = executorService.submit(() -> xfProblemFacadeService.countAllDisciplines(code).getData());
//        // 问责情况数据
        Future<Integer> askDuty = executorService.submit(() -> personalMapper.countAskDuty(code));
        IntegrityNumVO integrityVO = new IntegrityNumVO();
        try{
//            Integrity integrity = allDisciplines.get();
//            integrityVO.setClue(integrity.getClue());
//            integrityVO.setParty(integrity.getParty());
//            integrityVO.setPolitics(integrity.getPolitics());
            integrityVO.setPetition(petition.get());
            integrityVO.setAskDuty(askDuty.get());
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        return integrityVO;
    }
//
//    /**
//     * 数字画像-问题线索摘要
//     *
//     * @param code 关号
//     */
//    @Override
//    public List<ProblemMainData> getProblemMainData(String code) {
//        return xfProblemFacadeService.getProblemMainData(code).getDatas();
//    }

//    /**
//     * 数字画像-党廉意见回复情况
//     *
//     * @param code 关号
//     */
//    @Override
//    public List<BusDfljTable> getReply(String code) {
//        return dfljTableFacadeService.getReply(code, STATUS_FINISH).getDatas();
//    }

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     */
    @Override
    public List<IntegrityInfoVO> getIntegrityInfo(String code) {
        return personalMapper.getIntegrityInfo(code);
    }

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     */
    @Override
    public List<RewardInfoVO> getRewardInfo(String code) {
        return personalMapper.getRewardInfo(code);
    }


}
