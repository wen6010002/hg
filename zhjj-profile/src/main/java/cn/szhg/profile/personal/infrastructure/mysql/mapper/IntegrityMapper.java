package cn.szhg.profile.personal.infrastructure.mysql.mapper;

import cn.szhg.profile.personal.vo.integrity.AskDutyInfoVO;
import cn.szhg.profile.personal.vo.integrity.PetitionInfoVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 数字画像-执纪监察情况-Mapper接口
 * 数据访问
 *
 * @author jinwuang
 */
@Mapper
public interface IntegrityMapper {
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
     * 信访举报详情
     */
    @Select("select date, origin, job, work_unit, main_problem from petition where code = #{code}")
    List<PetitionInfoVO> getPetitionInfo(String code);

    /**
     * 问责情况详情
     */
    List<AskDutyInfoVO> getAskDutyInfo(String code);
}
