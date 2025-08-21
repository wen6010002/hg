package cn.szhg.oa.domain.constant.dflj.state;

/**
 * 信访问题类型枚举
 * @author system
 * @since 2025-08-20
 */
public enum DfljStateEnum {

    DRAFT(1, "草稿"),
    APPROVING(2, "审批中"),
    APPROVED(3, "已批准"),
    REJECTED(4, "已拒绝");

    private final int code;
    private final String label;

    DfljStateEnum(int code, String label) {
        this.code = code;
        this.label = label;
    }

    // 获取状态码（用于数据库存储或接口传输）
    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    // 根据 code 获取枚举实例（常用在数据库反序列化）
    public static DfljStateEnum fromCode(int code) {
        for (DfljStateEnum status : DfljStateEnum.values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知状态码: " + code);
    }
}

