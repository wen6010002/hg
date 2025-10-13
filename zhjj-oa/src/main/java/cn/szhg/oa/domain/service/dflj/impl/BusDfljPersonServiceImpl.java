package cn.szhg.oa.domain.service.dflj.impl;

import cn.szhg.oa.domain.entity.dflj.BusDfljPerson;
import cn.szhg.oa.domain.service.dflj.BusDfljPersonService;
import cn.szhg.oa.infrastructure.mysql.mapper.BusDfljPersonMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * BusDfljPersonServiceImpl
 *
 * @author jin
 */
@Service
public class BusDfljPersonServiceImpl extends ServiceImpl<BusDfljPersonMapper, BusDfljPerson> implements BusDfljPersonService {
}