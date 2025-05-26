package cn.szhg.api.admin.constant;

import lombok.Getter;

/**
 * 用户操作类型
 * @author Hollis
 */
@Getter
public enum MenuTypeEnum {
    /**
     * 门户
     */
    MENHU("menhu"),

    /**
     * 模型
     */
    MODEL("model"),
    ;
    private String value;

    MenuTypeEnum(String value){
        this.value = value;
    }
}
