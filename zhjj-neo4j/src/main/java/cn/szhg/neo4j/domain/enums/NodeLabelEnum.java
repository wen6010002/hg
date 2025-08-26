package cn.szhg.neo4j.domain.enums;

import lombok.Getter;

/**
 * 节点标签枚举
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Getter
public enum NodeLabelEnum {
    
    PERSON("Person", "人员"),
    ORGANIZATION("Organization", "组织"),
    DEPARTMENT("Department", "部门"),
    COMPANY("Company", "公司"),
    PROJECT("Project", "项目"),
    EVENT("Event", "事件"),
    LOCATION("Location", "地点"),
    DOCUMENT("Document", "文档");
    
    private final String label;
    private final String description;
    
    NodeLabelEnum(String label, String description) {
        this.label = label;
        this.description = description;
    }
    
    public static NodeLabelEnum fromLabel(String label) {
        for (NodeLabelEnum nodeLabel : values()) {
            if (nodeLabel.label.equals(label)) {
                return nodeLabel;
            }
        }
        throw new IllegalArgumentException("Unknown node label: " + label);
    }
}