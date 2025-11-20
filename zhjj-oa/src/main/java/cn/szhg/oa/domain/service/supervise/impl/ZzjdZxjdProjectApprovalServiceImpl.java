package cn.szhg.oa.domain.service.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.oa.domain.entity.supervise.ZzjdZxjdProjectApproval;
import cn.szhg.oa.domain.service.supervise.ZzjdZxjdProjectApprovalService;
import cn.szhg.oa.infrastructure.mysql.mapper.ZzjdZxjdProjectApprovalMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 政治监督-专项监督立项表服务实现
 */
@Service
public class ZzjdZxjdProjectApprovalServiceImpl extends ServiceImpl<ZzjdZxjdProjectApprovalMapper, ZzjdZxjdProjectApproval> implements ZzjdZxjdProjectApprovalService {

    @Override
    public List<ProjectEstablishVO> listPatrol(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.listPatrol(groupName, unitName, timeCondition);
    }

    @Override
    public Integer getPatrolReportNum(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.getPatrolReportNum(groupName, unitName, timeCondition);
    }

    @Override
    public Integer getPatrolReportIssueNum(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.getPatrolReportIssueNum(groupName, unitName, timeCondition);
    }

}