package cn.szhg.admin.domain.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.entity.request.PermissionCreateRequest;
import cn.szhg.admin.domain.entity.request.PermissionPageQueryRequest;
import cn.szhg.admin.domain.entity.request.PermissionUpdateRequest;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.admin.infrastructure.mysql.mapper.SysPermissionMapper;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.exception.BizException;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 权限表 服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission>
        implements SysPermissionService {

    @Override
    public PageResponse<SysPermission> pageQuery(PermissionPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        LambdaQueryWrapper<SysPermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(request.getName()), SysPermission::getName, request.getName());
        wrapper.like(StringUtils.isNotBlank(request.getPermit()), SysPermission::getPermit, request.getPermit());
        wrapper.eq(StringUtils.isNotBlank(request.getType()), SysPermission::getType, request.getType());
        wrapper.orderByDesc(SysPermission::getCreateTime);

        Page<SysPermission> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        Page<SysPermission> permissionPage = this.page(page, wrapper);

        return PageResponse.of(
                permissionPage.getRecords(),
                (int) permissionPage.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
    }

    @Override
    public PageResponse<PermissionInfo> pageQuery(cn.szhg.api.admin.request.PermissionPageQueryRequest request) {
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createPermission(PermissionCreateRequest request) {
        SysPermission permission = new SysPermission();
        BeanUtils.copyProperties(request, permission);
        permission.setId(IdUtil.getSnowflakeNextIdStr());

        this.save(permission);
        return permission.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePermission(PermissionUpdateRequest request) {
        SysPermission existing = this.getById(request.getId());
        if (existing == null) {
            throw new BizException(AdminErrorCode.PERMISSION_NOT_FOUND);
        }

        SysPermission updatePermission = new SysPermission();
        BeanUtils.copyProperties(request, updatePermission);
        return this.updateById(updatePermission);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePermission(String id) {
        SysPermission existing = this.getById(id);
        if (existing == null) {
            throw new BizException(AdminErrorCode.PERMISSION_NOT_FOUND);
        }
        // 使用MyBatis Plus的逻辑删除，会自动将del_flag设置为1
        return this.removeById(id);
    }
} 