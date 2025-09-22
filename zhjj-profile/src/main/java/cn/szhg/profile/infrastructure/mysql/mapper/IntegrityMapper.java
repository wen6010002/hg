package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.vo.personal.integrity.AskDutyInfoVO;
import cn.szhg.profile.vo.personal.integrity.PetitionInfoVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 数字画像-执纪监察情况-Mapper接口
 * 提供个人廉政档案中执纪监察相关数据的数据库访问操作
 *
 * @author jinwuang
 */
@Mapper
public interface IntegrityMapper {
    /**
     * 统计指定关员的信访举报数量
     * 通过查询petition表中与指定关员编码匹配的记录数来获取统计结果
     *
     * @param code 关员编号
     * @return 信访举报记录数量
     */
    @Select("select count(*) from petition where code = #{code}")
    Integer countPetition(String code);

    /**
     * 统计指定关员的问责情况数量
     * 通过查询ask_duty表中与指定关员编码匹配的记录数来获取统计结果
     *
     * @param code 关员编号
     * @return 问责情况记录数量
     */
    @Select("select count(*) from ask_duty where code = #{code}")
    Integer countAskDuty(String code);

    /**
     * 获取指定关员的信访举报详情列表
     * 查询petition表中与指定关员编码匹配的所有记录，返回举报日期、来源、职务等详细信息
     *
     * @param code 关员编号
     * @return 信访举报详情列表
     */
    @Select("select date, origin, job, work_unit, main_problem from petition where code = #{code}")
    List<PetitionInfoVO> getPetitionInfo(String code);

    /**
     * 获取指定关员的问责情况详情列表
     * 查询ask_duty表中与指定关员编码匹配的所有记录，返回问责详情信息
     *
     * @param code 关员编号
     * @return 问责情况详情列表
     */
    List<AskDutyInfoVO> getAskDutyInfo(String code);
}
