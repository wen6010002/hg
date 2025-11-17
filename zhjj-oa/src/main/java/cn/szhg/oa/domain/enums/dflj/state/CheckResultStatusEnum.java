package cn.szhg.oa.domain.enums.dflj.state;

import lombok.Getter;

/**
 * 党风廉政意见回复 - 辅助查询状态枚举
 * 对应字段：df_main.checkResult
 * 状态值含义：
 * 1：隶属关办理中
 * 2：监察室办理中
 * 3：派驻组办理中
 * 4：已办结
 * @author jin
 */
@Getter
public enum CheckResultStatusEnum {

    // 枚举常量(状态码, 描述)
    AFFILIATED_CUSTOMS_PROCESSING("1", "隶属关办理中"),
    SUPERVISION_OFFICE_PROCESSING("2", "监察室办理中"),
    STATIONED_GROUP_PROCESSING("3", "派驻组办理中"),
    COMPLETED("4", "已办结");

    /**
     * 状态码（数据库存储值）
     */
    private final String code;

    /**
     * 状态描述
     */
    private final String message;

    CheckResultStatusEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }
}