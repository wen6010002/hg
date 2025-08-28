package cn.szhg.auth.domain.constant;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 16:35
 */
public class CacheNameConstant {
    /**
     * 限制短信
     */
    public static final String CAPTCHA_RESEND_KEK = "zhjj-auth:captcha:resend:";
    public static final int CAPTCHA_RESEND_TIME = 60;

    /**
     * 验证码缓存key
     */
    public static final String CAPTCHA_KEY = "zhjj-auth:captcha:";
    public static final int CAPTCHA_EXPIRE_TIME = 60 * 5;


}
