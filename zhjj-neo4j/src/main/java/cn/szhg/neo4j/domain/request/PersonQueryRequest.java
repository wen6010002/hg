package cn.szhg.neo4j.domain.request;

import lombok.Data;

/**
 * 人员查询请求
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class PersonQueryRequest {
    
    private String name;
    private String idCard;
    private String department;
    private String position;
    private Integer networkDepth;
    private Integer limit;
    private Integer skip;
}