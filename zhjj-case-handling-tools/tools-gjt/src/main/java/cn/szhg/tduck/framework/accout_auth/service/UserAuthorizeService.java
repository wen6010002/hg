package cn.szhg.tduck.framework.accout_auth.service;

import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
import com.baomidou.mybatisplus.extension.service.IService;


/**
 * 第三方用户授权信息Service接口
 *
 * @author tduck-gen
 * @date 2023-03-07 11:33:31
 */
public interface UserAuthorizeService extends IService<UserAuthorizeEntity> {


    /**
     * 根据第三方平台类型和第三方平台用户id查询用户授权信息
     *
     * @param openId 第三方平台用户id
     * @param type   第三方平台类型
     */
    UserAuthorizeEntity getByTypeAndId(AuthTypeEnum type, String openId);

//
//    /**
//     * 根据平台类型和UserId查询用户授权信息
//     */
//    UserAuthorizeEntity getByTypeAndUserId(AuthTypeEnum type, String userId);

}
