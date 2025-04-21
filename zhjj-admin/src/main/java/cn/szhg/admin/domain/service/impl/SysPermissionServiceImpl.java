package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysPermissionMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 权限表 服务实现类
 */
@Service
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission> implements SysPermissionService {
} 