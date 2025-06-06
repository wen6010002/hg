package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;
import java.util.Set;

public interface SysUserModelCustomsFacadeService {
    /**
     * 根据用户ID获取用户模型关联信息
     *
     * @param userId 用户ID
     * @return 用户自定义模型信息
     */
    SingleResponse<Set<String>> getUserModelCustomInfosByUserId(String userId);

}
