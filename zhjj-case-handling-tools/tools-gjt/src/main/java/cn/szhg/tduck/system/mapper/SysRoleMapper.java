package cn.szhg.tduck.system.mapper;

import cn.szhg.tduck.system.entity.SysRoleEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色表 数据层
 *
 * @author smalljop
 */
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRoleEntity> {

    /**
     * 分页查询角色列表
     *
     * @param page 分页
     * @param role 查询条件
     * @return 分页查询结果
     */
    Page<SysRoleEntity> selectRolePage(Page<SysRoleEntity> page, @Param("role") SysRoleEntity role);

    /**
     * 根据用户ID查询角色权限列表
     *
     * @param userId 用户ID
     * @return 角色权限列表
     */
    List<String> selectRolePermissionByUserId(@Param("userId") String userId);

    /**
     * 根据用户ID获取该用户有的角色ID列表
     *
     * @param userId 用户ID
     * @return 选中角色ID列表
     */
    List<String> selectRoleIdListByUserId(@Param("userId") String userId);

    /**
     * 根据用户名查询该用户有的角色列表
     *
     * @param username 用户名
     * @return 角色列表
     */
    List<SysRoleEntity> selectRolesByUsername(@Param("username") String username);

    /**
     * 校验角色名称是否唯一
     *
     * @param roleName 角色名称
     * @return 角色信息
     */
    SysRoleEntity checkRoleNameUnique(@Param("roleName") String roleName);

    /**
     * 校验角色权限是否唯一
     *
     * @param roleKey 角色权限
     * @return 角色信息
     */
    SysRoleEntity checkRoleKeyUnique(@Param("roleKey") String roleKey);

}
