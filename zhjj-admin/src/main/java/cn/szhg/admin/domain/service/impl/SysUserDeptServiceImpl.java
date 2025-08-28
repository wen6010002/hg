package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.admin.domain.service.SysUserDeptService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import com.alicp.jetcache.CacheManager;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_user_dept(用户-部门表)】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:01
 */
@Service
public class SysUserDeptServiceImpl extends ServiceImpl<SysUserDeptMapper, SysUserDept> implements SysUserDeptService {

    @Autowired
    private SysDeptMapper sysDeptMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Override
    public List<SysDept> getDeptsByUserId(String userId) {
        List<String> deptIds=this.lambdaQuery()
                .eq(SysUserDept::getUserId, userId)
                .select(SysUserDept::getDeptId)
                .list()
                .stream()
                .map(SysUserDept::getDeptId)
                .toList();
        if (deptIds.isEmpty()) {
            return new ArrayList<>();
        }
        return sysDeptMapper.selectBatchIds(deptIds);
    }
    @Override
    public List<SysUser> getUsersByDeptId(String deptId) {
        List<String> userIds=this.lambdaQuery()
                .eq(SysUserDept::getDeptId, deptId)
                .select(SysUserDept::getUserId)
                .list()
                .stream()
                .map(SysUserDept::getUserId)
                .toList();
        if (userIds.isEmpty()) {
            return new ArrayList<>();
        }
        return sysUserMapper.selectBatchIds(userIds);
    }

    @Override
    public List<SysUserDept> getUserDeptsByDeptIds(List<String> deptIds) {
        if (deptIds == null || deptIds.isEmpty()) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUserDept> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SysUserDept::getDeptId, deptIds);
        return baseMapper.selectList(queryWrapper);
    }


}




