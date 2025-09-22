package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.domain.request.politicalPortrait.CareerRequest;
import cn.szhg.profile.vo.politicalPortrait.career.AllCareerVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CareerVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CareerMapper {

    /**
     * 根据海关名称获取该海关下所有科室
     *
     * @param customCode 关区名称
     */
    List<AllCareerVO> getDeptNameByCustomCode(@Param("customCode") String customCode);

    /**
     * 获取行权痕迹柱状图数据
     * 根据结果or角色
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    List<CareerVO> queryCareerBarChartData(@Param("request") CareerRequest request);

    /**
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    List<CareerVO> getTraceUnitPersonBarChartOption(@Param("request") CareerRequest request);

    /**
     * 获取单位工作强度指标画像数据
     *
     * @param request 请求参数
     */
    List<CareerVO> queryWorkIndexBarChartData(@Param("request") CareerRequest request);


}
