package cn.szhg.profile.personal.service;

import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.profile.personal.vo.personal.*;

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
     * 数字画像-获取党组织和派驻纪检组评价意见
     */
    List<OrganizationalVO> organizationalOpinions(String code);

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

    /**
     * 数字画像-获取评分信息
     */
    ScoreVO getScore(String code);
}
