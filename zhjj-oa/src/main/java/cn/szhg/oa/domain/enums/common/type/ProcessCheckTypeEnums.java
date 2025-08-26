package cn.szhg.oa.domain.enums.common.type;

import lombok.Getter;

/**
 * ProcessCheckType 流程审批类型
 *
 * @author lichong
 * &#064;createTime  2025/08/21 15:51:23
 *
 */
@Getter
public enum ProcessCheckTypeEnums {

    /**
     * 部门审批
     */
    DEPT(1, "部门"),

    /**
     * 个人审批
     */
    PERSON(2, "个人");

    /**
     * 枚举编码
     */
    private final int code;

    /**
     * 标签
     */
    private final String type;


    ProcessCheckTypeEnums(int code, String type) {
        this.code = code;
        this.type = type;
    }

}
