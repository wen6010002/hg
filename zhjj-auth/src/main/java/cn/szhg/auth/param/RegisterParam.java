package cn.szhg.auth.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * @author szdx Hollis
 */
@Setter
@Getter
public class RegisterParam {

    /**
     * 电话号码
     */
    @NotBlank(message = "电话号码不能为空")
    private String telephone;

    /**
     * 验证码
     */
    @NotBlank(message = "验证码不能为空")
    private String captcha;


}
