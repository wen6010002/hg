package cn.szhg.auth.infrastructure.exception;


import cn.szhg.base.exception.ErrorCode;

/**
 * 认证错误码
 *
 * @author szdx Hollis
 */
public enum AuthErrorCode implements ErrorCode {

    /**
     * 用户状态不可用
     */
    USER_STATUS_IS_NOT_ACTIVE("USER_STATUS_IS_NOT_ACTIVE", "用户状态不可用"),

    /**
     * 验证码错误
     */
    VERIFICATION_CODE_WRONG("VERIFICATION_CODE_WRONG", "验证码错误"),

    /**
     * 用户信息查询失败
     */
    USER_QUERY_FAILED("USER_QUERY_FAILED", "用户信息查询失败"),

    /**
     * 用户未登录
     */
    USER_NOT_LOGIN("USER_NOT_LOGIN", "用户未登录"),

    /**
     * 用户不存在
     */
    USER_NOT_EXIST("USER_NOT_EXIST", "用户不存在"),
    /**
     * 用户三统一ID不存在
     */
    USER_SANTONGYI_ID_NOT_EXIST("USER_SANTONGYI_ID_NOT_EXIST", "用户三统一ID不存在"),
    /**
     * 发送验证码失败
     */
    SEND_CAPTCHA_FAIL("SEND_CAPTCHA_FAIL", "发送验证码失败"),
    /**
     *验证码未发送
     */
    CAPTCHA_NOT_SEND("CAPTCHA_NOT_SEND","未发送验证码" ),
    /**
     * IP不存在
     */
    IP_NOT_EXIST("IP_NOT_EXIST","IP不存在" );

    private String code;

    private String message;

    AuthErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public String getCode() {
        return this.code;
    }

    @Override
    public String getMessage() {
        return this.message;
    }
}
