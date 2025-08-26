package cn.szhg.neo4j.domain.entity;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 图节点实体
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class GraphNode {
    
    private Long id;
    private List<String> labels;
    private Map<String, Object> properties;
    private String createdTime;
    private String updatedTime;
}