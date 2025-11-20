package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.domain.entity.executiveTrace.CareerEntity;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;
import cn.szhg.api.smartbrain.request.TraceRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 行权痕迹数据访问层
 *
 * @author jinwuang
 */
@Mapper
public interface ExecutiveTraceMapper {

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     * @return 个人履历列表
     */
    List<ResumeVO> getResume(String code);

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     * @return 口岸代码列表
     */
    @Select("select distinct CUSTOMS_CODE from career where PERSON_CODE like concat('%', #{code}, '%')")
    List<String> getPortDict(String code);

    /**
     * 获取行权痕迹柱状图数据
     * 根据结果or角色
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    List<CareerEntity> queryCareerBarChartData(@Param("request") TraceRequest request);
}
