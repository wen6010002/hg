package cn.szhg.neo4j.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 图节点VO
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class GraphNodeVo {
    
    private Long id;
    private List<String> labels;
    private Map<String, Object> properties;
}