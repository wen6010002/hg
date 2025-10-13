package cn.szhg.profile.domain.service.personal;

import cn.szhg.api.neo4j.response.data.PersonBasicInfoVO;
import cn.szhg.profile.vo.personal.personal.*;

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
     * @return 个人基本信息对象，包含头像路径
     */
    PersonBasicInfoVO getBasicInfo(String code);

    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     * @return 职务变动列表
     */
    List<WorkUpdateVO> getWorkUpdateInfo(String code);

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     * @return 考核情况列表
     */
    List<AssessmentVO> getAssessment(String code);


    /**
     * 数字画像-问题线索摘要
     *
     * @param code 关号
     * @return 问题线索信息列表
     */
    List<ProblemMainDataVO> getProblemMainData(String code);

    /**
     * 数字画像-党廉意见回复情况
     *
     * @param code 关号
     * @return 党廉意见数据列表
     */
    List<BusDfljTableVO> getDflzData(String code);

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     * @return 诚信档案信息列表
     */
    List<IntegrityInfoVO> getIntegrityInfo(String code);

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     * @return 荣誉情况列表
     */
    List<RewardInfoVO> getRewardInfo(String code);

    /**
     * 数字画像-获取党组织和派驻纪检组评价意见
     *
     * @param code 关号
     * @return 组织意见列表
     */
    List<OrganizationalVO> organizationalOpinions(String code);

    /**
     * 个人事项申报不符情况
     *
     * @param code 关号
     * @return 不符情况列表
     */
    List<UnderreportingVO> personNotMatch(String code);

    /**
     * 个人信息
     *
     * @param code 关号
     * @return 个人详细信息
     */
    EmployeeInfoVO getPersonalInfo(String code);

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     * @return 个人履历列表
     */
    List<ResumeVO> getResume(String code);

    /**
     * 获取家庭情况
     *
     * @param code 关号
     * @return 家庭成员信息列表
     */
    List<FamilyMemberInfoVO> getFamilyMember(String code);

    /**
     * 学历情况
     *
     * @param code 关号
     * @return 学历信息列表
     */
    List<EducationRecordVO> getEducation(String code);

    /**
     * 数字画像-获取评分信息
     *
     * @param code 关号
     * @return 评分信息
     */
    ScoreVO getScore(String code);

    /**
     * 数字画像-获取GPT信息
     *
     * @param code 关号
     * @return GPT信息
     */
    String getAllGptInfo(String code);
}
