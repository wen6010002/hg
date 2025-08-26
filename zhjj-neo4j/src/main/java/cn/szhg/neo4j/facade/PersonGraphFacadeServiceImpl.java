package cn.szhg.neo4j.facade;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.neo4j.service.PersonGraphService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;


/**
 * 人员关系图门面服务实现
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class PersonGraphFacadeServiceImpl implements PersonGraphFacadeService {

    private final PersonGraphService personGraphService;

    @Override
    public SingleResponse<RelationNum> getRelationNum(String code) {
        return SingleResponse.of(personGraphService.getRelationNum(code));
    }
}