package cn.szhg.auth.domain.dto;

import cn.szhg.base.validator.IsCustomsCode;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * @author szdx Hollis
 */
@Setter
@Getter
public class LoginParam {
    /**
     * 关号
     */
    @NotBlank(message = "关号不能为空")
    @IsCustomsCode
    private String username;

    /**
     * 验证码
     */
    @NotBlank(message = "验证码不能为空")
    private String captcha;

    /**
     * 记住我
     */
    private Boolean rememberMe;
}
