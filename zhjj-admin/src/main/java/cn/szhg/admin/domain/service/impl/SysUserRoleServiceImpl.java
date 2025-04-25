package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysUserRole;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserRoleMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-22 15:27
 */
@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole>
        implements SysUserRoleService {
}
