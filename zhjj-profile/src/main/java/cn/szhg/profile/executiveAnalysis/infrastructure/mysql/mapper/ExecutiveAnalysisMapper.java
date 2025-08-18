package cn.szhg.profile.executiveAnalysis.infrastructure.mysql.mapper;

import cn.szhg.profile.executiveAnalysis.domain.entity.Career;
import cn.szhg.profile.executiveAnalysis.domain.entity.Resume;
import cn.szhg.profile.executiveAnalysis.domain.entity.TraceRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ExecutiveAnalysisMapper {

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    List<Resume> getResume(String code);

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     */
    @Select("select distinct CUSTOMS_CODE from career where PERSON_CODE = #{code}")
    List<String> getPortDict(String code);

    /**
     * 获取行权痕迹柱状图数据
     * 根据结果or角色
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    List<Career> queryCareerBarChartData(@Param("request") TraceRequest request);
}
