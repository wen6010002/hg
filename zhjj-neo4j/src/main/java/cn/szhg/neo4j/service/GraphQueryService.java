package cn.szhg.neo4j.service;

import cn.szhg.neo4j.vo.GraphNodeVo;
import cn.szhg.neo4j.vo.GraphRelationshipVo;

import java.util.List;
import java.util.Map;

/**
 * 图数据库查询服务接口
 *
 * @author jinwuang
 * @since 2025-08-22
 */
public interface GraphQueryService {
    
    /**
     * 执行Cypher查询
     */
    List<Map<String, Object>> executeQuery(String cypher, Map<String, Object> parameters);
    
    /**
     * 根据标签查询节点
     */
    List<GraphNodeVo> findNodesByLabel(String label, Map<String, Object> properties);
    
    /**
     * 根据ID查询节点
     */
    GraphNodeVo findNodeById(Long nodeId);
    
    /**
     * 查询节点间的关系
     */
    List<GraphRelationshipVo> findRelationshipsBetweenNodes(Long startNodeId, Long endNodeId);
    
    /**
     * 查询节点的所有关系
     */
    List<GraphRelationshipVo> findNodeRelationships(Long nodeId);
    
    /**
     * 查询最短路径
     */
    Map<String, Object> findShortestPath(Long startNodeId, Long endNodeId);
    
    /**
     * 获取数据库统计信息
     */
    Map<String, Object> getDatabaseStats();
}