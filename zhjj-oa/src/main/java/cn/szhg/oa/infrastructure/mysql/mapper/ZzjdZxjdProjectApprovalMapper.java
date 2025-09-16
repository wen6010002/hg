package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.oa.domain.entity.supervise.ZzjdZxjdProjectApproval;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 政治监督-专项监督立项表 Mapper 接口
 */
@Mapper
public interface ZzjdZxjdProjectApprovalMapper extends BaseMapper<ZzjdZxjdProjectApproval> {

    /**
     * 列表查询专项监督立项
     */
    List<ProjectEstablishVO> listPatrol(@Param("groupName") String groupName,
                                        @Param("unitName") String unitName,
                                        @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取专项监督立项-监督报告的数量
     */
    Integer getPatrolReportNum(@Param("groupName") String groupName,
                              @Param("unitName") String unitName,
                              @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取专项监督立项-发现问题的数量
     */
    Integer getPatrolReportIssueNum(@Param("groupName") String groupName,
                                   @Param("unitName") String unitName,
                                   @Param("timeCondition") TimeCondition timeCondition);

}