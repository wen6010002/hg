package cn.szhg.oa.facade;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.CountStatisticsVO;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.oa.service.supervise.JdgzZzjdLogsMessageService;
import cn.szhg.oa.service.supervise.SuperviseQueryService;
import cn.szhg.oa.service.supervise.ZzjdRcjdLogsMessageService;
import cn.szhg.oa.service.supervise.ZzjdZxjdProjectApprovalService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.List;

/**
 * 监督模块门面实现
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class SuperviseFacadeServiceImpl implements SuperviseFacadeService {

    private final JdgzZzjdLogsMessageService jdgzZzjdLogsMessageService;
    private final ZzjdZxjdProjectApprovalService zzjdZxjdProjectApprovalService;
    private final ZzjdRcjdLogsMessageService zzjdRcjdLogsMessageService;
    private final SuperviseQueryService superviseQueryService;

    @Override
    public MultiResponse<ProjectEstablishVO> listGreatDecision(String groupName, String unitName, TimeCondition timeCondition) {
        return MultiResponse.of(jdgzZzjdLogsMessageService.listGreatDecision(groupName, unitName, timeCondition));
    }

    @Override
    public MultiResponse<ProjectEstablishVO> listPatrol(String groupName, String unitName, TimeCondition timeCondition) {
        return MultiResponse.of(zzjdZxjdProjectApprovalService.listPatrol(groupName, unitName, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getGreatDecisionReportNum(String groupName, String unitName, TimeCondition timeCondition) {
        return SingleResponse.of(jdgzZzjdLogsMessageService.getGreatDecisionReportNum(groupName, unitName, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getGreatDecisionIssueNum(String groupName, String unitName, TimeCondition timeCondition) {
        return SingleResponse.of(jdgzZzjdLogsMessageService.getGreatDecisionIssueNum(groupName, unitName, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getPatrolReportNum(String groupName, String unitName, TimeCondition timeCondition) {
        return SingleResponse.of(zzjdZxjdProjectApprovalService.getPatrolReportNum(groupName, unitName, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getPatrolReportIssueNum(String groupName, String unitName, TimeCondition timeCondition) {
        return SingleResponse.of(zzjdZxjdProjectApprovalService.getPatrolReportIssueNum(groupName, unitName, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getRcjdLogsMessageReportNumByFileType(String fileType, String groupName, String unitName, TimeCondition timeCondition) {
        return SingleResponse.of(zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNumByFileType(fileType, groupName, unitName, timeCondition));
    }

    @Override
    public MultiResponse<CountStatisticsVO> getRcjdLogsMessageReportNum(String groupName, String unitName, TimeCondition timeCondition) {
        return MultiResponse.of(zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition));
    }

    @Override
    public MultiResponse<XsxcVO> listRectification(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return MultiResponse.of(superviseQueryService.listRectification(timeCondition, deptAndChildrenIds));
    }

    @Override
    public MultiResponse<XsxcVO> listSuperviseLog(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return MultiResponse.of(superviseQueryService.listSuperviseLog(timeCondition, deptAndChildrenIds));
    }

    @Override
    public MultiResponse<XsxcVO> listExamine(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return MultiResponse.of(superviseQueryService.listExamine(timeCondition, deptAndChildrenIds));
    }
}