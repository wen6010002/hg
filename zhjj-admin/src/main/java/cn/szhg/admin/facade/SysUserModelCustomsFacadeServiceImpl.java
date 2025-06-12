package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysUserModelCustoms;
import cn.szhg.admin.domain.entity.convertor.SysUserModelCustomConvertor;
import cn.szhg.admin.domain.service.SysUserModelCustomsService;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysUserModelCustomsFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class SysUserModelCustomsFacadeServiceImpl implements SysUserModelCustomsFacadeService {

    @Autowired
    private SysUserModelCustomsService sysUserModelCustomService;

    @Override
    public SingleResponse<Set<String>> getUserModelCustomInfosByUserId(String userId) {
        List<SysUserModelCustoms> list = sysUserModelCustomService.lambdaQuery()
                .select(SysUserModelCustoms::getCustomsCode)
                .eq(SysUserModelCustoms::getUserId, userId)
                .list();
        // 将list 转化为List<String>
        Set<String> collect = list.stream().map(SysUserModelCustoms::getCustomsCode).collect(Collectors.toSet());
        return SingleResponse.of(collect);
    }
}
