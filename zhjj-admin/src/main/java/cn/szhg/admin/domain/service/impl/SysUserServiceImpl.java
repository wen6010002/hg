package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

    @Override
    public SysUser getUserInfoByUsernameOrRealName(String keyWord) {
        // 使用 MyBatis-Plus 查询
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(SysUser::getUsername, keyWord)
                .or()
                .like(SysUser::getRealname, keyWord);
        return this.getOne(wrapper);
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
        Page<SysUserSynVO> ans = baseMapper.selectMyPage(page, request.getCode(), request.getName(), request.getDeptId());
        List<SysUserSynVO> records = ans.getRecords();
        records.forEach(sysUserSynVO -> {
            String[] parts = sysUserSynVO.getArea().split("\\\\");
            String area = parts.length >= 3 ? parts[2].trim() : null;
            String dept = parts.length > 4 ? parts[3].trim() : null;
            sysUserSynVO.setArea(area);
            sysUserSynVO.setDept(dept);
        });
        return PageResponse.of(records, (int) ans.getTotal(), request.getSize(), request.getCurrent());
    }

    @Override
    public UserNumInDeptVO getCountByDept(String deptId) {
        return baseMapper.getCountByDept(deptId);
    }
}




