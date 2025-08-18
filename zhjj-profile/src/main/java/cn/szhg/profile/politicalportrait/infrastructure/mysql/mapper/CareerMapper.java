package cn.szhg.profile.politicalportrait.infrastructure.mysql.mapper;

import cn.szhg.profile.politicalportrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalportrait.domain.entity.career.CareerEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CareerMapper {

    /**
     * 根据海关名称获取该海关下所有科室
     *
     * @param customName 关区名称
     */
    List<CareerEntity> getDeptNameByCustomName(@Param("customName") String customName);

    /**
     * 获取行权痕迹柱状图数据
     * 根据结果or角色
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    List<CareerEntity> queryCareerBarChartData(@Param("request") CareerRequestDTO request);

    /**
     * 获取单位人员作业量趋势行权痕迹柱状图数据
     *
     * @param request 请求参数
     */
    List<CareerEntity> getTraceUnitPersonBarChartOption(@Param("request") CareerRequestDTO request);

    /**
     * 获取单位工作强度指标画像数据
     *
     * @param request 请求参数
     */
    List<CareerEntity> queryWorkIndexBarChartData(@Param("request") CareerRequestDTO request);


}
