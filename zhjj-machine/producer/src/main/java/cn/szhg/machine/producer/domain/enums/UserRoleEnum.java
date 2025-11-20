package cn.szhg.machine.producer.domain.enums;

import com.baomidou.mybatisplus.annotation.IEnum;
import lombok.Getter;

/**
 * 用户角色枚举
 *
 * @author szdx claude
 */
@Getter
public enum UserRoleEnum implements IEnum<Character> {

    /**
     * 普通用户
     */
    NORMAL('0', "普通用户"),

    /**
     * 管理员
     */
    ADMIN('1', "管理员");

    /**
     * 角色代码
     */
    private final char code;

    /**
     * 角色描述
     */
    private final String description;

    UserRoleEnum(char code, String description) {
        this.code = code;
        this.description = description;
    }

    @Override
    public Character getValue() {
        return code;
    }

    /**
     * 根据代码获取枚举
     *
     * @param code 角色代码
     * @return 角色枚举
     */
    public static UserRoleEnum getByCode(char code) {
        for (UserRoleEnum role : values()) {
            if (role.code == code) {
                return role;
            }
        }
        throw new IllegalArgumentException("未知的角色代码: " + code);
    }

    /**
     * 判断是否是管理员
     *
     * @return true: 是管理员, false: 不是管理员
     */
    public boolean isAdmin() {
        return this == ADMIN;
    }
}
