package cn.szhg.profile.domain.enums.personal;

import lombok.Getter;

/**
 * @author jin
 */
@Getter
public enum AcheNameEnum {
    /**
     * 主要字段映射关系
     */
    MAIN_MAPPING("table-mapping", 0L),

    /**
     * 主要字段映射关系
     */
    TITLE_INFO("title-info", 0L),

    /**
     * 通用字段映射关系
     */
    OTHER_MAPPING("other-mapping", 0L),

    /**
     * 正则信息
     */
    REGEX_INFO("regex-info", 0L),

    /**
     * 下拉框信息
     */
    DROP_INFO("drop-info", 0L),

    /**
     * 菜单信息
     */
    TABLE_DETAIL("table-detail", 0L),

    /**
     * 加密服务信息
     */
    ENCRYPTION_INFO("encryption-info", 0L),

    /**
     * 临时导入数据
     */
    TEMPORARY_DATA("temporary-data:", 60 * 60L),


    /**
     * 家属关系性别对应信息
     */
    RELATION_GENDER("relation_gender", 0L),

    /**
     * 用户信息
     */
    USER_INFO("user_info:", 60 * 60L),

    /**
     * token
     */
    TOKEN("token:", 35 * 60L),

    /**
     * 单位树
     */
    DEPT_TREE("dept-tree", 35 * 60L),

    /**
     * token
     */
    USER_ID("user-id:", 35 * 60L),
    /**
     * GPT解锁生成接口
     */
    GPT_INFO("gpt:info", 60 * 60 * 24 * 7L);

    private final String acheName;

    private final Long acheTime;

    AcheNameEnum(String acheName, Long acheTime) {
        this.acheName = acheName;
        this.acheTime = acheTime;
    }

}
