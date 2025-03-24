package cn.szhg.api.user.response;


import cn.szhg.api.user.response.data.UserInfo;
import cn.szhg.base.response.BaseResponse;
import lombok.Getter;
import lombok.Setter;

/**
 * 用户操作响应
 *
 * @author szdx Hollis
 */
@Getter
@Setter
public class UserOperatorResponse extends BaseResponse {

    private UserInfo user;
}
