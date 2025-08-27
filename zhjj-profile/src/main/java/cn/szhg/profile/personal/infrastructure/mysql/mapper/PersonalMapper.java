package cn.szhg.profile.personal.infrastructure.mysql.mapper;

import cn.szhg.profile.personal.vo.personal.*;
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
     * 个人事项申报不符情况
     */
    @Select("select accept_date, brief_summary, handling_summary from collection_underreporting where involver_code = #{code}")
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

}