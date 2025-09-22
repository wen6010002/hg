package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.vo.politicalPortrait.career.AllCareerVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CareerVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 行权痕迹数据访问层接口
 * 提供行权痕迹相关数据的数据库查询操作
 *
 * @author jinwuang
 */
@Mapper
public interface CareerMapper {

    /**
     * 根据海关名称获取该海关下所有科室
     * 查询指定海关代码下的所有部门信息
     *
     * @param customCode 海关代码
     * @return 该海关下的所有科室信息列表
     */
    List<AllCareerVO> getDeptNameByCustomCode(@Param("customCode") String customCode);

    /**
     * 获取行权痕迹柱状图数据
     * 根据结果或角色维度统计行权痕迹数据，用于生成柱状图可视化展示
     *
     * @param request 查询条件请求参数，包含时间范围、统计维度等过滤条件
     * @return 行权痕迹柱状图数据列表
     */
    List<CareerVO> queryCareerBarChartData(@Param("request") CareerRequest request);

    /**
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     * 统计单位内人员的作业量趋势，用于展示工作负荷分布情况
     *
     * @param request 查询条件请求参数，包含单位编码、时间范围等过滤条件
     * @return 单位人员作业量趋势数据列表
     */
    List<CareerVO> getTraceUnitPersonBarChartOption(@Param("request") CareerRequest request);

    /**
     * 获取单位工作强度指标画像数据
     * 统计单位工作强度相关指标，用于生成工作强度画像分析
     *
     * @param request 查询条件请求参数，包含单位编码、统计维度等过滤条件
     * @return 单位工作强度指标数据列表
     */
    List<CareerVO> queryWorkIndexBarChartData(@Param("request") CareerRequest request);

}
