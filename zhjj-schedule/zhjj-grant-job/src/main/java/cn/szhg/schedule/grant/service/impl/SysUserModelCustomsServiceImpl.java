package cn.szhg.schedule.grant.service.impl;

import cn.szhg.schedule.grant.domain.entity.SysUserModelCustoms;
import cn.szhg.schedule.grant.infrastructure.mysql.mapper.SysUserModelCustomsMapper;
import cn.szhg.schedule.grant.service.ISysUserModelCustomsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SysUserModelCustomsServiceImpl extends ServiceImpl<SysUserModelCustomsMapper, SysUserModelCustoms> implements ISysUserModelCustomsService {

    @Override
    public Boolean truncateSysUserModelCustoms() {
        return baseMapper.truncateSysUserModelCustoms();
    }
}
