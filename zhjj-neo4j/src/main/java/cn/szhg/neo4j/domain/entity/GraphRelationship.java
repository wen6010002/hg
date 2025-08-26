package cn.szhg.neo4j.domain.entity;

import lombok.Data;

import java.util.Map;

/**
 * 图关系实体
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class GraphRelationship {
    
    private Long id;
    private String type;
    private Long startNodeId;
    private Long endNodeId;
    private Map<String, Object> properties;
    private String createdTime;
    private String updatedTime;
}