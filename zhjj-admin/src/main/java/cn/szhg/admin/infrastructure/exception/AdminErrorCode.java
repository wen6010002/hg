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
    USER_CACHE_GENERATE_FAIL("USER_CACHE_GENERATE_FAIL", "用户缓存生成失败"),
    ROLE_NOT_FOUND("ROLE_NOT_FOUND", "角色不存在"),
    PERMISSION_NOT_FOUND("PERMISSION_NOT_FOUND", "权限不存在"),
    MENU_NOT_FOUND("MENU_NOT_FOUND", "菜单不存在"),
    USER_DEPT_NOT_EXIST("USER_DEPT_NOT_EXIST","用户部门消息不存在"),
    MENU_PARENT_NOT_FOUND("MENU_PARENT_NOT_FOUND", "父级菜单不存在"),
    INVALID_PARENT("INVALID_PARENT", "不能将菜单的父级设置为自己"),
    INVALID_FILE("INVALID_FILE", "请选择要上传的图片文件"),
    INVALID_MENU_ID("INVALID_MENU_ID", "菜单ID不能为空"),
    INVALID_FILE_TYPE("INVALID_FILE_TYPE", "仅支持 jpg、jpeg、png、gif、svg 格式的图片"),
    UPLOAD_URL_FAILED("UPLOAD_URL_FAILED", "获取上传URL失败"),
    FILE_UPLOAD_FAILED("FILE_UPLOAD_FAILED", "文件上传失败");

    private String code;

    private String message;

    AdminErrorCode(String code, String message) {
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
