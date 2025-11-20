package cn.szhg.oa.domain.service.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.oa.domain.enums.supervise.SupervisionType;
import cn.szhg.oa.infrastructure.mysql.mapper.SuperviseMapper;
import cn.szhg.oa.domain.service.supervise.SuperviseService;
import cn.szhg.oa.domain.service.supervise.ZzjdRcjdLogsMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 监督查询服务实现
 */
@Service
@RequiredArgsConstructor
public class SuperviseServiceImpl implements SuperviseService {

    private final SuperviseMapper superviseMapper;

    private final ZzjdRcjdLogsMessageService zzjdRcjdLogsMessageService;

    @Override
    public List<XsxcVO> listRectification(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return superviseMapper.listRectification(timeCondition, deptAndChildrenIds);
    }

    @Override
    public List<XsxcVO> listSuperviseLog(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return superviseMapper.listSuperviseLog(timeCondition, deptAndChildrenIds);
    }

    @Override
    public List<XsxcVO> listExamine(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return superviseMapper.listExamine(timeCondition, deptAndChildrenIds);
    }

    @Override
    public SupervisionStatsVO getSupervisionStats(String unitName, TimeCondition timeCondition) {
        String groupName = CustomsEnum.getCustomGroupByName(unitName);

        //政治监督立项（落实重大决策部署监督）-项目立项
        int greatDecisionNum = superviseMapper.getGreatDecisionNum(unitName, groupName, timeCondition);
        //政治监督立项（落实重大决策部署监督）-监督报告
        int greatDecisionRepNum = superviseMapper.getGreatDecisionReportNum(unitName, groupName, timeCondition);
        //政治监督立项（落实重大决策部署监督）-发现问题
        int greatDecisionIssueNum = superviseMapper.getGreatDecisionIssueNum(unitName, groupName, timeCondition);
        //专项监督立项-项目立项
        int patrolNum = superviseMapper.getPatrolNum(unitName, groupName, timeCondition);
        //专项监督立项-监督报告
        int patrolRepNum = superviseMapper.getPatrolReportNum(unitName, groupName, timeCondition);
        //专项监督立项-发现问题
        int patrolRepIssueNum = superviseMapper.getPatrolReportIssueNum(unitName, groupName, timeCondition);
        //获取整改任务落实的数量
        int restNum = superviseMapper.getRectificationCount();
        //获取监督工作日志的数量
        int restRepNum = superviseMapper.getSuperviseLogCount();
        //获取量化评估打分的数量
        int restRepIssueNum = superviseMapper.getExamineCount();
        //获取日常监督-监督建议书
        int rcjdBook = zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition, SupervisionType.BOOK.getCode());
        //获取日常监督-监督建议函
        int rcjdLetter = zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition, SupervisionType.LETTER.getCode());
        //获取日常监督-监督报告
        int rcjdReport = zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition, SupervisionType.REPORT.getCode());
        //获取日常监督-主动约谈
        int rcjdActiveInterview = zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition, SupervisionType.ACTIVE_INTERVIEW.getCode());
        //获取日常监督-第一种形态
        int rcjdFirstForm = zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition, SupervisionType.FIRST_FORM.getCode());
        //获取日常监督-其他方式
        int rcjdOtherMethods = zzjdRcjdLogsMessageService.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition, SupervisionType.OTHER_METHODS.getCode());

        return new SupervisionStatsVO().setGreatDecisionNum(greatDecisionNum)
                .setGreatDecisionRepNum(greatDecisionRepNum)
                .setGreatDecisionIssueNum(greatDecisionIssueNum)
                .setPatrolNum(patrolNum)
                .setPatrolRepNum(patrolRepNum)
                .setPatrolRepIssueNum(patrolRepIssueNum)
                .setRestNum(restNum)
                .setRestRepNum(restRepNum)
                .setRestRepIssueNum(restRepIssueNum)
                .setRcjdBook(rcjdBook)
                .setRcjdLetter(rcjdLetter)
                .setRcjdReport(rcjdReport)
                .setRcjdActiveInterview(rcjdActiveInterview)
                .setRcjdFirstForm(rcjdFirstForm)
                .setRcjdOtherMethods(rcjdOtherMethods);
    }

}