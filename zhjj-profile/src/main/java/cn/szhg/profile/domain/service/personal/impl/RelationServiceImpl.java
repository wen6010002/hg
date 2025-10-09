package cn.szhg.profile.domain.service.personal.impl;

import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.Relation;
import cn.szhg.api.neo4j.response.data.RelationLine;
import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;
import cn.szhg.profile.domain.enums.politicalPortrait.executive.RelationEnum;
import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.profile.domain.service.personal.RelationService;
import cn.szhg.profile.vo.personal.personal.PersonBasicInfoVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 数字画像-人物关系-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class RelationServiceImpl implements RelationService {

    private final PersonGraphFacadeService personGraphFacadeService;

    private final PersonalService personalService;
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
        PersonBasicInfoVO basicInfo = personalService.getBasicInfo(code);
        List<Relation> relations = new ArrayList<>();
        relations.add(new Relation()
                .setName(basicInfo.getName())
                .setId(code)
                .setType(RelationEnum.PERSON.getCode())
                .setRelationName(PersonalConstant.COOPERATIVE_UNIT)
                .setGender(basicInfo.getGender())
                .setAvatar(basicInfo.getAvatar()));
        relations.add(new Relation()
                .setId(basicInfo.getDept())
                .setName(basicInfo.getDept())
                .setType(RelationEnum.DEPT.getCode())
                .setRelationName(PersonalConstant.COOPERATIVE_UNIT)
        );
        List<RelationLine> dataLink = new ArrayList<>();
        dataLink.add(new RelationLine(PersonalConstant.COOPERATIVE_UNIT, code, basicInfo.getDept()));
        return new Atlas(relations,dataLink);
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
