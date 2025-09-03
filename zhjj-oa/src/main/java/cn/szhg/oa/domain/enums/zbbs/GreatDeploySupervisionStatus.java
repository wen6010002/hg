package cn.szhg.oa.domain.enums.zbbs;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 重大部署监督检查状态枚举
 * @author system
 * @since 2025-08-28
 */
@Getter
@AllArgsConstructor
public enum GreatDeploySupervisionStatus {

    /**
     * 申请保存待提交
     */
    DRAFT("0", "已保存待提交"),

    /**
     * 申请提交待审批
     */
    SUBMITTED("1", "已提交待审批"),

    /**
     * 申请已审批
     */
    APPROVED("2", "已审批通过"),

    /**
     * 申请被退回
     */
    REJECTED("3", "已审批退回待重新编辑");


    private final String code;
    private final String description;

    /**
     * 根据代码获取枚举
     * @param code 状态代码
     * @return 对应的枚举值
     */
    public static GreatDeploySupervisionStatus getByCode(String code) {
        for (GreatDeploySupervisionStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为有效的状态代码
     * @param code 状态代码
     * @return 是否有效
     */
    public static boolean isValidCode(String code) {
        return getByCode(code) != null;
    }
}