package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.admin.domain.entity.info.RoleWithUsersCountInfo;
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
     * 分页查询角色信息
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request);

    PageResponse<RoleWithUsersCountInfo> pageQueryWithUsersCount(RolePageQueryRequest request);

    /**
     * 根据模块类型获取角色名称列表
     */
    List<String> getRoleListByType(List<String> ids);

    boolean addRole(RoleInfo sysRole);

    boolean deleteRole(String roleId);

    boolean updateRole(SysRole sysRole);
}
