package cn.szhg.admin.facade;


import cn.szhg.admin.domain.entity.SysUserModelCustoms;
import cn.szhg.admin.domain.entity.convertor.SysUserModelCustomConvertor;
import cn.szhg.admin.domain.service.SysUserModelCustomsService;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysUserModelCustomsFacadeService;
import cn.szhg.base.response.MultiResponse;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class SysUserModelCustomsFacadeServiceImpl implements SysUserModelCustomsFacadeService {

    @Autowired
    private SysUserModelCustomsService sysUserModelCustomService;

    @Override
    public MultiResponse<UserModelCustomInfo> getUserModelCustomsInfosByUserId(String userId) {
        List<SysUserModelCustoms> list = sysUserModelCustomService.lambdaQuery()
                .eq(SysUserModelCustoms::getUserId, userId)
                .list();
        return MultiResponse.of(SysUserModelCustomConvertor.INSTANCE.mapToVo(list));
    }
}
