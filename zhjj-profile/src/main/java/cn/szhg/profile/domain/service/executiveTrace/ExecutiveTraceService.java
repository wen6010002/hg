package cn.szhg.profile.domain.service.executiveTrace;


import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.profile.domain.entity.EchartOption;
import cn.szhg.profile.vo.executiveTrace.PunishSituationVO;
import cn.szhg.profile.vo.executiveTrace.ResumeVO;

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
     * @return 惩戒情况详情，包含党纪、政纪、组织处理等信息
     */
    PunishSituationVO getPunishStatus(String code);

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     * @return 履历信息列表，包含职务变动、工作经历等
     */
    List<ResumeVO> getResume(String code);


    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     * @return 口岸名称列表
     */
    List<String> getPortDict(String code);


    /**
     * 获取行权痕迹柱状图数据
     * 用于行权痕迹模块的可视化展示，支持按月份统计不同角色的作业量
     *
     * @param request 查询条件，包含时间范围、角色类型等过滤条件
     * @return 柱状图数据对象，包含图例、X轴数据和系列数据
     */
    EchartOption<Integer> queryBarChartData(TraceRequest request);

    /**
     * 行权痕迹-疑似线索分析
     *
     * @param request 请求参数
     * @return 疑似线索数据
     */
    List<AllClueInfo> pageQueryClue(TraceRequest request);

    /**
     * 根据模型编码获取线索数据
     *
     * @param clueId    线索ID
     * @param modelCode 模型编码
     * @return 线索数据
     */
    Object getAllClueByModelCode(String clueId, String modelCode);
}
