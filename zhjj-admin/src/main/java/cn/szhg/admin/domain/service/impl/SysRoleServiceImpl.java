package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysUserRole;
import cn.szhg.admin.domain.entity.convertor.SysRoleConvertor;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysRoleMapper;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.admin.domain.entity.info.RoleWithUsersCountInfo;
import cn.szhg.base.response.PageResponse;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author 30597
 * @description 针对表【sys_role】的数据库操作Service实现
 * @createDate 2025-04-17 10:40:29
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole>
        implements SysRoleService {

    private final SysUserRoleService sysUserRoleService;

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
    public PageResponse<RoleWithUsersCountInfo> pageQueryWithUsersCount(RolePageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }
        PageResponse<RoleInfo> basePage = this.pageQuery(request);
        List<RoleInfo> roleInfos = basePage.getDatas();

        if (roleInfos == null || roleInfos.isEmpty()) {
            return PageResponse.of(
                    null,
                    basePage.getTotal(),
                    request.getPageSize(),
                    request.getCurrentPage()
            );
        }
        // 2. 获取所有 roleId
        List<String> roleIds = roleInfos.stream()
                .map(RoleInfo::getId)
                .toList();

        // 3. 一次性统计每个角色的用户数量
        List<SysUserRole> countList = sysUserRoleService.list(
                new QueryWrapper<SysUserRole>()
                        .select("role_id, COUNT(*) AS userCount")
                        .in("role_id", roleIds)
                        .groupBy("role_id")
        );

        // 转 Map：roleId → userCount
        Map<String, Integer> countMap = countList.stream()
                .collect(Collectors.toMap(SysUserRole::getRoleId, SysUserRole::getUserCount));

        // 4. 将 RoleInfo 转成 RoleWithUsersCountInfo，并补用户数
        List<RoleWithUsersCountInfo> result = roleInfos.stream().map(role -> {
            RoleWithUsersCountInfo vo = new RoleWithUsersCountInfo();
            vo.setId(role.getId());
            vo.setName(role.getName());
            vo.setCode(role.getCode());
            vo.setRemarks(role.getRemarks());
            vo.setUsable(role.getUsable());
            vo.setIsSys(role.getIsSys());

            vo.setUsersCount(countMap.getOrDefault(role.getId(), 0));
            return vo;
        }).toList();

        // 5. 返回分页结构（total、pageNum 等保持一致）
        return PageResponse.of(
                result,
                basePage.getTotal(),
                basePage.getPageSize(),
                basePage.getCurrentPage()
        );
    }

    @Override
    public List<String> getRoleListByType(List<String> ids) {
        return this.baseMapper.getRoleListByPermissionsId(ids);
    }

    @Override
    public boolean addRole(RoleInfo roleInfo) {
        return this.save(SysRoleConvertor.INSTANCE.mapToEntity(roleInfo));
    }

    @Override
    public boolean deleteRole(String roleId) {
        return this.removeById(roleId);
    }

    @Override
    public boolean updateRole(SysRole sysRole) {
        return this.updateById(sysRole);
    }


}
