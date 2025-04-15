package cn.szhg.admin.facade;

import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.convertor.SysUserConvertor;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import com.alicp.jetcache.anno.Cached;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 15:05
 */
@DubboService(version = "1.0.0")
public class SysUserFacadeServiceImpl implements SysUserFacadeService {
    @Autowired
    private SysUserService sysUserService;

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
        // 1.根据userId查询用户信息
        SysUser sysUser = sysUserService.findById(userId);
        // 2.判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }
        return SingleResponse.of(SysUserConvertor.INSTANCE.mapToVo(sysUser));
    }

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserName(String username) {
        // 1.根据用户名查询用户信息
        SysUser sysUser = sysUserService.findByUsername(username);
        // 2.判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }
        return SingleResponse.of(SysUserConvertor.INSTANCE.mapToVo(sysUser));
    }

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserNameAndPassword(String username, String password) {
        // 1.根据用户名和密码查询用户信息
        SysUser sysUser = sysUserService.findByUsername(username);

        // 2.判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }
        // 3.判断密码是否正确
        if (!sysUser.getPassword().equals(password)) {
            return SingleResponse.fail(AdminErrorCode.USER_PASSWORD_ERROR);
        }

        return SingleResponse.of(SysUserConvertor.INSTANCE.mapToVo(sysUser));
    }

    @Override
    public PageResponse<UserInfo> pageQuery(UserPageQueryRequest request) {
        // 1. 根据
        PageResponse<SysUser> pageResponse = sysUserService.pageQuery(request);
        // 2. 判断用户是否存在
        PageResponse<UserInfo> response = new PageResponse<>();
        if (!pageResponse.getSuccess()) {
            response.setSuccess(false);
            return response;
        }
        response.setSuccess(true);
        response.setDatas(SysUserConvertor.INSTANCE.mapToVo(pageResponse.getDatas()));
        response.setCurrentPage(pageResponse.getCurrentPage());
        response.setPageSize(pageResponse.getPageSize());
        response.setTotal(pageResponse.getTotal());
        response.setTotalPage(pageResponse.getTotalPage());
        return response;
    }

    @Override
    public SingleResponse<Boolean> generateAllUserCacheInfo() {
        Boolean result = sysUserService.generateAllUserCacheInfo();
        if (!result) {
            return SingleResponse.fail(AdminErrorCode.USER_CACHE_GENERATE_FAIL);
        }
        SingleResponse<Boolean> response = new SingleResponse<>();
        response.setSuccess(true);
        response.setData(result);
        return response;
    }
}
