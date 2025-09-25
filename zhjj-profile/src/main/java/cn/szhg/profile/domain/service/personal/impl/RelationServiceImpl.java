package cn.szhg.profile.domain.service.personal.impl;

import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;
import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.profile.domain.service.personal.RelationService;
import cn.szhg.profile.vo.personal.personal.PersonBasicInfoVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import cn.szhg.profile.vo.personal.relation.PersonVO;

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
    public PersonVO getColleagueUnit(String code) {
        PersonBasicInfoVO basicInfo = personalService.getBasicInfo(code);
        return new PersonVO()
                .setAge(basicInfo.getAge())
                .setCode(code)
                .setGender(basicInfo.getGender())
                .setDept(basicInfo.getDept())
                .setAvatar(basicInfo.getAvatar())
                .setPost(basicInfo.getPost())
                .setName(basicInfo.getName())
                .setProfession(basicInfo.getFullAcademic())
                .setRelationName(PersonalConstant.COOPERATIVE_UNIT)
                .setUnitId(basicInfo.getDept());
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
