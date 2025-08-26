package cn.szhg.neo4j.vo;

import lombok.Data;

import java.util.Map;

/**
 * 图关系VO
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class GraphRelationshipVo {
    
    private Long id;
    private String type;
    private Long startNodeId;
    private Long endNodeId;
    private Map<String, Object> properties;
}