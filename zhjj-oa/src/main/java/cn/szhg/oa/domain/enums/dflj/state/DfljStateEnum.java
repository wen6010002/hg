package cn.szhg.oa.domain.enums.dflj.state;

import lombok.Getter;

/**
 * 信访问题类型枚举
 * @author system
 * @since 2025-08-20
 */
@Getter
public enum DfljStateEnum {

    DRAFT(1, "隶属关未提交"),
    APPROVING(2, "审批中"),
    REJECTED(4, "已拒绝"),
    SUBMIT_TODO_APPROVE(5, "隶属关提交待审核"),
    JIANCHA_TODO_HANDLE(6, "待监察室科员办理"),
    JIANCHA_TODO_APPROVE(7, "待监察室审批"),
    FINISH(3, "已办结");

    // 获取状态码（用于数据库存储或接口传输）
    private final int code;
    private final String label;

    DfljStateEnum(int code, String label) {
        this.code = code;
        this.label = label;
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

