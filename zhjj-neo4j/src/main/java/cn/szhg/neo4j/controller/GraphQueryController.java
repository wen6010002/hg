package cn.szhg.neo4j.controller;

import cn.szhg.neo4j.domain.dto.GraphQueryDto;
import cn.szhg.neo4j.service.GraphQueryService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 图数据库查询控制器
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/graph")
public class GraphQueryController {

    private final GraphQueryService graphQueryService;

    /**
     * 执行Cypher查询
     */
    @PostMapping("/query")
    public Result<?> executeQuery(@RequestBody GraphQueryDto queryDto) {
        return Result.success(graphQueryService.executeQuery(queryDto.getCypher(), queryDto.getParameters()));
    }

    /**
     * 根据标签查询节点
     */
    @GetMapping("/findNodesByLabel")
    public Result<?> findNodesByLabel(String label, @RequestParam(required = false) Map<String, Object> properties) {
        return Result.success(graphQueryService.findNodesByLabel(label, properties));
    }

    /**
     * 根据ID查询节点
     */
    @GetMapping("/findNodeById")
    public Result<?> findNodeById(Long nodeId) {
        return Result.success(graphQueryService.findNodeById(nodeId));
    }

    /**
     * 查询节点间的关系
     */
    @GetMapping("/findRelationshipsBetweenNodes")
    public Result<?> findRelationshipsBetweenNodes(Long startNodeId, Long endNodeId) {
        return Result.success(graphQueryService.findRelationshipsBetweenNodes(startNodeId, endNodeId));
    }

    /**
     * 查询节点的所有关系
     */
    @GetMapping("/node/relationships")
    public Result<?> findNodeRelationships(Long nodeId) {
        return Result.success(graphQueryService.findNodeRelationships(nodeId));
    }

    /**
     * 查询最短路径
     */
    @GetMapping("/findShortestPath")
    public Result<?> findShortestPath(Long startNodeId, Long endNodeId) {
        return Result.success(graphQueryService.findShortestPath(startNodeId, endNodeId));
    }

    /**
     * 获取数据库统计信息
     */
    @GetMapping("/getDatabaseStats")
    public Result<?> getDatabaseStats() {
        return Result.success(graphQueryService.getDatabaseStats());
    }
}