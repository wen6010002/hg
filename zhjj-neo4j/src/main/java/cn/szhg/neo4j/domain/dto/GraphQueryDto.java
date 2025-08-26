package cn.szhg.neo4j.domain.dto;

import lombok.Data;

import java.util.Map;

/**
 * 图数据库查询请求DTO
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class GraphQueryDto {
    
    private String cypher;
    private Map<String, Object> parameters;
    private Integer limit;
    private Integer skip;
}