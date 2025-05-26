package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysUserModelCustom;
import cn.szhg.admin.domain.entity.convertor.SysUserModelCustomConvertor;
import cn.szhg.admin.domain.service.SysUserModelCustomService;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysUserModelCustomFacadeService;
import cn.szhg.base.response.MultiResponse;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-26 15:22
 */
@DubboService(version = "1.0.0")
public class SysUserModelCustomFacadeServiceImpl implements SysUserModelCustomFacadeService {
    @Autowired
    private SysUserModelCustomService sysUserModelCustomService;

    @Override
    public MultiResponse<UserModelCustomInfo> getUserModelCustomInfosByUserId(String userId) {
        List<SysUserModelCustom> list = sysUserModelCustomService.lambdaQuery()
                .eq(SysUserModelCustom::getUserId, userId)
                .list();
        return MultiResponse.of(SysUserModelCustomConvertor.INSTANCE.mapToVo(list));
    }

}
