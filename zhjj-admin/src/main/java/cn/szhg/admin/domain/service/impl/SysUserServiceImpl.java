package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.admin.domain.entity.convertor.SysUserConvertor;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.base.response.PageResponse;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.anno.Cached;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author 30597
 * @description 针对表【sys_user】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:29
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {
    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }
        Page<SysUser> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotBlank(request.getUserId()), SysUser::getId, request.getUserId());
        wrapper.eq(StringUtils.isNotBlank(request.getUsername()), SysUser::getUsername, request.getUsername());
        wrapper.like(StringUtils.isNotBlank(request.getRealname()), SysUser::getRealname, request.getRealname());
        wrapper.like(StringUtils.isNotBlank(request.getPhone()), SysUser::getPhone, request.getPhone());
        wrapper.like(StringUtils.isNotBlank(request.getRankName()), SysUser::getRankName, request.getRankName());
        wrapper.like(StringUtils.isNotBlank(request.getPositionName()), SysUser::getPositionName, request.getPositionName());
        Page<SysUser> userPage = this.page(page, wrapper);
        return PageResponse.of(userPage.getRecords(), (int) userPage.getTotal(), request.getPageSize(), request.getCurrentPage());
    }

    @Override
    public SysUser findByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }

    @Override
    public List<SysUser> getUsersByUserSantongyiId(List<String> userSantongyiIds) {
        if (userSantongyiIds.isEmpty()) {
            return new ArrayList<>();
        }

        return this.lambdaQuery().in(SysUser::getUserSantongyiId, userSantongyiIds).list();
    }

    @Override
    public List<Map<String, String>> getUserInfo(String customCode, String modelCode) {
        return baseMapper.getUserInfo(customCode, modelCode);
    }
}




