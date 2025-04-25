package cn.szhg.gateway.auth;

import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 自定义权限验证接口
 *
 * @author szdx Hollis
 */
@Component
public class StpInterfaceImpl implements StpInterface {
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        // 获取用户信息
        UserInfo userInfo = (UserInfo) StpUtil.getSessionByLoginId(loginId).get((String) loginId);
        if (userInfo != null && StringUtils.isNotBlank(userInfo.getPermissionList())) {
            return List.of(userInfo.getPermissionList().split(","));
        } else {
            return List.of();
        }
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        // 获取用户信息
        UserInfo userInfo = (UserInfo) StpUtil.getSessionByLoginId(loginId).get((String) loginId);
        if (userInfo != null && StringUtils.isNotBlank(userInfo.getRoleList())) {
            return List.of(userInfo.getRoleList().split(","));
        } else {
            return List.of();
        }
    }
}
