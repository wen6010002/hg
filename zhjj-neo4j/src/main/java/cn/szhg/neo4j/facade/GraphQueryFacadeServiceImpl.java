package cn.szhg.neo4j.facade;

import cn.szhg.api.neo4j.service.GraphQueryFacadeService;
import cn.szhg.neo4j.service.GraphQueryService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;


/**
 * 图数据库查询门面服务实现
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class GraphQueryFacadeServiceImpl implements GraphQueryFacadeService {

    private final GraphQueryService graphQueryService;
}