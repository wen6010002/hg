package cn.szhg.profile.personal.service.impl;

import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.profile.personal.service.RelationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 数字画像-人物关系-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class RelationServiceImpl implements RelationService {

    private final PersonGraphFacadeService personGraphFacadeService;
    @Override
    public RelationNum getRelationNum(String code) {
        return personGraphFacadeService.getRelationNum(code).getData();
    }

    @Override
    public Atlas getClassMateInfo(String code) {
        return personGraphFacadeService.getClassMateInfo(code).getData();
    }

    @Override
    public Atlas getTownsmenInfo(String code) {
        return personGraphFacadeService.getTownsmenInfo(code).getData();
    }

    @Override
    public Atlas getSameMannerInfo(String code) {
        return personGraphFacadeService.getSameMannerInfo(code).getData();
    }

    @Override
    public Atlas getColleagueUnit(String code) {
        return personGraphFacadeService.getColleagueUnit(code).getData();
    }

    @Override
    public Atlas getColleagueInfoByUnitId(String code, String unitId) {
        return personGraphFacadeService.getColleagueInfoByUnitId(code, unitId).getData();
    }

    @Override
    public Atlas getRelativesInfo(String code) {
        return personGraphFacadeService.getRelativesInfo(code).getData();
    }

}
