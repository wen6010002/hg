package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.request.AuthRoleRequest;
import cn.szhg.admin.domain.entity.vo.RoleVO;
import cn.szhg.admin.domain.entity.vo.UserModelCustomVO;

import java.util.List;

public interface SysAuthorizationService {
    List<RoleVO> authRole(String userId);

    boolean authRole(AuthRoleRequest request);

    List<RoleVO> multChar();

    boolean multAuthRole(AuthRoleRequest request);

    List<UserModelCustomVO> authData(String userId);

    boolean authData(AuthRoleRequest request);
}
