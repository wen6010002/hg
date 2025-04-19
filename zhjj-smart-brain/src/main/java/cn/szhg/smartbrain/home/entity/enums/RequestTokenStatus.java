package cn.szhg.smartbrain.home.entity.enums;

public enum RequestTokenStatus {

    LOGIN_SUCCEEDED("登录成功"),
    LOGIN_FAILED("登录失败,请核实关号"),
    INVALID_TOKEN_FORMAT("无效的关号"),
    AUTHORIZED("已授权"),
    UNAUTHORIZED("未授权"),
    EMPTY_REQUEST_PATH ("请求路径为空"),
    SYSTEM_ERROR("系统错误");

    private final String description;

    RequestTokenStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}