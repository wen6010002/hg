package cn.szhg.facade;


import cn.szhg.api.customsbusiness.service.MachineFacadeService;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.infrastructure.clickhouse.mapper.MachineFacadeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version="1.0.0")
public class MachineServiceImpl implements MachineFacadeService {

    private final MachineFacadeMapper machineFacadeMapper;

    @Override
    public SingleResponse<Integer> getTradeNameCredit(String tradeName) {
        Integer i = machineFacadeMapper.selectTradeNameCredit(tradeName);
        log.info("企业名称：{} 信用等级: {}",tradeName, i);
        return SingleResponse.of(i);
    }

    @Override
    public SingleResponse<Integer> getAgentNameCredit(String agentName) {
        Integer i = machineFacadeMapper.selectAgentNameCredit(agentName);
        log.info("申报企业名称：{} 信用等级: {}",agentName, i);
        return SingleResponse.of(i);
    }
}
