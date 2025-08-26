package cn.szhg.neo4j.service.impl;

import cn.szhg.neo4j.vo.GraphNodeVo;
import cn.szhg.neo4j.vo.GraphRelationshipVo;
import cn.szhg.neo4j.service.GraphQueryService;
import lombok.RequiredArgsConstructor;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.types.Node;
import org.neo4j.driver.types.Relationship;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 图数据库查询服务实现
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Service
@RequiredArgsConstructor
public class GraphQueryServiceImpl implements GraphQueryService {

    private final Driver neo4jDriver;
    
    /**
     * 执行Cypher查询
     */
    public List<Map<String, Object>> executeQuery(String cypher, Map<String, Object> parameters) {
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters != null ? parameters : Map.of());
                return result.list(Record::asMap);
            });
        }
    }
    
    /**
     * 根据标签查询节点
     */
    public List<GraphNodeVo> findNodesByLabel(String label, Map<String, Object> properties) {
        StringBuilder cypher = new StringBuilder("MATCH (n:");
        cypher.append(label);
        
        if (properties != null && !properties.isEmpty()) {
            cypher.append(" {");
            cypher.append(properties.keySet().stream()
                    .map(key -> key + ": $" + key)
                    .collect(Collectors.joining(", ")));
            cypher.append("}");
        }
        
        cypher.append(") RETURN n");
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher.toString(), properties != null ? properties : Map.of());
                List<GraphNodeVo> nodes = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node node = record.get("n").asNode();
                    nodes.add(convertNodeToVo(node));
                }
                return nodes;
            });
        }
    }
    
    /**
     * 根据ID查询节点
     */
    public GraphNodeVo findNodeById(Long nodeId) {
        String cypher = "MATCH (n) WHERE id(n) = $nodeId RETURN n";
        Map<String, Object> parameters = Map.of("nodeId", nodeId);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                if (result.hasNext()) {
                    Node node = result.next().get("n").asNode();
                    return convertNodeToVo(node);
                }
                return null;
            });
        }
    }
    
    /**
     * 查询节点间的关系
     */
    public List<GraphRelationshipVo> findRelationshipsBetweenNodes(Long startNodeId, Long endNodeId) {
        String cypher = "MATCH (a)-[r]-(b) WHERE id(a) = $startNodeId AND id(b) = $endNodeId RETURN r";
        Map<String, Object> parameters = Map.of(
            "startNodeId", startNodeId,
            "endNodeId", endNodeId
        );
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                List<GraphRelationshipVo> relationships = new ArrayList<>();
                while (result.hasNext()) {
                    Relationship rel = result.next().get("r").asRelationship();
                    relationships.add(convertRelationshipToVo(rel));
                }
                return relationships;
            });
        }
    }
    
    /**
     * 查询节点的所有关系
     */
    public List<GraphRelationshipVo> findNodeRelationships(Long nodeId) {
        String cypher = "MATCH (n)-[r]-() WHERE id(n) = $nodeId RETURN r";
        Map<String, Object> parameters = Map.of("nodeId", nodeId);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                List<GraphRelationshipVo> relationships = new ArrayList<>();
                while (result.hasNext()) {
                    Relationship rel = result.next().get("r").asRelationship();
                    relationships.add(convertRelationshipToVo(rel));
                }
                return relationships;
            });
        }
    }
    
    /**
     * 查询最短路径
     */
    public Map<String, Object> findShortestPath(Long startNodeId, Long endNodeId) {
        String cypher = """
            MATCH (start), (end)
            WHERE id(start) = $startNodeId AND id(end) = $endNodeId
            MATCH path = shortestPath((start)-[*]-(end))
            RETURN path, length(path) as pathLength
            """;
        
        Map<String, Object> parameters = Map.of(
            "startNodeId", startNodeId,
            "endNodeId", endNodeId
        );
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                if (result.hasNext()) {
                    return result.next().asMap();
                }
                return Map.of();
            });
        }
    }
    
    /**
     * 获取数据库统计信息
     */
    public Map<String, Object> getDatabaseStats() {
        String cypher = """
            MATCH (n)
            OPTIONAL MATCH (n)-[r]->()
            RETURN count(DISTINCT n) as nodeCount, count(r) as relationshipCount,
                   count(DISTINCT labels(n)) as labelCount
            """;
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher);
                if (result.hasNext()) {
                    return result.next().asMap();
                }
                return Map.of();
            });
        }
    }
    
    /**
     * 将Neo4j Node转换为GraphNodeVo
     */
    private GraphNodeVo convertNodeToVo(Node node) {
        GraphNodeVo vo = new GraphNodeVo();
        vo.setId(node.id());
        vo.setLabels(new ArrayList<>());
        node.labels().forEach(vo.getLabels()::add);
        vo.setProperties(node.asMap());
        return vo;
    }
    
    /**
     * 将Neo4j Relationship转换为GraphRelationshipVo
     */
    private GraphRelationshipVo convertRelationshipToVo(Relationship rel) {
        GraphRelationshipVo vo = new GraphRelationshipVo();
        vo.setId(rel.id());
        vo.setType(rel.type());
        vo.setStartNodeId(rel.startNodeId());
        vo.setEndNodeId(rel.endNodeId());
        vo.setProperties(rel.asMap());
        return vo;
    }
}