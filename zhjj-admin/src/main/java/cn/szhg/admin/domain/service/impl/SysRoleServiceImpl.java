package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysRoleMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @author 30597
 * @description 针对表【sys_role】的数据库操作Service实现
 * @createDate 2025-04-17 10:40:29
 */
@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole>
        implements SysRoleService {


}
