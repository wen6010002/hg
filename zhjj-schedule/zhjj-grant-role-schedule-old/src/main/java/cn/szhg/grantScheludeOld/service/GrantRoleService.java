package cn.szhg.grantScheludeOld.service;

import org.springframework.transaction.annotation.Transactional;

/**
 * 授权服务接口
 *
 * @author 30597
 * @since 2025-05-08 14:17
 */
public interface GrantRoleService {
    /**
     * 授权
     */
    void executeGrant();
}
