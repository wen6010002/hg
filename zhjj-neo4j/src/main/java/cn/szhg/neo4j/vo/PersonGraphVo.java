package cn.szhg.neo4j.vo;

import lombok.Data;

import java.util.List;

/**
 * 人员关系图VO
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class PersonGraphVo {
    
    private GraphNodeVo person;
    private List<GraphNodeVo> relatedPersons;
    private List<GraphRelationshipVo> relationships;
    private Integer totalConnections;
}