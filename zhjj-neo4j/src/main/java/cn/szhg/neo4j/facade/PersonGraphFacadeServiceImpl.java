package cn.szhg.neo4j.facade;

import cn.szhg.api.neo4j.response.data.Atlas;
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

    @Override
    public SingleResponse<Atlas> getClassMateInfo(String code) {
        return SingleResponse.of(personGraphService.getClassMateInfo(code));
    }

    @Override
    public SingleResponse<Atlas> getTownsmenInfo(String code) {
        return SingleResponse.of(personGraphService.getTownsmenInfo(code));
    }

    @Override
    public SingleResponse<Atlas> getSameMannerInfo(String code) {
        return SingleResponse.of(personGraphService.getSameMannerInfo(code));
    }

    @Override
    public SingleResponse<Atlas> getRelativesInfo(String code) {
        return SingleResponse.of(personGraphService.getRelativesInfo(code));
    }

    @Override
    public SingleResponse<Atlas> getColleagueUnit(String code) {
        return SingleResponse.of(personGraphService.getColleagueUnit(code));
    }

    @Override
    public SingleResponse<Atlas> getColleagueInfoByUnitId(String code, String unitId) {
        return SingleResponse.of(personGraphService.getColleagueInfoByUnitId(code, unitId));
    }
}