package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysRolePermission;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysRolePermissionMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 角色权限关联表 服务实现类
 */
@Service
public class SysRolePermissionServiceImpl extends ServiceImpl<SysRolePermissionMapper, SysRolePermission> implements SysRolePermissionService {
}
