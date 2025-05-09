package cn.szhg.admin.domain.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserRole;
import cn.szhg.admin.domain.entity.convertor.SysRoleConvertor;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysRoleMapper;
import cn.szhg.api.admin.request.RolePageQueryRequest;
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
import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_role】的数据库操作Service实现
 * @createDate 2025-04-17 10:40:29
 */
@Slf4j
@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole>
        implements SysRoleService {

    @Override
    public RoleInfo findById(String id) {
        return SysRoleConvertor.INSTANCE.mapToVo(this.baseMapper.selectById(id));
    }

    @Override
    public PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysRole> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        SysRole query = SysRoleConvertor.INSTANCE.mapToEntity(request);
        QueryWrapper<SysRole> queryWrapper = new QueryWrapper<>(query);

        Page<SysRole> rolePage = this.baseMapper.selectPage(page, queryWrapper);
        return PageResponse.of(
                SysRoleConvertor.INSTANCE.mapToVo(rolePage.getRecords()),
                (int) rolePage.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
    }



}
