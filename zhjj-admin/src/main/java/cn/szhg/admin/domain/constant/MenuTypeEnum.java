package cn.szhg.admin.domain.constant;

import lombok.Getter;

/**
 * 菜单类型枚举
 * @author Hollis
 */
@Getter
public enum MenuTypeEnum {
    /**
     * 门户
     */
    MENHU("menhu", "门户"),

    /**
     * 模型
     */
    MODEL("model", "模型"),

    /**
     * 智慧管理
     */
    OA("oa", "智慧管理"),

    /**
     * 大脑
     */
    ANALYSIS("analysis", "大脑"),

    /**
     * 画像
     */
    PROFILE("profile", "画像"),

    /**
     * 警示
     */
    WARNING("warning", "警示");

    private final String value;
    private final String label;

    MenuTypeEnum(String value, String label){
        this.value = value;
        this.label = label;
    }
}
