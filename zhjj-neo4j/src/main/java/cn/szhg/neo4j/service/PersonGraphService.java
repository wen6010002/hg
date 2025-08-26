package cn.szhg.neo4j.service;

import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.RelationNum;

/**
 * 人员关系图服务接口
 *
 * @author jinwuang
 * @since 2025-08-22
 */
public interface PersonGraphService {

    /**
     * 获取人员关系图关系数量
     *
     * @param code 关员编号
     * @return {@link RelationNum}
     */
    RelationNum getRelationNum(String code);

    /**
     * 同学关系图谱
     */
    Atlas getClassMateInfo(String code);

    /**
     * 同乡关系图谱
     */
    Atlas getTownsmenInfo(String code);

    /**
     * 同榜关系图谱
     */
    Atlas getSameMannerInfo(String code);

    /**
     * 亲属关系图谱
     */
    Atlas getRelativesInfo(String code);

    /**
     * 同事单位关系图谱
     */
    Atlas getColleagueUnit(String code);

    /**
     * 根据单位获得同事关系图谱
     */
    Atlas getColleagueInfoByUnitId(String code, String unitId);
}