package cn.szhg.neo4j.domain.enums;

import lombok.Getter;

/**
 * 关系类型枚举
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Getter
public enum RelationshipTypeEnum {
    
    MANAGES("MANAGES", "管理关系"),
    MANAGED_BY("MANAGED_BY", "被管理关系"),
    COLLEAGUE("COLLEAGUE", "同事关系"),
    FRIEND("FRIEND", "朋友关系"),
    FAMILY("FAMILY", "家庭关系"),
    BUSINESS("BUSINESS", "商业关系"),
    COOPERATION("COOPERATION", "合作关系"),
    SUBORDINATE("SUBORDINATE", "下属关系"),
    SUPERIOR("SUPERIOR", "上级关系");
    
    private final String code;
    private final String description;
    
    RelationshipTypeEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static RelationshipTypeEnum fromCode(String code) {
        for (RelationshipTypeEnum type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown relationship type code: " + code);
    }
}