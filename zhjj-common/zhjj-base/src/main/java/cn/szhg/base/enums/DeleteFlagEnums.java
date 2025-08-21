package cn.szhg.base.enums;

public enum DeleteFlagEnums {
    NORMAL(0, "正常"),
    DELETED(1, "已删除");

    private final int code;
    private final String label;

    DeleteFlagEnums(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public static DeleteFlagEnums fromCode(int code) {
        for (DeleteFlagEnums flag : DeleteFlagEnums.values()) {
            if (flag.code == code) {
                return flag;
            }
        }
        throw new IllegalArgumentException("无效的删除标识: " + code);
    }

    // 辅助方法
    public boolean isDeleted() {
        return this == DELETED;
    }
}
