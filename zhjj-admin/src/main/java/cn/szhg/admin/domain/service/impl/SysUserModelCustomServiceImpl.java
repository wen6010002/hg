package cn.szhg.admin.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.admin.domain.entity.SysUserModelCustoms;
import cn.szhg.admin.domain.service.SysUserModelCustomsService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserModelCustomsMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user_model_custom】的数据库操作Service实现
* @createDate 2025-05-26 13:08:48
*/
@Service
public class SysUserModelCustomServiceImpl extends ServiceImpl<SysUserModelCustomsMapper, SysUserModelCustoms>
    implements SysUserModelCustomsService{

    @Override
    public List<String> getUserModelCustomsIdsByUserId(String userId) {
        return this.listObjs(
                new QueryWrapper<SysUserModelCustoms>()
                        .lambda()
                        .select(SysUserModelCustoms::getId)
                        .eq(SysUserModelCustoms::getUserId, userId),
                String::valueOf
        );
    }
}




