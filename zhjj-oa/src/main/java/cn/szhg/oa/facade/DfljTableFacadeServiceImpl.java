package cn.szhg.oa.facade;

import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.oa.domain.service.dflj.DfljTableService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * OA模块远程调用服务实现
 * @author system
 * @since 2025-08-20
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class DfljTableFacadeServiceImpl implements DfljTableFacadeService {

    private final DfljTableService dfljTableService;
    @Override
    public MultiResponse<BusDfljTable> getDataByCodeAndStatus(String code, String status) {
        return MultiResponse.of(dfljTableService.getDataByCodeAndStatus(code, status));
    }
}
