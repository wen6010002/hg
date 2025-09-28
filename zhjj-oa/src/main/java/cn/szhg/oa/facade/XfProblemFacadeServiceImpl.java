package cn.szhg.oa.facade;


import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.oa.service.dflj.XfProblemService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * OA模块远程调用服务实现
 * @author system
 * @since 2025-08-20
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class XfProblemFacadeServiceImpl implements XfProblemFacadeService {

    private final XfProblemService xfProblemService;

    @Override
    public MultiResponse<XfProblemInfo> getList(String code) {
        return MultiResponse.of(xfProblemService.getList(code));
    }
}
