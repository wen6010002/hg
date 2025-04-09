package cn.szhg.mastersync.domain.constant;

import lombok.Getter;

/**
 * Description
 *
 * @author 30597
 * @since 2025-03-01 0:50
 */
@Getter
public enum OrganizationChildrenType {
    GROUPS("GROUPS"),
    USERS("USERS"),
    ORGANIZATIONS("ORGANIZATIONS");

    private final String value;

    OrganizationChildrenType(String value) {
        this.value = value;
    }
}