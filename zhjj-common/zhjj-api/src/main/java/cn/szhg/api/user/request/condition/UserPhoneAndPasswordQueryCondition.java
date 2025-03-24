package cn.szhg.api.user.request.condition;

import cn.szhg.api.user.request.UserQueryCondition;
import lombok.*;

/**
 * @author szdx Hollis
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserPhoneAndPasswordQueryCondition implements UserQueryCondition {

    private static final long serialVersionUID = 1L;

    /**
     * 用户手机号
     */
    private String telephone;

    /**
     * 密码
     */
    private String password;
}
