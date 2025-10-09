package cn.szhg.oa.domain.service.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.oa.domain.entity.supervise.ZzjdZxjdProjectApproval;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 政治监督-专项监督立项表服务接口
 */
public interface ZzjdZxjdProjectApprovalService extends IService<ZzjdZxjdProjectApproval> {

    /**
     * 列表查询专项监督立项
     */
    List<ProjectEstablishVO> listPatrol(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取专项监督立项-监督报告的数量
     */
    Integer getPatrolReportNum(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取专项监督立项-发现问题的数量
     */
    Integer getPatrolReportIssueNum(String groupName, String unitName, TimeCondition timeCondition);

}