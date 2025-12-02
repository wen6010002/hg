package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.convertor.SysRoleConvertor;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysRoleMapper;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.PageResponse;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
        QueryWrapper<SysRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(request.getId()), SysRole::getId, request.getId())
                .like(StringUtils.isNotBlank(request.getName()), SysRole::getName, request.getName())
                .eq(StringUtils.isNotBlank(request.getCode()), SysRole::getCode, request.getCode())
                .eq(request.getUsable() != null, SysRole::getUsable, request.getUsable());
        Page<SysRole> rolePage = this.baseMapper.selectPage(page, queryWrapper);
        return PageResponse.of(
                SysRoleConvertor.INSTANCE.mapToVo(rolePage.getRecords()),
                (int) rolePage.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
    }

    @Override
    public List<String> getRoleListByType(List<String> ids) {
        return this.baseMapper.getRoleListByPermissionsId(ids);
    }


}
