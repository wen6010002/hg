package cn.szhg.oa.domain.service.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.oa.domain.entity.supervise.JdgzZzjdLogsMessage;
import cn.szhg.oa.infrastructure.mysql.mapper.JdgzZzjdLogsMessageMapper;
import cn.szhg.oa.domain.service.supervise.JdgzZzjdLogsMessageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 纪工组政治监督日志信息表服务实现
 */
@Service
public class JdgzZzjdLogsMessageServiceImpl extends ServiceImpl<JdgzZzjdLogsMessageMapper, JdgzZzjdLogsMessage> implements JdgzZzjdLogsMessageService {

    @Override
    public List<ProjectEstablishVO> listGreatDecision(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.listGreatDecision(groupName, unitName, timeCondition);
    }

    @Override
    public Integer getGreatDecisionReportNum(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.getGreatDecisionReportNum(groupName, unitName, timeCondition);
    }

    @Override
    public Integer getGreatDecisionIssueNum(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.getGreatDecisionIssueNum(groupName, unitName, timeCondition);
    }

}