package cn.szhg.grantScheludeOld.domain.constant;

import lombok.Getter;

/**
 * @author 30597
 * @since 2025-05-08 14:32
 */
@Getter
public enum NoticeType {

//    /**
//     * 添加被添加党廉使用角色
//     */
//    ADD_ROLE("ADD_ROLE"),
    /**
     * 删除被添加党廉使用角色
     */
    DELETE_ROLE("DELETE_ROLE");
    private final String code;


    NoticeType(String code) {
        this.code = code;
    }
}
