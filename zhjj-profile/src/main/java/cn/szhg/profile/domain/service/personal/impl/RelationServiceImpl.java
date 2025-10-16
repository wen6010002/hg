package cn.szhg.profile.domain.service.personal.impl;

import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.PersonBasicInfoVO;
import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;
import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.profile.domain.service.personal.RelationService;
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

    private final PersonalService personalService;

    @Override
    public RelationNum getRelationNum(String code) {
        return personGraphFacadeService.getRelationNum(code).getData();
    }

    @Override
    public Atlas getClassMateInfo(String code) {
        Atlas data = personGraphFacadeService.getClassMateInfo(code).getData();
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

    @Override
    public Atlas getTownsmenInfo(String code) {
        Atlas data = personGraphFacadeService.getTownsmenInfo(code).getData();
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

    @Override
    public Atlas getSameMannerInfo(String code) {
        Atlas data = personGraphFacadeService.getSameMannerInfo(code).getData();
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

    @Override
    public Atlas getColleagueUnit(String code) {
        return personGraphFacadeService.getColleagueUnit(code).getData();
    }

    @Override
    public Atlas getColleagueInfoByUnitId(String code, String unitId) {
        Atlas data = personGraphFacadeService.getColleagueInfoByUnitId(code, unitId).getData();
        data.getRelations().forEach(relation -> {
            if(!PersonalConstant.TYPE_UNIT.equals(relation.getType())){
                PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
                relation.setName(basicInfo.getName());
                relation.setDept(basicInfo.getDept());
                relation.setProfession(basicInfo.getProfession());
                relation.setFullAcademic(basicInfo.getFullAcademic());
            }
        });
        return data;
    }

    @Override
    public Atlas getRelativesInfo(String code) {
        Atlas data = personGraphFacadeService.getRelativesInfo(code).getData();
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

}
