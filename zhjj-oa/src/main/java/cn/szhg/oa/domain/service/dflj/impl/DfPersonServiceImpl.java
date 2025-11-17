package cn.szhg.oa.domain.service.dflj.impl;

import cn.szhg.oa.domain.entity.dflj.DfPerson;
import cn.szhg.oa.domain.service.dflj.DfPersonService;
import cn.szhg.oa.infrastructure.mysql.mapper.DfPersonMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * dflj子表服务实现
 *
 * @author jin
 */
@Service
@RequiredArgsConstructor
public class DfPersonServiceImpl extends ServiceImpl<DfPersonMapper, DfPerson> implements DfPersonService {
    @Override
    public List<DfPerson> listByMainId(String mainId) {
        LambdaQueryWrapper<DfPerson> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DfPerson::getMainId, mainId);
        return list(queryWrapper);
    }
}