package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.oa.domain.entity.supervise.JdgzZzjdLogsMessage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 纪工组政治监督日志信息表 Mapper 接口
 */
@Mapper
public interface JdgzZzjdLogsMessageMapper extends BaseMapper<JdgzZzjdLogsMessage> {

    /**
     * 列表查询政治监督（落实重大决策部署监督）
     */
    List<ProjectEstablishVO> listGreatDecision(@Param("groupName") String groupName,
                                               @Param("unitName") String unitName,
                                               @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-监督报告的数量
     */
    Integer getGreatDecisionReportNum(@Param("groupName") String groupName,
                                     @Param("unitName") String unitName,
                                     @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-发现问题的数量
     */
    Integer getGreatDecisionIssueNum(@Param("groupName") String groupName,
                                    @Param("unitName") String unitName,
                                    @Param("timeCondition") TimeCondition timeCondition);

}