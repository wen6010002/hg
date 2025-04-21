package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.convertor.SysRoleConvertor;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.service.SysRoleFacadeService;
import cn.szhg.base.response.SingleResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 角色服务实现类
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
@Slf4j
@Service
public class SysRoleFacadeServiceImpl implements SysRoleFacadeService {

    @Autowired
    private SysRoleService sysRoleService;

    @Override
    public SingleResponse<RoleInfo> getRoleInfoByUserId(String userId) {
        log.info("查询用户ID为{}的角色信息", userId);

        // TODO: 这里需要添加用户角色关联表的查询
        // 目前先返回空结果
        return SingleResponse.of(null);
    }

    @Override
    public SingleResponse<RoleInfo> getRoleInfoById(String roleId) {
        log.info("查询角色ID为{}的角色信息", roleId);

        // 构建查询条件
        LambdaQueryWrapper<SysRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysRole::getId, roleId);

        // 查询角色信息
        SysRole sysRole = sysRoleService.getOne(queryWrapper);
        if (sysRole == null) {
            log.warn("未找到ID为{}的角色信息", roleId);
            return SingleResponse.of(null);
        }

        // 转换为VO对象
        RoleInfo roleInfo = SysRoleConvertor.INSTANCE.mapToVo(sysRole);
        return SingleResponse.of(roleInfo);
    }
}
