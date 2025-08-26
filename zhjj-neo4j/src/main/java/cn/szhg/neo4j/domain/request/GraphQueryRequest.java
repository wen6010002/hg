package cn.szhg.neo4j.domain.request;

import lombok.Data;

import java.util.Map;

/**
 * 图查询请求
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class GraphQueryRequest {
    
    private String cypher;
    private Map<String, Object> parameters;
    private Integer limit;
    private Integer skip;
    private String orderBy;
    private Boolean ascending;
}