package cn.szhg.profile.domain.enums.executiveTrace;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 线索模型类型枚举
 * 定义所有支持的线索模型类型及其编码和描述
 *
 * @author jinwuang
 */
@Getter
@AllArgsConstructor
public enum ClueModelType {

    /**
     * 查验集中度模型
     */
    MAN_FOCUS("ManFocus", "查验集中度模型"),

    /**
     * 查验改派集中度
     */
    MODIFY_DISTRIBUTION_FOCUS("ModifyDistributionFocus", "查验改派集中度"),

    /**
     * 审像集中度
     */
    IMAGE_FOCUS("ImageFocus", "审像集中度"),

    /**
     * 机检连续直放
     */
    MACHINE_RELEASE_CONTINUOUSLY("MachineReleaseContinuously", "机检连续直放"),

    /**
     * 审像退改
     */
    MACHINE_UPDATE("MachineUpdate", "审像退改"),

    /**
     * 车道集中
     */
    DRIVEWAY_FOCUS("DrivewayFocus", "车道集中"),

    /**
     * 物品处置
     */
    GOODS_HANDLE("GoodsHandle", "物品处置"),

    /**
     * 邮件集中度
     */
    MAIL_CROSS_BORDER_FOCUS("MailCrossBorderFocus", "邮件集中度"),

    /**
     * 主动披露稽查
     */
    DISCLOSURE_WORK("DisclosureWork", "主动披露稽查"),

    /**
     * 电商查验集中度
     */
    CROSS_BORDER_FOCUS("CrossBorderFocus", "电商查验集中度"),

    /**
     * 电商查验时效
     */
    CROSS_PRESCRIPTION("CrossPrescription", "电商查验时效");

    /**
     * 模型编码
     */
    private final String code;

    /**
     * 模型描述
     */
    private final String description;

    /**
     * 根据编码获取枚举值
     *
     * @param code 模型编码
     * @return 对应的枚举值，如果找不到则返回null
     */
    public static ClueModelType fromCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }

        for (ClueModelType type : ClueModelType.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}