package cn.szhg.oa.domain.service.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.oa.domain.entity.supervise.JdgzZzjdLogsMessage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 纪工组政治监督日志信息表服务接口
 */
public interface JdgzZzjdLogsMessageService extends IService<JdgzZzjdLogsMessage> {

    /**
     * 列表查询政治监督（落实重大决策部署监督）
     */
    List<ProjectEstablishVO> listGreatDecision(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-监督报告的数量
     */
    Integer getGreatDecisionReportNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-发现问题的数量
     */
    Integer getGreatDecisionIssueNum(String groupName, String unitName, TimeCondition timeCondition);

}