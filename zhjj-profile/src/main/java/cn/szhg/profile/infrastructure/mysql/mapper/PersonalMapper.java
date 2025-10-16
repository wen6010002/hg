package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.api.neo4j.response.data.PersonBasicInfoVO;
import cn.szhg.profile.vo.personal.personal.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 数字画像-Mapper接口
 * 提供个人数字画像相关数据的数据库访问操作
 *
 * @author jinwuang
 */
@Mapper
public interface PersonalMapper {

    /**
     * 获取个人基本信息和入关时间
     * 查询人员基本信息表，返回包括姓名、性别、出生日期、入关时间等基础信息
     *
     * @param code 关员编号
     * @return 个人基本信息对象
     */
    PersonBasicInfoVO getBasicInfo(@Param("code") String code);

    /**
     * 获取职务变动信息列表
     * 查询工作变动表中最近3条记录，按时间倒序排列，包含工作日期、变动类型、工作单位等信息
     *
     * @param code 关员编号
     * @return 职务变动信息列表
     */
    @Select("select work_date, update_type, unit from work_update where code = #{code} order by work_date desc limit 3")
    List<WorkUpdateVO> getWorkUpdateInfo(String code);

    /**
     * 获取考核情况列表
     * 查询考核表中最近5条记录，按时间倒序排列，包含考核日期和考核结果
     *
     * @param code 关员编号
     * @return 考核情况列表
     */
    @Select("select assess_date, assess_result from assessment where code = #{code} order by assess_date desc limit 5")
    List<AssessmentVO> getAssessment(String code);

    /**
     * 获取诚信档案信息列表
     * 查询诚信信息表中与指定关员相关的所有记录，包含诚信相关的各类信息
     *
     * @param code 关员编号
     * @return 诚信档案信息列表
     */
    List<IntegrityInfoVO> getIntegrityInfo(String code);

    /**
     * 获取荣誉情况列表
     * 查询奖励信息表中与指定关员相关的所有记录，包含获得的各类荣誉信息
     *
     * @param code 关员编号
     * @return 荣誉情况列表
     */
    List<RewardInfoVO> getRewardInfo(String code);

    /**
     * 获取个人事项申报不符情况列表
     * 查询个人事项申报不符记录表，返回申报不符的受理日期、简要情况和处理情况
     *
     * @param code 关员编号
     * @return 个人事项申报不符情况列表
     */
    @Select("select accept_date, brief_summary, handling_summary from collection_underreporting where involver_code = #{code}")
    List<UnderreportingVO> personNotMatch(String code);

    /**
     * 获取员工详细个人信息
     * 查询员工信息表，返回包括个人详细信息在内的综合数据
     *
     * @param code 关员编号
     * @return 员工详细个人信息对象
     */
    EmployeeInfoVO getPersonalInfo(String code);

    /**
     * 获取个人履历信息列表
     * 查询简历表中与指定关员相关的所有记录，包含个人工作履历信息
     *
     * @param code 关员编号
     * @return 个人履历信息列表
     */
    List<ResumeVO> getResume(String code);

    /**
     * 获取家庭成员信息列表
     * 查询家庭成员表中与指定关员相关的所有记录，包含配偶、子女等家庭成员信息
     *
     * @param code 关员编号
     * @return 家庭成员信息列表
     */
    List<FamilyMemberInfoVO> getFamilyMember(String code);

    /**
     * 获取教育经历列表
     * 查询教育记录表中与指定关员相关的所有记录，包含学历、学位、毕业院校等教育信息
     *
     * @param code 关员编号
     * @return 教育经历列表
     */
    List<EducationRecordVO> getEducation(String code);
}
