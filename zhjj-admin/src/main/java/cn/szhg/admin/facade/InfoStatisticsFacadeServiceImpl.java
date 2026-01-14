package cn.szhg.admin.facade;

import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.api.admin.service.InfoStatisticsFacadeService;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 信息统计服务实现
 *
 * @author 30597
 * @since 2025-12-19
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class InfoStatisticsFacadeServiceImpl implements InfoStatisticsFacadeService {

    private final SysUserService sysUserService;

    private final SysDeptService sysDeptService;

    @Override
    public SingleResponse<Long> getTotalUserCount() {
        Long count = sysUserService.getTotalUserCount();
        return SingleResponse.of(count);
    }

    @Override
    public SingleResponse<Long> getTotalDeptCount() {
        Long count = sysDeptService.getTotalDeptCount();
        return SingleResponse.of(count);
    }
}
