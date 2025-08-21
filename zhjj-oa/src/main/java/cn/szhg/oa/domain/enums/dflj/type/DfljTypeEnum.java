package cn.szhg.oa.domain.enums.dflj.type;

import lombok.Getter;

/**
 * 调风链纪类型枚举
 * @author system
 * @since 2025-08-20
 */
@Getter
public enum DfljTypeEnum {

    /**
     * 选拔任用-提拔
     */
    PROMOTION(1, "选拔任用-提拔", "《海关公务员分类管理和职务与职级并行制度实施方案》（署人发〔2019〕149 号）"),

    /**
     * 选拔任用-转正
     */
    CONFIRMATION(2, "选拔任用-转正", "《海关公务员分类管理和职务与职级并行制度实施方案》（署人发〔2019〕149 号）"),

    /**
     * 选拔任用-职级首次晋升
     */
    FIRST_RANK_PROMOTION(3, "选拔任用-职级首次晋升", "《海关领导干部选拔任用工作实施细则》（署党发〔2019〕73号）"),

    /**
     * 选拔任用-职级非首次晋升
     */
    NON_FIRST_RANK_PROMOTION(4, "选拔任用-职级非首次晋升", "《海关领导干部选拔任用工作实施细则》（署党发〔2019〕73号）"),

    /**
     * 选拔任用-专技类公务员任职资格评定、职级套转、职级晋升
     */
    TECHNICAL_QUALIFICATION(5, "选拔任用-专技类公务员任职资格评定、职级套转、职级晋升", "《海关公务员分类管理和职务与职级并行制度实施方案》（署人发〔2019〕149 号）"),

    /**
     * 其他-岗位调动
     */
    POSITION_TRANSFER(6, "其他-岗位调动", "《海关领导干部选拔任用工作实施细则》（署党发〔2019〕73号）"),

    /**
     * 其他-交流挂职
     */
    EXCHANGE_ASSIGNMENT(7, "其他-交流挂职", "《海关领导干部选拔任用工作实施细则》（署党发〔2019〕73号）"),

    /**
     * 其他-辞去公职
     */
    RESIGNATION(8, "其他-辞去公职", "《行政机关公务员处分条例》"),

    /**
     * 其他-商调离关
     */
    TRANSFER_OUT(9, "其他-商调离关", "《行政机关公务员处分条例》"),

    /**
     * 其他-表彰奖励(省市级、署级以上)
     */
    COMMENDATION(10, "其他-表彰奖励(省市级、署级以上)", "海关系统奖励规定（署人发〔2013〕85号）");

    /**
     * 枚举编码
     */
    private final int code;

    /**
     * 标签
     */
    private final String label;


    /**
     * 时间要求/依据
     */
    private final String timeRequirement;

    DfljTypeEnum(int code, String label, String timeRequirement) {
        this.code = code;
        this.label = label;
        this.timeRequirement = timeRequirement;
    }

    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     * @return 枚举对象
     */
    public static DfljTypeEnum getByCode(int code) {
        if (code == 0) {
            return null;
        }
        for (DfljTypeEnum typeEnum : values()) {
            if (typeEnum.getCode() ==  code) {
                return typeEnum;
            }
        }
        return null;
    }

    /**
     * 根据编码获取描述
     *
     * @param code 编码
     * @return 描述
     */
    public static String getLabelByCode(int code) {
        DfljTypeEnum typeEnum = getByCode(code);
        return typeEnum != null ? typeEnum.getLabel() : "";
    }

    /**
     * 判断编码是否有效
     *
     * @param code 编码
     * @return 是否有效
     */
    public static boolean isValidCode(int code) {
        return getByCode(code) != null;
    }
}
