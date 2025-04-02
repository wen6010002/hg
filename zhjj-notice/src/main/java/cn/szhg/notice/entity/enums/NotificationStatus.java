package cn.szhg.notice.entity.enums;

public enum NotificationStatus {
    SEND_SUCCESS("发送成功"),
    SEND_FAILED("发送失败"),
    SWITCH_OFF("通知开关关闭，不发送通知"),
    SWITCH_ON("通知开关开启，发送通知成功"),
    SWITCH_TEST("通知测试开关启动，默认发送"),
    SEND_TO_HB2012_FAILED("发送通知到HB2012失败");

    private final String description;

    NotificationStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
