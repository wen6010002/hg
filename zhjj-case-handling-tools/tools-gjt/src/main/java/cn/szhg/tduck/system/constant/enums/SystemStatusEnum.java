package cn.szhg.tduck.system.constant.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 系统的通用状态枚举
 *
 * @author ZHIMENG
 */
@Getter
@AllArgsConstructor
public enum SystemStatusEnum {

    /**
     * 正常,0
     */
    OK("0", "正常"),

    /**
     * 停用,1
     */
    DISABLE("1", "停用"),

    /**
     * 删除,-1
     */
    DELETED("-1", "删除");

    /**
     * 状态代码
     */
    private final String code;

    /**
     * 状态信息
     */
    private final String info;

}
