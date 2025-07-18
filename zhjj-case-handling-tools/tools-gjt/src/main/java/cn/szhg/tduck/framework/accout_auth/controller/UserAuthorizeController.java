package cn.szhg.tduck.framework.accout_auth.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.szhg.tduck.common.exception.BaseException;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.accout_auth.auth.BaseAuthOperation;
import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
import cn.szhg.tduck.framework.accout_auth.service.UserAuthorizeService;
import cn.szhg.tduck.framework.accout_auth.service.extra.UserAuthorizeExtraService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.zhyd.oauth.model.AuthCallback;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 三方授权
 *
 * @author tduck-gen
 * @date 2023-03-07 11:33:31
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/user/auth")
public class UserAuthorizeController {


    private final Map<String, BaseAuthOperation> authMap;


    private final UserAuthorizeService userAuthorizeService;

    private final UserAuthorizeExtraService userAuthorizeExtraService;

    /**
     * 获取认证的url
     *
     * @param type 类型
     */
    @GetMapping("/authorizeUrl")
    @PermitAll
    public Result<String> renderAuth(@RequestParam String type) {
        if (StrUtil.isBlank(type)) {
            return Result.failed("type不能为空");
        }
        return Result.success(getAuthOperation(type).getAuthorizeUrl());
    }


    /**
     * 授权登录
     *
     * @param callback 回调参数
     * @param type     类型
     * @return token
     */
    @PostMapping("/login")
    @PermitAll
    public Result<Map<String, Object>> login(@RequestBody AuthCallback callback, @RequestParam String type) {
        try {
            UserAuthorizeEntity userAuthorizeEntity = getAuthOperation(type).authLogin(callback);
            if (userAuthorizeEntity == null) {
                return Result.failed("授权失败，请先绑定账号");
            }
            return userAuthorizeExtraService.genUserToken(userAuthorizeEntity.getUserId());
        } catch (Exception e) {
            e.printStackTrace();
            return Result.failed("登录失效，请重新登录");
        }
    }


    /**
     * 绑定账号
     *
     * @param type 类型
     * @return 授权操作
     */
    @PostMapping("/bind")
    public Result<UserAuthorizeEntity> bindAccount(@RequestBody AuthCallback callback, @RequestParam String type) {
        String userId = SecurityUtils.getUserId();
        JSONObject entries = getAuthOperation(type).parseAuthInfo(callback);
        UserAuthorizeEntity userAuthorizeEntity = getAuthOperation(type).bindAuthInfo(entries, userId);
        return Result.success(userAuthorizeEntity);
    }


    /**
     * 获取当前用户绑定的信息
     */
    @GetMapping("/bindAccountList")
    public Result<List<UserAuthorizeEntity>> getBindAccountList() {
        String userId = SecurityUtils.getUserId();
        List<UserAuthorizeEntity> list = userAuthorizeService.
                list(Wrappers.<UserAuthorizeEntity>lambdaQuery().eq(UserAuthorizeEntity::getUserId, userId));
        return Result.success(list);
    }

    /**
     * 解除绑定
     */
    @PostMapping("/unbind")
    public Result<Boolean> unbind(@RequestBody UserAuthorizeEntity authorize) {
        String userId = SecurityUtils.getUserId();
        UserAuthorizeEntity userAuthorizeEntity = userAuthorizeService.getById(authorize.getId());
        if (userAuthorizeEntity == null) {
            return Result.failed("未找到对应的授权信息");
        }
        if (!userAuthorizeEntity.getUserId().equals(userId)) {
            return Result.failed("无权限解除绑定");
        }
        return Result.success(userAuthorizeService.removeById(authorize.getId()));
    }


    private BaseAuthOperation getAuthOperation(String type) {
        BaseAuthOperation baseAuthOperation = authMap.get(type + "AuthOperation");
        if (baseAuthOperation == null) {
            throw new BaseException("未找到对应的授权类型");
        }
        return baseAuthOperation;
    }


}
