package cn.szhg.neo4j.domain.dto;

import lombok.Data;

import java.util.Map;

/**
 * 关系DTO
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class RelationshipDto {
    
    private String startNodeId;
    private String endNodeId;
    private String relationshipType;
    private Map<String, Object> properties;
}