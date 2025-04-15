package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Service
* @createDate 2025-04-14 10:40:29
*/
public interface SysUserService extends IService<SysUser> {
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

    /**
     * 生成所有用户缓存信息
     * @return Boolean
     */
    Boolean generateAllUserCacheInfo();
}
