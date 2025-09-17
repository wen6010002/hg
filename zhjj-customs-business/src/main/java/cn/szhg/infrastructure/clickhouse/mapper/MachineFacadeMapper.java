package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MachineFacadeMapper extends BaseMapper<HeadManifestExam> {

    Integer selectTradeNameCredit(@Param("tradeName") String tradeName);

    Integer selectAgentNameCredit(@Param("agentName")String agentName);
}
