package cn.szhg.profile.trace.service;


import cn.szhg.profile.politicalPortrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalPortrait.domain.entity.career.EchartOption;
import cn.szhg.profile.trace.vo.PunishSituationVO;
import cn.szhg.profile.trace.vo.ResumeVO;

import java.util.List;

/**
 * 行权痕迹-服务接口
 *
 * @author jinwuang
 */
public interface TraceService {

    /**
     * 行权痕迹-惩戒情况
     *
     * @param code 关号
     */
    PunishSituationVO getPunishStatus(String code);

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
    List<String> getPortDict(String code);


    /**
     * 根据结果获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    EchartOption<?> queryCareerBarChartDataGroupByResult(CareerRequestDTO request);

    /**
     * 根据角色获取行权痕迹柱状图数据
     *
     * @param request   请求参数
     * @return 柱状图数据
     */
    EchartOption<?> queryCareerBarChartDataGroupByRole(CareerRequestDTO request);


}
