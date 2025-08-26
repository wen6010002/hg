package cn.szhg.profile.executiveTrace.service;


import cn.szhg.profile.executiveTrace.domain.entity.EchartOption;
import cn.szhg.profile.executiveTrace.domain.entity.PunishSituation;
import cn.szhg.profile.executiveTrace.domain.entity.Resume;
import cn.szhg.profile.executiveTrace.domain.entity.TraceRequest;
import java.util.List;

/**
 * 行权痕迹-服务接口
 *
 * @author jinwuang
 */
public interface ExecutiveTraceService {

    /**
     * 行权痕迹-惩戒情况
     *
     * @param code 关号
     */
    PunishSituation getPunishStatus(String code);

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
    List<String> getPortDict(String code);


    /**
     * 获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    EchartOption<Integer> queryBarChartData(TraceRequest request);
}
