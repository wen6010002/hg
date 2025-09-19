package cn.szhg.api.oa.service;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * 监督模块门面接口
 */
public interface SuperviseFacadeService {

    /**
     * 列表查询政治监督（落实重大决策部署监督）
     */
    MultiResponse<ProjectEstablishVO> listGreatDecision(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 列表查询专项监督立项
     */
    MultiResponse<ProjectEstablishVO> listPatrol(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-监督报告的数量
     */
    SingleResponse<Integer> getGreatDecisionReportNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-发现问题的数量
     */
    SingleResponse<Integer> getGreatDecisionIssueNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取专项监督立项-监督报告的数量
     */
    SingleResponse<Integer> getPatrolReportNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取专项监督立项-发现问题的数量
     */
    SingleResponse<Integer> getPatrolReportIssueNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 根据文件立项获取日常监督-监督报告的数量
     */
    SingleResponse<Integer> getRcjdLogsMessageReportNumByFileType(String fileType, String groupName, String unitName, TimeCondition timeCondition);

//    /**
//     * 获取日常监督-监督报告的数量（按类型分组）
//     */
//    MultiResponse<CountStatisticsVO> getRcjdLogsMessageReportNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取整改任务落实的列表
     */
    MultiResponse<XsxcVO> listRectification(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取监督工作日志的列表
     */
    MultiResponse<XsxcVO> listSuperviseLog(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取量化评估打分列表
     */
    MultiResponse<XsxcVO> listExamine(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取监督工作统计数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间条件
     * @return 监督工作统计数据
     */
    SingleResponse<SupervisionStatsVO> getSupervisionStats(String unitName, TimeCondition timeCondition);

}