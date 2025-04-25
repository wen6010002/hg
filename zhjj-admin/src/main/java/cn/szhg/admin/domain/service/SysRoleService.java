package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author licong
* @description 针对表【sys_role】的数据库操作Service
* @createDate 2025-04-17 10:40:29
*/
public interface SysRoleService extends IService<SysRole> {


    RoleInfo findById(String id);

    /**
     * 根据用户ID获取角色列表
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    List<RoleInfo> getRolesByUserId(String userId);

    /**
     * 根据用户名获取角色列表
     *
     * @param username 用户名
     * @return 角色列表
     */
    List<RoleInfo> getRolesByUsername(String username);

    /**
     * 更新用户角色
     *
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     * @return 是否成功
     */
    boolean updateUserRoles(String userId, List<String> roleIds);


    /**
     * 分页查询角色信息
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request);
}
