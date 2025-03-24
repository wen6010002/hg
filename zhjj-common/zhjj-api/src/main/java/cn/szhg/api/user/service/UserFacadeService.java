package cn.szhg.api.user.service;


import cn.szhg.api.user.request.UserAuthRequest;
import cn.szhg.api.user.request.UserModifyRequest;
import cn.szhg.api.user.request.UserQueryRequest;
import cn.szhg.api.user.request.UserRegisterRequest;
import cn.szhg.api.user.response.UserOperatorResponse;
import cn.szhg.api.user.response.UserQueryResponse;
import cn.szhg.api.user.response.data.UserInfo;

/**
 * @author szdx Hollis
 */
public interface UserFacadeService {

    /**
     * 用户信息查询
     * @param userQueryRequest
     * @return
     */
    UserQueryResponse<UserInfo> query(UserQueryRequest userQueryRequest);




    /**
     * 用户注册
     * @param userRegisterRequest
     * @return
     */
    UserOperatorResponse register(UserRegisterRequest userRegisterRequest);

    /**
     * 用户信息修改
     * @param userModifyRequest
     * @return
     */
    UserOperatorResponse modify(UserModifyRequest userModifyRequest);

    /**
     * 用户实名认证
     * @param userAuthRequest
     * @return
     */
    UserOperatorResponse auth(UserAuthRequest userAuthRequest);


}
