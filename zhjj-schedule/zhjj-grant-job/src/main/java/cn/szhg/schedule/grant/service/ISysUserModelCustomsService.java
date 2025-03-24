package cn.szhg.schedule.grant.service;

import cn.szhg.schedule.grant.domain.entity.SysUserModelCustoms;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

@Service
public interface ISysUserModelCustomsService extends IService<SysUserModelCustoms> {

    Boolean truncateSysUserModelCustoms();
}
