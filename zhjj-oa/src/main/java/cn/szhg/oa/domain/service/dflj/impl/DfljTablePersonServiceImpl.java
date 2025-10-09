package cn.szhg.oa.domain.service.dflj.impl;

import cn.szhg.oa.domain.entity.dflj.DfljTablePerson;
import cn.szhg.oa.infrastructure.mysql.mapper.DfljTablePersonMapper;
import cn.szhg.oa.domain.service.dflj.DfljTablePersonService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 档案流转人员信息表服务实现
 * @author zhjj
 * @since 2025-08-21
 */
@Service
public class DfljTablePersonServiceImpl extends ServiceImpl<DfljTablePersonMapper, DfljTablePerson> implements DfljTablePersonService {

}
