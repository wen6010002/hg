package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.convertor.SysUserConvertor;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.base.response.PageResponse;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheRefresh;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.anno.Cached;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @author 30597
 * @description 针对表【sys_user】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:29
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    @Autowired
    private CacheManager cacheManager;

    private Cache<String, SysUser> idUserCache;
    private Cache<String, SysUser> usernameUserCache;

    @PostConstruct
    public void init() {
        QuickConfig idQc = QuickConfig.newBuilder(CacheNameConstant.USER_INFO_CACHE_ID)
                .cacheType(CacheType.REMOTE)
                .expire(Duration.ofSeconds(CacheNameConstant.USER_INFO_CACHE_EXPIRE))
                .build();
        idUserCache = cacheManager.getOrCreateCache(idQc);

        QuickConfig usernameQc = QuickConfig.newBuilder(CacheNameConstant.USER_INFO_CACHE_USERNAME)
                .cacheType(CacheType.REMOTE)
                .expire(Duration.ofSeconds(CacheNameConstant.USER_INFO_CACHE_EXPIRE))
                .build();
        usernameUserCache = cacheManager.getOrCreateCache(usernameQc);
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
    @Cached(name = CacheNameConstant.USER_INFO_CACHE_ID, key = "#userId", expire = CacheNameConstant.USER_INFO_CACHE_EXPIRE, timeUnit = TimeUnit.SECONDS)
    public SysUser findById(String userId) {
        return this.getById(userId);
    }

    @Override
    @Cached(name = CacheNameConstant.USER_INFO_CACHE_USERNAME, key = "#username", expire = CacheNameConstant.USER_INFO_CACHE_EXPIRE, timeUnit = TimeUnit.SECONDS)
    public SysUser findByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }

    @Override
    public Boolean generateAllUserCacheInfo() {
        List<SysUser> allUserList = this.list();
        for (SysUser user : allUserList) {
            if (user.getId() != null && !user.getId().isEmpty()) {
                idUserCache.put(user.getId(), user);
            }
            if (user.getUsername() != null && !user.getUsername().isEmpty()) {
                usernameUserCache.put(user.getUsername(), user);
            }
        }
        return null;
    }
}




