package cn.szhg.profile.trace.infrastructure.mysql.mapper;

import cn.szhg.profile.trace.vo.ResumeVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TraceMapper {

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    List<ResumeVO> getResume(String code);

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     */
    @Select("select distinct CUSTOMS_CODE from traceCareerEntity where PERSON_CODE = #{code}")
    List<String> getPortDict(String code);
}
