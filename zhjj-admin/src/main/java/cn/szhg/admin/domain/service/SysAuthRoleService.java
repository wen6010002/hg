package cn.szhg.admin.domain.service;

import cn.szhg.api.admin.response.data.RoleVO;

import java.util.List;

public interface SysAuthRoleService{
    List<RoleVO> authRole(String userId);
}
