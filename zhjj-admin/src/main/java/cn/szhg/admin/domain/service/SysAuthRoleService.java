package cn.szhg.admin.domain.service;

import cn.szhg.api.admin.request.AuthRoleRequest;
import cn.szhg.api.admin.response.data.RoleVO;

import java.util.List;

public interface SysAuthRoleService{
    List<RoleVO> authRole(String userId);

    boolean authRole(AuthRoleRequest request);

    List<RoleVO> multChar();

    boolean multAuthRole(AuthRoleRequest request);
}
