package cn.szhg.api.user.request;

import cn.szhg.base.request.BaseRequest;
import lombok.*;

/**
 * @author szdx Hollis
 */
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest extends BaseRequest {

    private String telephone;

    private String inviteCode;

    private String password;

}
