package cn.szhg.gateway.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author jin
 */

@Getter
@AllArgsConstructor
public enum ModuleTypeEnum {
    PROFILE("profile", "profile-api", "画像服务"),
    ANALYSIS("analysis","analysis-api","大脑服务"),
    OA("oa","oa-api","OA服务");
//    WARNING("warning","warning-api","警示服务");

    /**
     * 模块编码
     */
    private final String code;
    /**
     * 模块名称
     */
    private final String prefix;
    /**
     * 模块描述
     */
    private final String name;

    /**
     * 通过code获取前缀
     */
    public static String getPrefix(String code) {
        for (ModuleTypeEnum moduleTypeEnum : ModuleTypeEnum.values()) {
            if (moduleTypeEnum.getCode().equals(code)) {
                return moduleTypeEnum.getPrefix();
            }
        }
        return null;
    }
}
