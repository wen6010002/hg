package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Service
* @createDate 2025-04-14 10:40:29
*/
public interface SysUserService extends IService<SysUser> {
    /**
     * 根据用户名称获取用户ID
     * @param username 用户名
     * @return 用户ID
     */
    String getUserIdByUsername(String username);

    /**
     * 根据用户ID获取用户名称
     * @param userId 用户ID
     * @return 用户名
     */
    String getUsernameByUserId(String userId);
    /**
     * 分页查询
     *
     * @param request
     * @return
     */
    PageResponse<SysUser> pageQuery(UserPageQueryRequest request);
    /**
     * 根据用户ID查询用户信息
     *
     * @param userId 用户ID
     * @return SysUser 用户信息
     */
    SysUser findById(String userId);

    /**
     * 根据用户名查询用户信息
     *
     * @param username 用户名
     * @return SysUser 用户信息
     */
    SysUser findByUsername(String username);


}
