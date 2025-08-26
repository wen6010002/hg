package cn.szhg.profile.personal.infrastructure.mysql.mapper;

import cn.szhg.profile.personal.vo.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 数字画像-Mapper接口
 * 数据访问
 *
 * @author jinwuang
 */
@Mapper
public interface PersonalMapper {

    /**
     * 数字画像-行政画像 + 入关时间
     *
     * @param code 关号
     */
    PersonBasicInfoVO getBasicInfo(@Param("code") String code);

    /**
     * 数字画像-职务变动信息
     *
     * @param code 关号
     */
    @Select("select work_date, update_type, unit from work_update where code = #{code} order by work_date desc limit 3")
    List<WorkUpdateVO> getWorkUpdateInfo(String code);

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     */
    @Select("select assess_date, assess_result from assessment where code = #{code} order by assess_date desc limit 5")
    List<AssessmentVO> getAssessment(String code);

    /**
     * 数字画像-信访举报数量
     *
     * @param code 关号
     */
    @Select("select count(*) from petition where code = #{code}")
    Integer countPetition(String code);

    /**
     * 数字画像-咨询任务数量
     *
     * @param code 关号
     */
    @Select("select count(*) from ask_duty where code = #{code}")
    Integer countAskDuty(String code);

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
    @Select("select date, origin, job, work_unit, main_problem from petition where code = #{code}")
    List<PetitionInfoVO> getPetitionInfo(String code);

    @Select("select accept_date, brief_summary, handling_summary from collection_underreporting where involver_code = #{code}")
    List<UnderreportingVO> personNotMatch(String code);


    EmployeeInfoVO getPersonalInfo(String code);
    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    List<ResumeVO> getResume(String code);

    List<FamilyMemberInfoVO> getFamilyMember(String code);

    List<EducationRecordVO> getEducation(String code);

    List<AskDutyInfoVO> getAskDutyInfo(String code);
}