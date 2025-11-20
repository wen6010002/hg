package cn.szhg.machine.producer.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.machine.producer.domain.entity.SysUser;
import cn.szhg.machine.producer.domain.request.UserPageQueryRequest;
import cn.szhg.machine.producer.infrastructure.mysql.SysUserMapper;
import cn.szhg.machine.producer.service.SysUserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 管理员服务实现类
 *
 * @author szdx claude
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public SysUser getByUsername(String username) {
        try {
            if (StrUtil.isBlank(username)) {
                log.warn("用户名为空");
                return null;
            }
            return baseMapper.selectByUsername(username);
        } catch (Exception e) {
            log.error("根据用户名查询管理员失败: username={}", username, e);
            return null;
        }
    }

    @Override
    public String addAdmin(SysUser sysUser) {
        try {
            if (sysUser == null || StrUtil.isBlank(sysUser.getUsername())) {
                log.warn("管理员信息为空");
                return "管理员信息不完整";
            }

            // 检查用户名是否已存在
            SysUser existUser = baseMapper.selectByUsername(sysUser.getUsername());
            if (existUser != null) {
                log.warn("用户名已存在: username={}", sysUser.getUsername());
                return "用户名已存在";
            }

            int result = baseMapper.insert(sysUser);
            log.info("添加管理员: username={}, result={}", sysUser.getUsername(), result > 0);
            return result > 0 ? "添加成功" : "添加失败";
        } catch (Exception e) {
            log.error("添加管理员失败: username={}", sysUser.getUsername(), e);
            return "添加失败";
        }
    }

    @Override
    public String updateAdmin(SysUser sysUser) {
        try {
            if (sysUser == null || StrUtil.isBlank(sysUser.getId())) {
                log.warn("管理员信息为空");
                return "管理员信息不完整";
            }

            int result = baseMapper.updateById(sysUser);
            log.info("更新管理员: id={}, result={}", sysUser.getId(), result > 0);
            return result > 0 ? "修改成功" : "修改失败";
        } catch (Exception e) {
            log.error("更新管理员失败: id={}", sysUser.getId(), e);
            return "修改失败";
        }
    }

    @Override
    public String deleteAdmin(String id) {
        try {
            if (StrUtil.isBlank(id)) {
                log.warn("管理员ID为空");
                return "管理员ID为空";
            }

            int result = baseMapper.deleteById(id);
            log.info("删除管理员: id={}, result={}", id, result > 0);
            return result > 0 ? "删除成功" : "删除失败";
        } catch (Exception e) {
            log.error("删除管理员失败: id={}", id, e);
            return "删除失败";
        }
    }

    @Override
    public IPage<SysUser> getPage(UserPageQueryRequest request) {
        try {
            LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
            // 用户名模糊查询
            wrapper.like(StrUtil.isNotBlank(request.getUsername()), SysUser::getUsername, request.getUsername())
                   // 真实姓名模糊查询
                   .like(StrUtil.isNotBlank(request.getRealName()), SysUser::getRealName, request.getRealName())
                   // 角色精确查询
                   .eq(request.getRole() != '\0', SysUser::getRole, request.getRole())
                   // 按创建时间倒序
                   .orderByDesc(SysUser::getCreateTime);
            return baseMapper.selectPage(new Page<>(request.getCurrentPage(), request.getPageSize()), wrapper);
        } catch (Exception e) {
            log.error("分页查询用户失败", e);
            return new Page<>();
        }
    }

}
