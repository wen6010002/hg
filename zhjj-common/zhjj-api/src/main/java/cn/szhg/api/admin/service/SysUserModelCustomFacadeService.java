package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-30 15:20
 */
public interface SysUserModelCustomFacadeService {

    /**
     * 根据用户ID获取用户模型关联信息
     *
     * @param userId 用户ID
     * @return 用户自定义模型信息
     */
    MultiResponse<UserModelCustomInfo> getUserModelCustomInfosByUserId(String userId);

}
