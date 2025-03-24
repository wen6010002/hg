package cn.szhg.auth.param;

import lombok.Getter;
import lombok.Setter;

/**
 * @author szdx Hollis
 */
@Setter
@Getter
public class LoginParam extends RegisterParam {

    /**
     * 记住我
     */
    private Boolean rememberMe;
}
