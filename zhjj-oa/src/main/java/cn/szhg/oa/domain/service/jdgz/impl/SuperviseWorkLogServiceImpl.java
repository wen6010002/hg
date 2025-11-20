package cn.szhg.oa.domain.service.jdgz.impl;

import cn.szhg.oa.domain.entity.jdgz.SuperviseWorkLog;
import cn.szhg.oa.infrastructure.mysql.mapper.SuperviseWorkLogMapper;
import cn.szhg.oa.domain.service.jdgz.SuperviseWorkLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SuperviseWorkLogServiceImpl extends ServiceImpl<SuperviseWorkLogMapper, SuperviseWorkLog> implements SuperviseWorkLogService {
}
