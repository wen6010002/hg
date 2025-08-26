package cn.szhg.profile.personal.service;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.profile.personal.vo.*;

import java.util.List;

/**
 * 数字画像-服务接口
 *
 * @author jinwuang
 */
public interface PersonalService {

    /**
     * 数字画像
     * 行政画像 + 入关时间
     *
     * @param code 关号
     */
    PersonBasicInfoVO getBasicInfo(String code);

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     */
    RelationNum getRelationNum(String code);


    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     */
    List<WorkUpdateVO> getWorkUpdateInfo(String code);

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     */
    List<AssessmentVO> getAssessment(String code);

    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    IntegrityNumVO getIntegrity(String code);

    /**
     * 数字画像-问题线索摘要
     *
     * @param code 关号
     */
    List<ProblemMainDataVO> getProblemMainData(String code);

    /**
     * 数字画像-党廉意见回复情况
     *
     * @param code 关号
     */
    List<BusDfljTable> getDflzData(String code);

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     */
    List<IntegrityInfoVO> getIntegrityInfo(String code);

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     */
    List<RewardInfoVO> getRewardInfo(String code);

    /**
     * 信访举报详情
     */
    List<PetitionInfoVO> getPetitionInfo(String code);

    /**
     * 问题线索详情
     */
    List<ClueInfoVO> getClueInfo(String code);

    /**
     * 党纪处分详情
     */
    List<PunishVO> getTitleInfo(String code);


    /**
     * 党纪处分详情
     */
    List<PunishVO> listParty(String code);

    /**
     * 问责情况详情
     */
    List<AskDutyInfoVO> getAskDutyInfo(String code);

    Object organizationalOpinions(String code);

    /**
     * 三述报告
     */
    List<ThreeReportVO> getThreeReport(String code);


    /**
     * 个人事项申报不符情况
     */
    List<UnderreportingVO> personNotMatch(String code);

    /**
     * 个人信息
     */
    EmployeeInfoVO getPersonalInfo(String code);

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    List<ResumeVO> getResume(String code);

    /**
     * 获取家庭情况
     */
    List<FamilyMemberInfoVO> getFamilyMember(String code);

    /**
     * 学历情况
     */
    List<EducationRecordVO> getEducation(String code);

    ScoreVO getScore(String code);
}
