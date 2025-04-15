package cn.szhg.admin.infrastructure.exception;

import cn.szhg.base.exception.ErrorCode;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:56
 */
public enum AdminErrorCode implements ErrorCode {

    DEPT_NOT_FOUND("DEPT_NOT_FOUND", "部门不存在"),
    USER_NOT_EXIST("USER_NOT_EXIST", "用户不存在"),
    USER_PASSWORD_ERROR("USER_PASSWORD_ERROR", "用户密码错误"),
    USER_CACHE_GENERATE_FAIL("USER_CACHE_GENERATE_FAIL", "用户缓存生成失败");
    private String code;

    private String message;

    AdminErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public String getCode() {
        return "";
    }

    @Override
    public String getMessage() {
        return "";
    }
}
