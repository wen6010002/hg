package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * @author 30597
 * @since 2025-04-14 11:32
 */
public interface SysUserFacadeService {
    /**
     * 获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId);

    /**
     * 获取用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    public SingleResponse<UserInfo> getUserInfoByUserName(String username);

    /**
     * 获取用户信息
     *
     * @param username 用户名
     * @param password 密码
     * @return 用户信息
     */
    public SingleResponse<UserInfo> getUserInfoByUserNameAndPassword(String username, String password);

    /**
     * 分页获取用户信息
     *
     * @param request 用户查询请求
     * @return 用户信息列表
     */
    public PageResponse<UserInfo> pageQuery(UserPageQueryRequest request);

    /**
     * 生成用户缓存信息
     *
     */
    public SingleResponse<Boolean> generateAllUserCacheInfo();

}
