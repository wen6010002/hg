package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.constant.CacheNameConstant;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;

/**
 * @author 30597
 * @description 针对表【sys_user】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:29
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {


    @Override
    @Cached(name = CacheNameConstant.USER_INFO_CACHE_ID, key = "#username", expire = CacheNameConstant.USER_INFO_CACHE_EXPIRE,cacheType = CacheType.BOTH)
    public String getUserIdByUsername(String username) {
        return this.lambdaQuery()
                .select(SysUser::getId)
                .eq(SysUser::getUsername, username)
                .oneOpt()
                .map(SysUser::getId)
                .orElse(null);
    }

    @Override
    public String getUsernameByUserId(String userId) {
        return this.lambdaQuery()
                .select(SysUser::getUsername)
                .eq(SysUser::getId, userId)
                .oneOpt()
                .map(SysUser::getUsername)
                .orElse(null);
    }


    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }
        Page<SysUser> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        SysUser result = SysUserConvertor.INSTANCE.mapToEntity(request);
        QueryWrapper<SysUser> wrapper = new QueryWrapper<>(result);
        Page<SysUser> userPage = this.page(page, wrapper);
        return PageResponse.of(userPage.getRecords(), (int) userPage.getTotal(), request.getPageSize(), request.getCurrentPage());
    }

    @Override
    public SysUser findById(String userId) {
        return this.getById(userId);
    }

    @Override
    public SysUser findByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }


}




