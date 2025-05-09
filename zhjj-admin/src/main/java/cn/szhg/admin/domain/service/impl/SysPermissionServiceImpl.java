package cn.szhg.admin.domain.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysRolePermission;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysPermissionMapper;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.PageResponse;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * 权限表 服务实现类
 */
@Slf4j
@Service
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission>
        implements SysPermissionService {

    @Override
    public PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysPermission> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        SysPermission query = SysPermissionConvertor.INSTANCE.mapToEntity(request);
        QueryWrapper<SysPermission> queryWrapper = new QueryWrapper<>(query);

        Page<SysPermission> permissionPage = this.baseMapper.selectPage(page, queryWrapper);
        return PageResponse.of(
                SysPermissionConvertor.INSTANCE.mapToVo(permissionPage.getRecords()),
                (int) permissionPage.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
    }


} 