package cn.szhg.schedule.grant.infrastructure.mysql.mapper;

import cn.szhg.schedule.grant.domain.entity.SysUserModelCustoms;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


public interface SysUserModelCustomsMapper extends BaseMapper<SysUserModelCustoms> {

    Boolean truncateSysUserModelCustoms();
}
