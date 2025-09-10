package cn.szhg.facade.machine;


import cn.szhg.api.customsbusiness.service.machine.MachineFacadeService;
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
        return SingleResponse.of(machineFacadeMapper.selectTradeNameCredit(tradeName));
    }
}
