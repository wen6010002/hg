package cn.szhg.admin.domain.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.service.*;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.response.data.RoleVO;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author 30597
 * @description 针对表【sys_user】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:29
 */
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    private final SysDeptService sysDeptService;
    private final PageableHandlerMethodArgumentResolverCustomizer pageableCustomizer;
    private final SysUserDeptService sysUserDeptService;

    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request, String deptId) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        // 查部门用户
        List<String> userIds = null;
        if (StringUtils.isNotBlank(deptId)) {
            userIds = sysUserDeptService.getUserIdsByDeptId(deptId);
            if (userIds.isEmpty()) {
                return PageResponse.empty();
            }
        }

        // 构造查询条件
        LambdaQueryWrapper<SysUser> wrapper = buildWrapper(request);
        if (userIds != null) {
            wrapper.in(SysUser::getId, userIds);
        }

        Page<SysUser> page = this.page(buildPage(request), wrapper);
        return PageResponse.of(page.getRecords(), (int) page.getTotal(),
                request.getPageSize(), request.getCurrentPage());
    }


    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysUser> page = this.page(buildPage(request), buildWrapper(request));
        return PageResponse.of(page.getRecords(), (int) page.getTotal(),
                request.getPageSize(), request.getCurrentPage());
    }
    private LambdaQueryWrapper<SysUser> buildWrapper(UserPageQueryRequest request) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(StringUtils.isNotBlank(request.getUserId()), SysUser::getId, request.getUserId());
        wrapper.eq(StringUtils.isNotBlank(request.getUsername()), SysUser::getUsername, request.getUsername());
        wrapper.like(StringUtils.isNotBlank(request.getRealname()), SysUser::getRealname, request.getRealname());
        wrapper.like(StringUtils.isNotBlank(request.getPhone()), SysUser::getPhone, request.getPhone());
        wrapper.like(StringUtils.isNotBlank(request.getRankName()), SysUser::getRankName, request.getRankName());
        wrapper.like(StringUtils.isNotBlank(request.getPositionName()), SysUser::getPositionName, request.getPositionName());

        return wrapper;
    }
    private Page<SysUser> buildPage(UserPageQueryRequest request) {
        return new Page<>(request.getCurrentPage(), request.getPageSize());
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

    @Override
    public SysUser getUserInfoByUsernameOrRealName(String keyWord) {
        // 使用 MyBatis-Plus 查询
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(SysUser::getUsername, keyWord)
                .or()
                .like(SysUser::getRealname, keyWord);
        SysUser one = this.getOne(wrapper);
        if(StrUtil.isNotBlank(one.getUserAllPath())){
            String[] split = one.getUserAllPath().split("\\\\");
            one.setDept(split.length > 3 ? split[3] : "");
            one.setUnit(split.length > 2 ? split[3] : "");
        }
        return one;
    }

    @Override
    public Long getCoveredPeopleNumber() {
        return baseMapper.getCoveredPeopleNumber();
    }

    @Override
    public PageResponse<SysUserSynVO> selectMyPage(LianzhengRequest request) {
        if (request.getCurrent() <= 0 || request.getSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysUserSynVO> page = new Page<>(request.getCurrent(), request.getSize());

        // 获取所有部门列表
        List<SysDept> allDeptList = sysDeptService.getDeptList();

        // 处理 deptId：获取该部门及其所有子部门的 ID 集合
        Collection<String> targetDeptIds = null;
        if (request.getDeptId() != null && !request.getDeptId().isEmpty()) {
            targetDeptIds = getAllSubDeptIds(request.getDeptId(), allDeptList);
            if (targetDeptIds.isEmpty()) {
                return PageResponse.of(Collections.emptyList(), 0, request.getSize(), request.getCurrent());
            }
        }

        // 执行查询
        Page<SysUserSynVO> ans = baseMapper.selectMyPage(page, request.getCode(), request.getName(), targetDeptIds);
        List<SysUserSynVO> records = ans.getRecords();

        // 解析 area 字段（建议后续优化为独立字段）
        records.forEach(sysUserSynVO -> {
            String[] parts = sysUserSynVO.getArea().split("\\\\");
            String area = parts.length >= 3 ? parts[2].trim() : null;
            String dept = parts.length > 4 ? parts[3].trim() : null;
            sysUserSynVO.setArea(area);
            sysUserSynVO.setDept(dept);
        });

        return PageResponse.of(records, (int) ans.getTotal(), request.getSize(), request.getCurrent());
    }

    public Set<String> getAllSubDeptIds(String rootDeptId, List<SysDept> allDepts) {
        Set<String> result = new HashSet<>();
        collectSubDeptIds(rootDeptId, allDepts, result);
        return result;
    }

    private void collectSubDeptIds(String parentId, List<SysDept> allDepts, Set<String> result) {
        result.add(parentId);
        for (SysDept dept : allDepts) {
            if (Objects.equals(dept.getParentId(), parentId)) {
                collectSubDeptIds(dept.getId(), allDepts, result);
            }
        }
    }

    @Override
    public UserNumInDeptVO getCountByDept(String deptId) {
        if (deptId == null || deptId.isEmpty()) {
            return new UserNumInDeptVO(0, 0, 0);
        }

        // 获取所有部门列表（建议缓存）
        List<SysDept> allDeptList = sysDeptService.getDeptList();

        // 获取该部门及其所有子部门的 ID 集合
        Set<String> deptIds = getAllSubDeptIds(deptId, allDeptList);

        if (deptIds.isEmpty()) {
            return new UserNumInDeptVO(0, 0, 0);
        }

        // 查询统计
        return baseMapper.getCountByDept(deptIds);
    }
}




