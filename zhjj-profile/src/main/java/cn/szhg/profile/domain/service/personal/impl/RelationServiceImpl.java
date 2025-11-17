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
 * 数字画像-人物关系服务实现类
 * 提供基于图数据库的人物关系图谱查询功能
 * 包括同学、老乡、同僚、亲属等多维度关系网络的查询与展示
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class RelationServiceImpl implements RelationService {

    private final PersonGraphFacadeService personGraphFacadeService;

    private final PersonalService personalService;

    /**
     * 获取人物关系数量统计
     * 统计指定人员的各类社会关系数量（同学、老乡、同僚、亲属等）
     *
     * @param code 人员编码
     * @return 关系数量统计对象
     */
    @Override
    public RelationNum getRelationNum(String code) {
        return personGraphFacadeService.getRelationNum(code).getData();
    }

    /**
     * 获取同学关系图谱
     * 查询与指定人员有同学关系的人物网络，并补充关联人员的基本信息
     *
     * @param code 人员编码
     * @return 同学关系图谱数据，包含节点和关系信息
     */
    @Override
    public Atlas getClassMateInfo(String code) {
        // 从图数据库获取同学关系网络
        Atlas data = personGraphFacadeService.getClassMateInfo(code).getData();
        // 为每个关联人员补充详细的基本信息
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

    /**
     * 获取老乡关系图谱
     * 查询与指定人员有籍贯关系（同乡）的人物网络，并补充关联人员的基本信息
     *
     * @param code 人员编码
     * @return 老乡关系图谱数据，包含节点和关系信息
     */
    @Override
    public Atlas getTownsmenInfo(String code) {
        // 从图数据库获取老乡关系网络
        Atlas data = personGraphFacadeService.getTownsmenInfo(code).getData();
        // 为每个关联人员补充详细的基本信息
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

    /**
     * 获取同僚关系图谱
     * 查询与指定人员有同事关系（共同工作经历）的人物网络，并补充关联人员的基本信息
     *
     * @param code 人员编码
     * @return 同僚关系图谱数据，包含节点和关系信息
     */
    @Override
    public Atlas getSameMannerInfo(String code) {
        // 从图数据库获取同僚关系网络
        Atlas data = personGraphFacadeService.getSameMannerInfo(code).getData();
        // 为每个关联人员补充详细的基本信息
        data.getRelations().forEach(relation -> {
            PersonBasicInfoVO basicInfo = personalService.getBasicInfo(relation.getId());
            relation.setName(basicInfo.getName());
            relation.setDept(basicInfo.getDept());
            relation.setProfession(basicInfo.getProfession());
            relation.setFullAcademic(basicInfo.getFullAcademic());
        });
        return data;
    }

    /**
     * 获取同事单位列表
     * 查询指定人员曾经工作过的单位列表
     *
     * @param code 人员编码
     * @return 单位关系图谱数据
     */
    @Override
    public Atlas getColleagueUnit(String code) {
        return personGraphFacadeService.getColleagueUnit(code).getData();
    }

    /**
     * 根据单位ID获取同事关系图谱
     * 查询在指定单位与目标人员共事过的同事网络
     * 对于人员节点补充详细基本信息，单位节点保持原样
     *
     * @param code 人员编码
     * @param unitId 单位ID
     * @return 指定单位的同事关系图谱数据
     */
    @Override
    public Atlas getColleagueInfoByUnitId(String code, String unitId) {
        // 从图数据库获取指定单位的同事关系网络
        Atlas data = personGraphFacadeService.getColleagueInfoByUnitId(code, unitId).getData();
        // 只为人员节点补充基本信息，单位节点跳过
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

    /**
     * 获取亲属关系图谱
     * 查询指定人员的家庭成员及亲属关系网络，并补充关联人员的基本信息
     *
     * @param code 人员编码
     * @return 亲属关系图谱数据，包含节点和关系信息
     */
    @Override
    public Atlas getRelativesInfo(String code) {
        // 从图数据库获取亲属关系网络
        Atlas data = personGraphFacadeService.getRelativesInfo(code).getData();
        // 为每个关联人员补充详细的基本信息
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
